package DeckBuilder.api.json;

import DeckBuilder.exceptions.UnknownJSONDataTypeException;

import java.lang.reflect.Field;
import java.util.List;

public class JSONEncoder
{
    public static String toJson(Object object)
    {
        Class objectClass = object.getClass();
        boolean isArray = objectClass.isArray();

        if(isArray)
        {
            return rawArrayToJson((Object[])object);
        }
        String json = "{";
        Field[] objectFields = objectClass.getDeclaredFields();
        for(int i = 0; i < objectFields.length; i++)
        {
            try {
                Field field = objectFields[i];
                field.setAccessible(true);
                Object fieldObject = field.get(object);
                if(fieldObject == null)
                {
                    json+=nullFieldToJson(field);
                }
                else if (field.get(object).getClass().isArray()) {
                    json += arrayToJson(field, object);
                }
                else if(PrimitiveWrapperHelper.singleton.isPrimitiveWrapper(field.get(object).getClass()) || field.get(object).getClass() == String.class)
                {
                    json+=primitiveFieldToJson(field,object);
                }
                else
                {
                    //Handle objects in objects... yay....
                    json+=nonJavaInternalObejectToJson(field,object);
                }
                if (i < objectFields.length - 1) {
                    json += ',';
                }
            }
            catch (IllegalAccessException e)
            {
                e.printStackTrace();
            }
        }
        json+="}";
        return json;
    }

    private static String nullFieldToJson(Field field)
    {
        String json = "";
        json+="\""+field.getName()+"\":null";
        return json;
    }

    private static String nonJavaInternalObejectToJson(Field field, Object object) throws IllegalAccessException
    {
        String json = "";
        field.setAccessible(true);


        Object value = field.get(object);
        if(value == null)
        {
            return nullFieldToJson(field);
        }
        json += "\"" + field.getName() + "\":";
        //The only Java internal type I dare to handle...
        if(value instanceof List<?>)
        {
            json+=rawArrayToJson(field,((List<?>)value).toArray());
            return json;
        }
        json += JSONEncoder.toJson(value);
        return json;
    }

    private static String primitiveFieldToJson(Field field, Object object) throws IllegalAccessException
    {
        field.setAccessible(true);
        String json = "";
        json+="\""+field.getName()+"\":";
        Object value = field.get(object);
        if(value instanceof Integer)
        {
            json+=field.getInt(object);
        }
        else if(value instanceof String)
        {
            json+="\""+(String)field.get(object)+"\"";
        }
        else if(value instanceof Double)
        {
            json+=field.getDouble(object);
        }
        else if (value instanceof Float)
        {
            json+=field.getFloat(object);
        }
        else
        {
            throw new UnknownJSONDataTypeException("Data type of: " + value.getClass() + " failed to be encoded");
        }
        return json;
    }

    private static String arrayToJson(Field arrayField, Object object) throws IllegalAccessException
    {
        String json = "";
        arrayField.setAccessible(true);
        boolean isPrimitiveArray = PrimitiveWrapperHelper.singleton.isPrimitiveWrapper(arrayField.get(object).getClass());
        Object value = arrayField.get(object);
        return rawArrayToJson(arrayField,(Object[])value);

    }
    private static String rawArrayToJson(Object[] array)
    {
        return rawArrayToJson(null,array);
    }
    private static String rawArrayToJson(Field field, Object[] array)
    {
        String json = "[";
        for(int i = 0; i < array.length; i++)
        {
            Object o = array[i];
            if(o == null)
            {
                if(field == null)
                {
                    json+="null";
                }
                else
                {
                    json += nullFieldToJson(field);
                }
            }
            else if(!(PrimitiveWrapperHelper.singleton.isPrimitiveWrapper(o.getClass()) || o.getClass() == String.class))
            {
                json+=JSONEncoder.toJson(o);
            }
            else
            {
                if(o instanceof Integer)
                {
                    json+=(Integer)o;
                }
                else if(o instanceof String)
                {
                    json+="\""+(String)o+"\"";
                }
                else if(o instanceof Double)
                {
                    json+=(Double)o;
                }
                else if (o instanceof Float)
                {
                    json+=(Float)o;
                }
                else
                {
                    throw new UnknownJSONDataTypeException("Data type of: " + o.getClass() + " failed to be encoded");
                }
            }
            if(i < array.length-1)
            {
                json+=",";
            }
        }
        json+="]";
        return json;
    }
}
