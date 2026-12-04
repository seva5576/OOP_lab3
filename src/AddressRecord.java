import java.util.Objects;

public class AddressRecord {
    private final String city;
    private final String street;
    private final String house;
    private final int floors;

    public AddressRecord(String city, String street, String house, int floors) {
        this.city = city;
        this.street = street;
        this.house = house;
        this.floors = floors;
    }

    public String getCity() { return city; }
    public String getStreet() { return street; }
    public String getHouse() { return house; }
    public int getFloors() { return floors; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AddressRecord that = (AddressRecord) o;
        return floors == that.floors
                && Objects.equals(city, that.city)
                && Objects.equals(street, that.street)
                && Objects.equals(house, that.house);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, street, house, floors);
    }

    @Override
    public String toString() {
        return city + ", " + street + ", " + house + " (" + floors + " эт.)";
    }
}