public class Katt extends Djur {


    public Katt() {
        super(3, 10000, true);
    }


    public void Leka(String leksak)
    {
        System.out.println("Katten leker med "+ leksak);
    } 

    @Override public void Läte() {
        System.out.println("Miiuuaaaoo");
    }

}
