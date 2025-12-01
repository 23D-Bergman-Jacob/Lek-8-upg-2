public class Hund extends Djur implements Dressyr{

    public Hund(double vikt, int energi, boolean lever) {
        super(vikt, energi, lever);
    }



    @Override public void Läte() {
        System.out.println("woff!");
    }


    
    
    

public void Sit()
{
    System.out.println("Hunden sitter");
}
public void Apport()
{
    System.out.println("Hunden springer iväg");
}
public void Kom()
{
    System.out.println("Hunden kommer");
}
}