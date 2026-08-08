package org.example.aifundamentals2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class AiFundamentals2Application {

    public static void main(String[] args) {
        // Prompt the user for lower and upper bounds, then print squares
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter lower bound: ");
        int lowerBound = scanner.nextInt();
        System.out.print("Enter upper bound: ");
        int upperBound = scanner.nextInt();

        printSquares(lowerBound, upperBound);

        // Start Spring application after printing
        SpringApplication.run(AiFundamentals2Application.class, args);
        scanner.close();
    }

    public static void printSquares(int lowerBound, int upperBound){
        for(int i = lowerBound; i<= upperBound; i++){
            System.out.println( i+"squared is "+(i*i));
        }
    }

}
