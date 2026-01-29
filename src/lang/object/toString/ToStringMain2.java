package lang.object.toString;

public class ToStringMain2 {
    public static void main(String[] args) {
        Car car = new Car("car11");
        Dog dog = new Dog("ppo", 22);
        Dog dog1 = new Dog("bbi", 25);

        System.out.println("1. 단순 toSting() 호츌");
        System.out.println(car.toString());
        System.out.println(dog.toString());
        System.out.println(dog1.toString());

        System.out.println("2. 단순 toSting() 호츌");
        System.out.println(car);
        System.out.println(dog);
        System.out.println(dog1);

        System.out.println("3. object 다형성 활용");
        ObjectPrinter.print(car);
        ObjectPrinter.print(dog);
        ObjectPrinter.print(dog1);

        String string = Integer.toHexString(System.identityHashCode(dog));
        System.out.println(string);
    }
}
