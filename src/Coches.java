public class Coches extends Thread {
    String nombre;
    int distanciaRecorrida;
    int velocidadMaxima;
    int distanciaFin;

    public Coches(String nombre, int velocidadMaxima, int distanciaFin) {
        this.nombre = nombre;
        this.velocidadMaxima = velocidadMaxima;
        this.distanciaRecorrida = 0;
        this.distanciaFin = distanciaFin;
    }

    @Override
    public void run() {
        System.out.println(nombre + " ha iniciado la carrera con velocidad máxima de " + velocidadMaxima);

        while (distanciaRecorrida < distanciaFin) {
            // avanzar una cantidad aleatoria hasta su velocidad máxima
            int avance = (int)(Math.random() * velocidadMaxima) + 1;
            distanciaRecorrida += avance;

            if (distanciaRecorrida > distanciaFin) {
                distanciaRecorrida = distanciaFin;
            }

            System.out.println(nombre + " lleva recorridos " + distanciaRecorrida + " de " + distanciaFin + " metros.");

            try {
                Thread.sleep(500); // pausa para ver la simulación
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("🏁 " + nombre + " ha llegado a la meta!");
    }
}
