package entities;

public class Rectangle {

    public double width;
    public double heigth;

    public double Area(){
        double sum = width * heigth;
        return sum;
    }

    public double Perimeter(){
        double sum = 2 * (width + heigth);
        return sum;
    }

    public double Diagonal(){
        double sum = Math.sqrt(width * width + heigth * heigth);
        return sum;
    }
}
