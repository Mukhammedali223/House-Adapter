public class Roof {
    private final String style;
    public Roof(String style) { this.style = style; }
    public String getStyle() { return style; }
    @Override
    public String toString() { return style + " roof"; }
}
