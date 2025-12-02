public class Mus extends Djur{

    public Mus()
    {
        super(1, 5000, true);
    }


    public void Klättra()
    {
        System.out.println("Musen klättrar");
    }

    @Override public void Läte()
    {
        System.out.println("PIiiiiP");
    }
}
