public class Window {
    private final String type;
    public Window(String type) { this.type = type; }
    public String getType() { return type; }
    @Override
    public String toString() { return type + " window"; }
}
