class human{

    //private variable are only accesible to this particular class
    private int age=11;
    private String name="fahim";

    /*
    1.Constructor  does not have return value like int float double etc
    2.Constructor has the same name as the class name
    3.Database connection should be in the constructor
    4.two methods with same name but different parameters called method overloading
    5.every time create a object constructor automatically calls


     */

    public human()  //default constructor
    {
        System.out.println("in constructor");

        age=12;

    }

    public human(int a,String name)  //parameterized constructor
    {
        System.out.println("in constructor");

        age=12;

    }

    // the other class can access these data using some methods

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age=age;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name=name;
    }
}

public class Encapsulation {
    public static void main() {
        human obj=new human();
        human obj2=new human(18,"fahim");
        human obj1=new human();  //to create we default value we just give that into constructor
        obj.setAge(30);
        obj.setName("fahim");

        System.out.println(obj.getName()+obj.getAge());

    }
}
