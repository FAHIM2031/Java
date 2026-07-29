class human{

    //private variable are only accesible to this particular class
    private int age=11;
    private String name="fahim";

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
        obj.setAge(30);
        obj.setName("fahim");

        System.out.println(obj.getName()+obj.getAge());

    }
}
