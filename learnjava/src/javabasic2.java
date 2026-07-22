
//we can use the same name of the method in a class with different parameters
// Method Overridding : the same name of method with different parameters
class Calculator
{
    int num; //global variable and use this in any methods
    public int add(int n1, int n2, int n3) // 3 parameters
    {
        return n1+n2+n3; //local variables
    }
    public int add(int n1,int n2) // 2 parameters
    {
        return n1+n2; //local variables
    }

}

public class javabasic2 {

    public static void main(String[] args) throws Exception {
        Calculator obj=new Calculator();
        int r1=obj.add(3,2);
        System.out.println(r1);
    }
}
