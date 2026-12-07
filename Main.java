public class Main {
    public static void main(String[]args){
        Circle c1 = new Circle(5.0, "Red", true);
        System.out.println(c1);
        System.out.println("Area = " + c1.getArea());
        System.out.println("Perimeter = " + c1.getPerimeter());

        Rectangle r1 = new Rectangle(4.0, 6.0, "Blue", false);
        System.out.println(r1);
        System.out.println("Area = " + r1.getArea());
        System.out.println("Perimeter = " + r1.getPerimeter());

        Square s1 = new Square(4.0, "Yellow", true);
        System.out.println(s1);
        System.out.println("Area = " + s1.getArea());
        System.out.println("Perimeter = " + s1.getPerimeter());
    }


}
