import java.util.Scanner;

public class RadiusCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter radius of circle ");
        double rad = sc.nextDouble();
        System.out.println("the area is ");
        double area = 3.14*rad*rad;
        System.out.println(area);
    }
}
