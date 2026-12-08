import java.util.Scanner;

public class Review{
    private double rating;
    private String comment;

    public Review(double rating, String comment) throws MyException{
            if(rating < 0.0 || rating > 5.0){
                throw new MyException("평점의 범위는 0.0~5.0 사이입니다.");
            }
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
