class Computer
{
    public void playMusic()

    {
        System.out.println("I am a computer.");
    }

    public String getMeAPen(int cost)
    {
        if(cost < 10)
        {
            return "Sorry, I can't get you a pen.";
        }
        return "Here is your pen!";
    }
}

public class Basics {
    
    public static void main(String[] args) throws Exception {
        Computer obj=new Computer();
        obj.playMusic();
        String str=obj.getMeAPen(5);
        System.out.println(str);
    }
}
