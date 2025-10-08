public class Main {
    public static void main(String[] args) {
        int distanciaMeta = 1000;

        Grand_Prix Gran_premio = new Grand_Prix();

        Coches coche1 = new Coches("Ferrari 🚗", 150, distanciaMeta, Gran_premio);
        Coches coche2 = new Coches("Lamborghini 🏎️", 180, distanciaMeta, Gran_premio);
        Coches coche3 = new Coches("Porsche 🚙", 160, distanciaMeta, Gran_premio);
        Coches coche4 = new Coches("McLaren 🚕", 170, distanciaMeta, Gran_premio);

        coche1.start();
        coche2.start();
        coche3.start();
        coche4.start();
    }
}
