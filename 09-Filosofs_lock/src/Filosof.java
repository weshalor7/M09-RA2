import java.util.Random;

public class Filosof extends Thread {
    private long iniciGana;
    private long fiGana;
    private int Gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private final Random random;

    public Filosof(String nom) {
        super(nom);
        this.Gana = 0;
        this.random = new Random();
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum()
                + ") dreta(" + forquillaDreta.getNum() + ")");
    }

    public void dixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(getName() + " deixa les forquilles");
    }

    public int calcularGana() {
        fiGana = System.currentTimeMillis();
        Gana = (int) ((fiGana - iniciGana) / 1000);
        return Gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        Gana = 0;
    }

    public void pensar() {
        iniciGana = System.currentTimeMillis();
        System.out.println(getName() + " pensant");
        try {
            // Piensa un tiempo arbitrario entre 1s y 2s
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(getName() + " menja amb gana " + calcularGana());
        try {
            // Come un tiempo arbitrario entre 1s y 2s
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(getName() + " ha acabat de menjar");
        resetGana();
        dixarForquilles();
    }

    @Override
    public void run() {
        resetGana();
        while (!Thread.currentThread().isInterrupted()) {
            menjar();
            pensar();
        }
    }
}