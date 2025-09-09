public class App {
    public static void main(String[] args) {
        Book book1 = new Book("Don Quijote", "123-ABC", 19.99);

        System.out.println("Name: " + book1.name);
        System.out.println("Price: " + book1.price);
        System.out.println("ISBN (getter): " + book1.getIsbnCode());

        book1.setIsbnCode("999-XYZ");
        System.out.println("New ISBN (getter): " + book1.getIsbnCode());
    }
}
