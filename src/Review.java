import java.util.Scanner;

public class Review {
    private double rating;
    private String comment;

    public Review(double rating, String comment){
        this.rating = rating;
        this.comment = comment;
    }
    public double getRating(){
        return rating;
    }
    public String getComment(){
        return comment;
    }
}
