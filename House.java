public class House {
    private final String type;
    private final Door door;
    private final Window window;
    private final Roof roof;
    private final int rooms;
    private final boolean garage;

    private House(Builder builder) {
        this.type = builder.type;
        this.door = builder.door;
        this.window = builder.window;
        this.roof = builder.roof;
        this.rooms = builder.rooms;
        this.garage = builder.garage;
    }

    public String getType() { return type; }
    public Door getDoor() { return door; }
    public Window getWindow() { return window; }
    public Roof getRoof() { return roof; }
    public int getRooms() { return rooms; }
    public boolean hasGarage() { return garage; }

    @Override
    public String toString() {
        return "House{" +
                "type='" + type + '\'' +
                ", door=" + door +
                ", window=" + window +
                ", roof=" + roof +
                ", rooms=" + rooms +
                ", garage=" + garage +
                '}';
    }


    public static class Builder {
        private final String type;
        private Door door;
        private Window window;
        private Roof roof;
        private int rooms;
        private boolean garage;

        public Builder(String type) { this.type = type; }
        public Builder door(Door door) { this.door = door; return this; }
        public Builder window(Window window) { this.window = window; return this; }
        public Builder roof(Roof roof) { this.roof = roof; return this; }
        public Builder rooms(int rooms) { this.rooms = rooms; return this; }
        public Builder garage(boolean garage) { this.garage = garage; return this; }

        public House build() {
            if (door == null || window == null || roof == null)
                throw new IllegalStateException("Door, window and roof must be provided");
            if (rooms <= 0)
                throw new IllegalStateException("House must have at least 1 room");
            return new House(this);
        }
    }
}
