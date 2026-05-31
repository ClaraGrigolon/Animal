package enums;

public enum FurColor {

    //Constantes
    BLACK(1,"Black"),
    WHITE(2,"White"),
    ORANGE_TABBY(3,"Orange Tabby"),
    GRAY(4,"Gray"),
    BROWN(5,"Brown"),
    CALICO(6,"Calico"),
    SPOTTED(7,"Spotted");

    private final int code;
    private final String displayName;

    //Construtor
    FurColor(int code, String displayName){
        this.code = code;
        this.displayName = displayName;
    }

    //Getters
    public int getCode() {
        return code;
    }

    public String getDisplayName() {
        return displayName;
    }

    //Método estático
    public static FurColor fromCode(int code) {
        for (FurColor t : values()) {
            if (t.code == code) return t;
        }
        throw new IllegalArgumentException("Invalid FurColor: " + code);
    }

}
