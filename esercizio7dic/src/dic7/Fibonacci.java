package dic7;

public class Fibonacci {

	    public void mostraSequenza() {

	        int primo = 0;
	        int secondo = 1;
	        int somma;

	        while (primo < 100) {

	            System.out.print(primo + " ");

	            somma = primo + secondo;

	            primo = secondo;

	            secondo = somma;

	        }

	    }

	}
