import java.util.LinkedHashSet;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Bienvenidos a la fiesta de los super heroes!");git

    Set <String> superHeroes = new  LinkedHashSet<>();
        superHeroes.add("Spiderman");
        superHeroes.add("Batman");
        superHeroes.add("Hulk");
        superHeroes.add("Robin");
        superHeroes.add("Iron Man");
        superHeroes.add("CatWoman");
        superHeroes.add("superman");
        superHeroes.add("Spider wen");


        if ( superHeroes.contains("Spiderman")) {
            System.out.println("Spiderman esta en la fiesta ");

        }
        superHeroes.remove("Hulk");

        if (!superHeroes.contains("Hulk")) {
            System.out.println("Hulk se ha ido de la fiesta");
            }

        superHeroes.add("Superman");
        if (superHeroes.isEmpty()) {
            System.out.println("la fiesta ha terminado todos se han ido");

        } else{
        System.out.println("la fiesta continua aun hay " + superHeroes.size()+ " superHeroes");
        
        }
        System.out.println("¿Quienes estan aun en la fiesta");
        for (String superHeroe : superHeroes) {
            System.out.println(superHeroe);


        } {
            
}

        }


    }


