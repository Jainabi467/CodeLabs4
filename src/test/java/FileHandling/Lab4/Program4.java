package FileHandling.Lab4;
import java.util.ArrayList;
import java.util.Collections;
public class Program4 
{
		public static void main(String [] args) {
	        ArrayList<String> products = new ArrayList<>();

	        products.add("Mouse");
	        products.add("Keyboard");
	        products.add("Monitor");
	        products.add("Laptop");
	        products.add("Printer");
	        Collections.sort(products);
        System.out.println("Sorted Product Names:");
	        for (String product : products) {
	            System.out.println(product);
	        }
	    }
	}


