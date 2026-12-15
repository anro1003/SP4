package DeckBuilder.DTO;

import DeckBuilder.enums.CardType;
import java.util.ArrayList;

public class YuGiOhCard extends Card {

    private int atk;
    private int def;
    private int level;

    private String race;
    private String attribute;
    private String type;
    private String frameType;
    private String humanReadableCardType;
    private String archeType;
    private String typeLine;
    private String url;

    private ArrayList<String> imageUrls;

    public YuGiOhCard(String name, String desc, int atk, int def, ArrayList<String> imageUrls
            ,int level,String race,String attribute,String type,String frameType,String humanReadableCardType
            ,String archeType,String typeLine,String url)
    {
        super(name,desc, CardType.YUGIOH);
        this.atk = atk;
        this.def = def;
        this.imageUrls = imageUrls == null
                ? new ArrayList<>()
                : new ArrayList<>(imageUrls);
        this.level = level;
        this.race = race;
        this.attribute = attribute;
        this.type = type;
        this.frameType = frameType;
        this.humanReadableCardType = humanReadableCardType;
        this.archeType = archeType;
        this.typeLine = typeLine;
        this.url = url;
    }

    public int getAtk()
    {
        return atk;
    }

    public int getDef()
    {
        return def;
    }

    public ArrayList<String> getImageUrls()
    {
        return imageUrls;
    }

    public int getLevel() {
        return level;
    }

    public String getRace() {
        return race;
    }

    public String getAttribute() {
        return attribute;
    }

    public String getType() {
        return type;
    }

    public String getFrameType() {
        return frameType;
    }

    public String getHumanReadableCardType() {
        return humanReadableCardType;
    }

    public String getArcheType() {
        return archeType;
    }

    public String getTypeLine() {
        return typeLine;
    }

    public String getUrl() {
        return url;
    }

    public String getFirstImageUrl() {
        if (imageUrls == null || imageUrls.isEmpty()) {
            return null;
        }

        return imageUrls.get(0);
    }
}
