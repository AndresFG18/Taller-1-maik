import java.util.HashMap;

public class paises {
    
    public static void main(String[] args) {
        HashMap<String, String> paises = new HashMap<>();
        
        paises.put("Colombia", "Bogota");
        paises.put("Brasil", "Brasilia");
        paises.put("Ecuador", "Quito");
        paises.put("Argentina", "Buenos Aires");

        for (String pais : paises.keySet()) {
            System.out.println(pais + " su capital es " + paises.get(pais));
        }
        System.out.println();
        
        String paiscafe = "Colombia";

        String colombia = paises.get("Colombia");
        System.out.println("La capital  de " + paiscafe + " es " + colombia);
        

    }
}
