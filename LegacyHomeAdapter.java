/**
 * Adapter: converts LegacyHome (string data) into House (modern object).
 */
public class LegacyHomeAdapter implements HouseProvider {
    private final LegacyHome legacyHome;

    public LegacyHomeAdapter(LegacyHome legacyHome) {
        this.legacyHome = legacyHome;
    }

    @Override
    public House provideHouse() {
        String[] parts = legacyHome.getData().split(";");
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid legacy home format");
        }
        String type = parts[0];
        int rooms = Integer.parseInt(parts[1]);
        boolean garage = Boolean.parseBoolean(parts[2]);
        Door door = new Door(parts[3]);
        Window window = new Window(parts[4]);
        Roof roof = new Roof(parts[5]);

        return new House.Builder(type)
                .door(door)
                .window(window)
                .roof(roof)
                .rooms(rooms)
                .garage(garage)
                .build();
    }
}
