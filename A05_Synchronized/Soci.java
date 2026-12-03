import java.util.Random;

public class Soci extends Thread {
    private final Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random random;
    private final int maxAnys = 10;

    public Soci() {
        this.compte = Compte.getInstance();
        this.random = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        int totalMesos = maxAnys * 12;

        for (int mes = 0; mes < totalMesos; mes++) {
            synchronized (compte) {
                if (mes % 2 == 0) {
                    compte.setSaldo(compte.getSaldo() + aportacio);
                } else {
                    compte.setSaldo(compte.getSaldo() - aportacio);
                }
            }

            try {
                Thread.sleep(random.nextInt(esperaMax));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Fil interromput: " + e.getMessage());
            }
        }
    }
}