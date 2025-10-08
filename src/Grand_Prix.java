import java.util.ArrayList;
import java.util.List;
public class Grand_Prix {
    private static List<String> Podio= new ArrayList<>();

    public static void ver_podio (String nombre){
        Podio.add(nombre);
        if(Podio.size()==4){
            System.out.println("\n Podio \n");
            for (int i = 0; i < Podio.size(); i++) {
                String medalla;
                switch(i) {
                    case 0:
                        medalla = "🥇";
                        break;
                    case 1:
                        medalla = "🥈";
                        break;
                    case 2:
                        medalla = "🥉";
                        break;
                    default:
                        medalla = "🏁";
                }
                System.out.println(medalla + "¡ Posición " + (i + 1) + ": " + Podio.get(i) + "!");
            }

        }
    }
}
