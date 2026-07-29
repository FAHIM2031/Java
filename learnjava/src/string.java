public class string {
    public  static void main() {
//        String name = new String("Fahim");
//        System.out.println("hello"+name);
//        System.out.println(name.charAt(1));
////        System.out.println(name.concat("mia"));


        StringBuffer sb=new StringBuffer("Fahim");
        System.out.println(sb.capacity()); // know the capacity of the string
        System.out.println(sb.length());//// length of the string

        StringBuffer sb=new StringBuffer("Fahim");
        sb.append("mia");
        System.out.println(sb);
        String str = sb.toString();//to convert the string format data

        sb.deleteCharAt(2);// value of index 2 will be deleted

        sb.insert(0,"java");// java will be added at 0 index

        sb.setLength(30);// the string will be store length of 30 with spaces

        sb.ensureCapacity(100);// at least 100 capacity






    }
}
