public class Main{
public static void main(String[] args) {
    System.out.println("---------------------------------------------------");
    System.out.println("Movie:\n");
    Product movie =new Movie();
    movie.setPrice(75);
    System.out.println("Discount is: " + movie.getDiscount(15));
    System.out.println("---------------------------------------------------");
    System.out.println("Book:\n");

    Product book =new Book();
    book.setPrice(100);
    System.out.println("Discount is: " + book.getDiscount(20));

    System.out.println("---------------------------------------------------");
    System.out.println("Movable:\n");
    MovablePoint m1 =new MovablePoint(3,5,11,24);
    System.out.println("Move Up: ");
    m1.moveup();
    System.out.println("Move Down: ");
    m1.moveDown();
    System.out.println("Move Left: ");
    m1.moveLeft();
    System.out.println("Move Right: ");
    m1.moveRight();
    }
}
