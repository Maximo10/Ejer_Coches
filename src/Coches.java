public class Coches extends Thread{
    String nombre;
    int distacnia_recorrida;
    int velocidad_maxima;
    int distancia_fin;

    public Coches(String nombre,int velocidad_maxima){
        this.nombre=nombre;
        this.velocidad_maxima=velocidad_maxima;
        this.distacnia_recorrida=0;
        this.distancia_fin=distancia_fin;
    }
    @Override
    public void run(){
        System.out.println("La carrera ha enpezado...");
        while (distacnia_recorrida<=distancia_fin){
            System.out.println(nombre + "Ha iniciado la carrera con " + (distacnia_recorrida+1) + " de "+ distancia_fin);
            try{
                int velocidad_alcanzada=(int) (Math.random())
            }
        }
    }
}