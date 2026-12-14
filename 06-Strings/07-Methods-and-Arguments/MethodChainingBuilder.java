public class MethodChainingBuilder {
    private String name;
    private int age;
    public MethodChainingBuilder setName(String name) { this.name = name; return this; }
    public MethodChainingBuilder setAge(int age) { this.age = age; return this; }
    public void show() { System.out.println("User: " + name + ", Age: " + age); }
    public static void main(String[] args) {
        new MethodChainingBuilder().setName("Aarav").setAge(22).show();
    }
}
