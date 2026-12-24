package src;
import java.util.Random;

public class Filosof extends Thread {
    private final int numComensal;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private final Random random;

    public Filosof(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
        this.gana = 0;
        this.random = new Random();
    }

    public int getNumComensal() {
        return numComensal;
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

    public int getGana() {
        return gana;
    }

    public void setGana(int gana) {
        this.gana = gana;
    }

    public void agafarForquillaEsquerra() {
        synchronized (forquillaEsquerra) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                try {
                    forquillaEsquerra.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    public void agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            while (forquillaDreta.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla dreta en mans de:" + forquillaDreta.getPropietari());
                try {
                    forquillaDreta.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            forquillaDreta.setPropietari(numComensal);
        }
    }

    public void agafarForquilles() {
        while (true) {
            agafarForquillaEsquerra();

            synchronized (forquillaDreta) {
                if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                    forquillaDreta.setPropietari(numComensal);
                    System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                            + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
                    return;
                }
            }

            synchronized (forquillaEsquerra) {
                forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                forquillaEsquerra.notifyAll();
            }

            esperarReintent();
        }
    }

    public void dixarForquilles() {
        synchronized (forquillaDreta) {
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            forquillaDreta.notifyAll();
        }
        synchronized (forquillaEsquerra) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaEsquerra.notifyAll();
        }
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(getName() + " menja");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(getName() + " ha acabat de menjar");
        dixarForquilles();
    }

    public void pensar() {
        System.out.println(getName() + " pensant");
        try {
            // Piensa entre 1s (1000ms) y 2s (2000ms)
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void esperarReintent() {
        try {
            Thread.sleep(500 + random.nextInt(501));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            menjar();
            pensar();
        }
    }
}