public class Coches extends Thread {
    String nombre;
    int distanciaRecorrida;
    int velocidadMaxima;
    int distanciaFin;
    Grand_Prix Gran_Premio;

    //Vasriable para establecer la posicion de llegada
    //static int posicionLlegada=1;

    public Coches(String nombre, int velocidadMaxima, int distanciaFin,Grand_Prix Gran_Premio ) {
        this.nombre = nombre;
        this.velocidadMaxima = velocidadMaxima;
        this.distanciaRecorrida = 0;
        this.distanciaFin = distanciaFin;
        this.Gran_Premio=Gran_Premio;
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
        Gran_Premio.ver_podio(nombre);
        // Asignar posición de llegada
        //System.out.println("🏆 " + nombre + " ha llegado en la posición " + posicionLlegada);
        //posicionLlegada++;
    }
}
