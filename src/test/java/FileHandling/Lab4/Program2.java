package FileHandling.Lab4;

	import java.io.File;
	import java.io.FileNotFoundException;
	import java.util.Scanner;

	public class Program2 {
	    public static void main(String[] args) {
	        try {
	            File file = new File("E:\\Lab4\\numbers.txt");
	            Scanner scanner = new Scanner(file);

	            if (scanner.hasNextLine()) {
	                String line = scanner.nextLine();
	                String[] arr = line.split(",");

	                System.out.println("Even numbers:");
	                for (int i = 0; i < arr.length; i++) {
	                    int num = Integer.parseInt(arr[i].trim());
	                    if (num % 2 == 0) {
	                        System.out.print(num + " ");
	                    }
	                }
	            }

	        } 
	        catch (FileNotFoundException e) {
	            System.out.println("File not found.");
	        }
	    }
	}


