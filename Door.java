public class Door {
    private final String material;
    public Door(String material) { this.material = material; }
    public String getMaterial() { return material; }
    @Override
    public String toString() { return material + " door"; }
}
