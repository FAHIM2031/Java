
/*
1. with static key word we can change all the values of all objects at once
2. If you use a static variable, you can set the name by class name
3. you can use
    i) static variable to static method as well as non-static method
    ii) non-static variable to non-static method but not static method(indirectly we can use)
4. we can use the static block for all the static variables.This blocks only runs ones even if for 100 constructor runs
    for 100 objects
 */


class Mobile
{
    String brand;
    int price;
    String network;
    static String name;//with this keyword we can change values of all object all together

    static {//static block
        name="Phone";
        System.out.println("in static mode");
    }

    public void show()
    {
        System.out.println(brand +" "+price+" "+name);
    }

    public static void show1(Mobile obj)//by this obj we can use non-static variable here
    {
        System.out.println("in static method");
        System.out.println(obj.brand +" "+obj.price+" "+name);
    }
}


public class static_keyword {

    static void main(String a[]) {
        Mobile obj1= new Mobile();
        obj1.brand="Apple";
        obj1.price=1500;
        Mobile.name="Smartphone";


        Mobile obj2 = new Mobile();
        obj2.brand="Samsung";
        obj2.price=1700;
        Mobile.name="Smartphone";

        Mobile.name="Phone";// here obj1 as well as obj2 change the values of name because of static key word

        obj1.show();// non-static method should be call with object
        obj2.show();


        Mobile.show1(obj1);// static method can be call with class name


    }
}
