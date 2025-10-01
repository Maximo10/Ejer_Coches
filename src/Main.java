public class Main {
    public static void main(String[] args) {
        int distanciaMeta = 1000;

        Coches coche1 = new Coches("Ferrari", 150, distanciaMeta);
        Coches coche2 = new Coches("Lamborghini", 180, distanciaMeta);
        Coches coche3 = new Coches("Porsche", 160, distanciaMeta);
        Coches coche4 = new Coches("McLaren", 170, distanciaMeta);

        coche1.start();
        coche2.start();
        coche3.start();
        coche4.start();
    }
}