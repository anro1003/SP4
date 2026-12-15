package DeckBuilder.api.json;

import java.util.HashSet;

public class PrimitiveWrapperHelper {

    public static PrimitiveWrapperHelper singleton = new PrimitiveWrapperHelper();
    private HashSet<Class<?>> wrapperTypes;
    private PrimitiveWrapperHelper()
    {
        wrapperTypes = new HashSet<>();
        wrapperTypes.add(Boolean.class);
        wrapperTypes.add(Character.class);
        wrapperTypes.add(Byte.class);
        wrapperTypes.add(Short.class);
        wrapperTypes.add(Integer.class);
        wrapperTypes.add(Long.class);
        wrapperTypes.add(Float.class);
        wrapperTypes.add(Double.class);
        wrapperTypes.add(Void.class);
    }

    public boolean isPrimitiveWrapper(Class<?> wClass)
    {
        return wrapperTypes.contains(wClass);
    }

}
