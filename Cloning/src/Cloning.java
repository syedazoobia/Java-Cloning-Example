
public class Cloning{
    public static void main(String[] args) throws CloneNotSupportedException {
        Array v1 = new Array();
        Array v2 = v1.clone();

        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);

        v2.increment();
        System.out.println("After incrementing v2:");
        System.out.println("v2: " + v2);

        System.out.println("v1: " + v1);
    }
}
