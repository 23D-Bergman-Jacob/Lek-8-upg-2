public class Hund extends Djur implements Dressyr{

    public Hund() {
        super(5, 20000, true);
    }



    @Override public void Läte() {
        System.out.println("woff!");
    }
public void Spåra(String byt)
{
   System.out.println("Hunden spårar "+ byt);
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