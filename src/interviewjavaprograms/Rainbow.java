package interviewjavaprograms;

public class Rainbow {
	
	public static void main(String[] args) {
		

		        String[] colors = {
		            "\u001B[31m", // Red
		            "\u001B[33m", // Yellow
		            "\u001B[32m", // Green
		            "\u001B[36m", // Cyan
		            "\u001B[34m", // Blue
		            "\u001B[35m"  // Magenta
		        };

		        String reset = "\u001B[0m";
		        String heart = "A";

		        for (String color : colors) {
		            System.out.print(color + heart + " ");
		        }
		        System.out.println(reset);
		    }
		

	}


