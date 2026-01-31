package objects;

public record Scrapyard(
        int Id,
        String name,
        String address,
        String phoneNumber
) {

    @Override
    public String toString() {
        return String.format("%s, %s | Kontakt: %s", name, address, phoneNumber);
    }
}
