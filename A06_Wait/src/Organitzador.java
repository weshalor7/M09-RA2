package src;
public class Organitzador {
    public static void main(String[] args) {
        Esdeveniment esdeveniment = new Esdeveniment(5);
        int numAssistents = 10;

        for (int i = 0; i < numAssistents; i++) {
            Assistent assistent = new Assistent("Assistent-" + i, esdeveniment);
            assistent.start();
        }
    }
}