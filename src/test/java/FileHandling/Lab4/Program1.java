package FileHandling.Lab4;
import java.io.*;
public class Program1 {
	

	    public static void main(String[] args) {
	        String filePath = "Program1.txt"; 

	        try {
	            FileReader reader = new FileReader("E:\\Lab4\\Program1.txt");
	            StringBuilder contentBuilder = new StringBuilder();
	            int ch;

	            while ((ch = reader.read()) != -1) {
	                contentBuilder.append((char) ch);
	            }
	            contentBuilder.reverse();
	            FileWriter writer = new FileWriter("E:\\Lab4\\Program1.txt");
	            writer.write(contentBuilder.toString());
	            writer.close();

	            System.out.println("File content reversed successfully.");
	        } 
	        catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}

