class Item {

    public enum Type { OEL, VAND}

    private final int value;
    private final Type type;

    public Item(int value, Type type) {
        this.value = value;
        this.type = type;
    }

    public Type getType() {return type;}

    @Override
    public String toString() {
        return (type == Type.OEL ? "øl" : "vand") + "-" + value;
    }

}