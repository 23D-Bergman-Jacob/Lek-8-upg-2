public class App {
    public static void main(String[] args) throws Exception {
        Djur[] djurfält = new Djur[5];
        djurfält[0] = new Hund();
        djurfält[1] = new Hund();
        djurfält[2] = new Katt();
        djurfält[3] = new Katt();
        djurfält[4] = new Mus();


        for(int i = 0; i<5; i++)
        {
            djurfält[i].Läte();
            
        }

        for(int i = 0; i<5; i++)
        {
            Djur d = djurfält[i];
            if( d instanceof Hund)
            {
                ((Hund)d).Spåra("Kanin");
            }
            else if(d instanceof Katt)
            {
                ((Katt)d).Leka("garn");
            }
            else if(d instanceof Mus)
            {
                ((Mus)d).Klättra();
            }
        }
    }
}
