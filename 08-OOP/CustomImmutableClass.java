public final class CustomImmutableClass {
    private final String id;
    public CustomImmutableClass(String id) { this.id = id; }
    public String getId() { return id; }
    public static void main(String[] args) {
        CustomImmutableClass obj = new CustomImmutableClass("IMM-001");
        System.out.println("Immutable ID: " + obj.getId());
    }
}
