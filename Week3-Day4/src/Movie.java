public class Movie extends Product {
    private String director;

    public Movie(){}

    public Movie(String name, double price,String director){
        this.director=director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public double getDiscount(int dis) {
        return getPrice() -((dis/ getPrice())*100);
    }

}
