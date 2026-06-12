package demoapi;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Question: ");
        String ques = sc.nextLine();

        String answer;
		try {
			answer = apiService.getquestion(ques);
			  System.out.println("\n===== Gemini Response =====\n");
		        System.out.println(answer);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

      
        sc.close();
    }
}