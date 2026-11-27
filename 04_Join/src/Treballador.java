import java.util.Random;

public class Treballador implements Runnable {
    private double sou_anual_brut;
    private int edat_inici_treball;
    private int edat_fi_treball;
    private int edat_actual;
    private double cobrat;
    private Random rnd;
    private String nom;

    public Treballador(String nom, double sou_anual_brut, int edat_inici_treball, int edat_fi_treball) {
        this.nom = nom;
        this.sou_anual_brut = sou_anual_brut;
        this.edat_inici_treball = edat_inici_treball;
        this.edat_fi_treball = edat_fi_treball;
        this.edat_actual = 0;
        this.cobrat = 0.0f;
        this.rnd = new Random();
    }

    public void cobra() {
        this.cobrat += this.sou_anual_brut / 12.0;
    }

    public void pagaImpostos() {
        double mensual = this.sou_anual_brut / 12.0;
        double impostos = mensual * 0.24;
        this.cobrat -= impostos; 
    }

    @Override
    public void run() {
        while (this.edat_actual < this.edat_fi_treball) {
            this.edat_actual++;
            
            if (this.edat_actual >= this.edat_inici_treball && this.edat_actual <= this.edat_fi_treball) {
                for (int mes = 0; mes < 12; mes++) {
                    this.cobra();
                    this.pagaImpostos();
                }
            }
        }
    }

    public double getCobrat() {
        return cobrat;
    }

    public int getEdat() {
        return edat_actual;
    }

    public String getNom() {
        return nom;
    }
}