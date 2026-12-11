package esercizio7dic;

public class TavolaPitagorica {

	public static void main(String[] args) {

		        for (int riga = 1; riga <= 10; riga++) {

		            for (int colonna = 1; colonna <= 10; colonna++) {

		                int risultato = riga * colonna;

		                System.out.printf("%4d", risultato);

		            }

		            System.out.println();

		        }

		    }

		}