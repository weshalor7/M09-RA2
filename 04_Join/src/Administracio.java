public class Administracio {
    private int num_poblacio_activa = 50;
    private Treballador[] poblacio_activa;
    private Thread[] hilos;

    public Administracio() {
        poblacio_activa = new Treballador[num_poblacio_activa];
        hilos = new Thread[num_poblacio_activa];

        for (int i = 0; i < num_poblacio_activa; i++) {
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000, 20, 65);
            hilos[i] = new Thread(poblacio_activa[i]);
        }
    }

    public void iniciarSimulacio() {
        for (int i = 0; i < num_poblacio_activa; i++) {
            hilos[i].start();
        }

        for (int i = 0; i < num_poblacio_activa; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        mostrarEstadistiques();
    }

    public void mostrarEstadistiques() {
        for (int i = 0; i < num_poblacio_activa; i++) {
            System.out.printf("%s -> edat: %d / total: %.2f%n", 
                poblacio_activa[i].getNom(), 
                poblacio_activa[i].getEdat(), 
                poblacio_activa[i].getCobrat());
        }
    }

    public static void main(String[] args) {
        Administracio admin = new Administracio();
        admin.iniciarSimulacio();
    }
}