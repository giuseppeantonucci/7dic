package dic7;
import java.util.ArrayList;
import java.util.Scanner;

public class ListaNomi {

    public ArrayList<String> nomi = new ArrayList<String>();

    public void inserisciNomi() {

        Scanner input = new Scanner(System.in);

        System.out.print("Inserisci un nome: ");

        String nome = input.nextLine();

        while (!nome.equalsIgnoreCase("stop")) {

            nomi.add(nome);

            System.out.print("Inserisci un nome: ");

            nome = input.nextLine();

        }
 input.close();
    }

    public void stampaLista() {

        System.out.println("Lista dei nomi:");

        for (String nome : nomi) {

            System.out.println(nome);
           
        }

    }
   
}