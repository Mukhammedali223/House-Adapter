public class MainAdapterDemo {
    public static void main(String[] args) {
        LegacyHomeService service = new LegacyHomeService();
        LegacyHome legacyHome = service.getLegacyHome();
        HouseProvider provider = new LegacyHomeAdapter(legacyHome);
        House house = provider.provideHouse();
        System.out.println(house);
        System.out.println("Door material: " + house.getDoor().getMaterial());
    }
}
