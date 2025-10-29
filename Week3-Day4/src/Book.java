public class Book extends Product{

    private String author;

    public Book(){}

    public Book(String name, double price, String author){
        this.author=author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getDiscount(int dis) {
        return getPrice() -((dis/ getPrice())*100);
    }
}
