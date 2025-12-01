public abstract class Djur {

    protected double vikt;
    protected int energi;
    protected boolean lever;
    private static int antaldjur = 0;

    public Djur(double vikt, int energi, boolean lever) {
        this.vikt = vikt;
        this.energi = energi;
        this.lever = lever;
        antaldjur++;

    }

    public static int getAntaldjur() {
        return antaldjur;
    }


    public void Ät() {
        this.energi += 20;

    }

    public void Spring(int antalMeter)
    {   
        this.energi = this.energi - (antalMeter * (int)this.vikt);
        if (this.energi <= 0 ) {
            System.out.println("Den dog");
            lever = false;
        }
    }

    public void Läte() {
        System.out.println("Okänt djurläte");
    }
    
}
    
    
