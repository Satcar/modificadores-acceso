public class Book {
    public String name;
    private String isbnCode;
    double price;

    public Book(String name, String isbnCode, double price) {
        this.name = name;
        this.isbnCode = isbnCode;
        this.price = price;
    }

    public String getIsbnCode() {
        return isbnCode;
    }

    public void setIsbnCode(String isbnCode) {
        this.isbnCode = isbnCode;
    }
}
