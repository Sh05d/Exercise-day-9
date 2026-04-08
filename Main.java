package org.example;
import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        //Question 1
        try {
            System.out.println("Input first number: ");
            int number1 = scanner.nextInt();
            System.out.println("Input second number: ");
            int number2 = scanner.nextInt();

            System.out.println(number1 + " + " + number2 + " = " + (number1 + number2));
            System.out.println(number1 + " - " + number2 + " = " + (number1 - number2));
            System.out.println(number1 + " x " + number2 + " = " + (number1 * number2));
            System.out.println(number1 + " / " + number2 + " = " + (number1 / number2));
            System.out.println(number1 + " mod " + number2 + " = " + (number1 % number2));

        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (ArithmeticException e){
            System.out.println("Can't divide by 0");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 2
        try {
            System.out.println("Input a number: ");
            int numberQ2 = scanner.nextInt();

            for (int i = 1; i <= 10; i++) {
                System.out.println(numberQ2 + " x " + i + " = " + (numberQ2 * i));
            }

        }catch (InputMismatchException e){
            System.out.println("Sorry you didn't enter integer number");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 3
        try {
            System.out.println("Enter radius of circle");
            double radius = scanner.nextDouble();

            System.out.println("Perimeter is = " + (2 * Math.PI * radius));
            System.out.println("Area is = " + (Math.PI * (Math.pow(radius, 2))));

        }catch (InputMismatchException e){
            System.out.println("Sorry you didn't enter a number");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 4
        try {
            System.out.println("Enter the count of numbers");
            int count = scanner.nextInt();

            int sum = 0;
            for (int i = 0; i < count; i++) {
                System.out.println("Enter an integer");
                int integerQ4 = scanner.nextInt();
                sum += integerQ4;
            }
            double average = (double) sum / count;
            System.out.println("The average is: " + average);

        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 5
        try {
            System.out.println("Input the first number:");
            int number1Q5 = scanner.nextInt();
            System.out.println("Input the second number:");
            int number2Q5 = scanner.nextInt();
            System.out.println("Input the third number:");
            int number3Q5 = scanner.nextInt();
            boolean isEqual;
            int sumQ5 = number1Q5 + number2Q5;
            if (sumQ5 == number3Q5)
                isEqual = true;
            else
                isEqual = false;
            System.out.println("The result is: " + isEqual);

        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 6
        System.out.print("Input a word: ");
        String word = scanner.nextLine();

        reverseWord(word);



        //Question 7
        try {
            System.out.println("Enter a number:");
            int numberQ7 = scanner.nextInt();

            if (numberQ7 % 2 == 0)
                System.out.println("The number is Even");
            else
                System.out.println("The number is Odd");
        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 8
        try {
            System.out.println("Enter temperature in Centigrade:");
            double Centigrade = scanner.nextDouble();
            double Fahrenheit = (Centigrade * 1.8) + 32;
            System.out.println("Temperature in Fahrenheit is: " + Fahrenheit);
        }catch (InputMismatchException e){
            System.out.println("You didn't enter a number");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 9
        System.out.print("Input a string: ");
        String word_Q9 = scanner.nextLine();
        try {
            System.out.print("Input a number: ");
            int numberQ9 = scanner.nextInt();
            System.out.println(word_Q9.charAt(numberQ9));

        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (StringIndexOutOfBoundsException e){
            System.out.println("there is no character in this number");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 10
        try {
            double width = 5.6;
            double height = 8.5;

            double area = height * width;
            double perimeter = 2 * (height + width);

            System.out.printf("Area is " + width + " * " + height + " = %.2f\n", area);
            System.out.printf("Perimeter is 2*(" + width + " + " + height + ") = %.2f\n", perimeter);
        }catch (InputMismatchException e){
            System.out.println("Not a number"); //if height or width not number
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 11
        try {
            System.out.print("Input first integer:");
            int number1_Q11 = scanner.nextInt();
            System.out.print("Input second integer:");
            int number2_Q11 = scanner.nextInt();

            if (number1_Q11 == number2_Q11)
                System.out.println(number1_Q11 + " == " + number2_Q11);
            if (number1_Q11 != number2_Q11)
                System.out.println(number1_Q11 + " != " + number2_Q11);
            if (number1_Q11 < number2_Q11)
                System.out.println(number1_Q11 + " < " + number2_Q11);
            if (number1_Q11 > number2_Q11)
                System.out.println(number1_Q11 + " > " + number2_Q11);
            if (number1_Q11 <= number2_Q11)
                System.out.println(number1_Q11 + " <= " + number2_Q11);
            if (number1_Q11 >= number2_Q11)
                System.out.println(number1_Q11 + " >= " + number2_Q11);

        }catch (InputMismatchException e){
            System.out.println("Sorry you didn't enter integer number");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 12
        try {
            System.out.print("Input seconds: ");
            int seconds = scanner.nextInt();
            checkSecond(seconds);
            int hours = seconds / 3600;
            seconds = seconds - (hours * 3600); //calculate remaining seconds
            int minutes = seconds / 60;
            seconds = seconds - (minutes * 60); //calculate remaining seconds

            System.out.println(hours + ":" + minutes + ":" + seconds);
        }catch (InputMismatchException e){
            System.out.println("Sorry you didn't enter integer number");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 13
        try {
            System.out.print("Enter first number:");
            int number1_Q13 = scanner.nextInt();
            System.out.print("Enter second number:");
            int number2_Q13 = scanner.nextInt();
            System.out.print("Enter third number:");
            int number3_Q13 = scanner.nextInt();
            System.out.print("Enter fourth number:");
            int number4_Q13 = scanner.nextInt();

            if (number1_Q13 == number2_Q13 && number2_Q13 == number3_Q13 && number3_Q13 == number4_Q13)
                System.out.println("Numbers are equals");
            else
                System.out.println("Numbers are not equals!");

        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


        //Question 14
        try {
            System.out.print("Input a number:");
            int number_Q14 = scanner.nextInt();

            if (number_Q14 == 0)
                System.out.println("Number is zero");
            else if (number_Q14 > 0)
                System.out.println("Number is positive");
            else if (number_Q14 < 0)
                System.out.println("Number is negative");

        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 15
        int positive = 0;
        int negative = 0;
        int zero = 0;
        try {
            System.out.println("Enter numbers to count positives, negatives and zero to stop enter -1 (NOTE: -1 don't count)");
            do {
                int number_Q15 = scanner.nextInt();
                if (number_Q15 == -1) break;

                if (number_Q15 == 0)
                    zero += 1;
                else if (number_Q15 > 0)
                    positive += 1;
                else if (number_Q15 < 0)
                    negative += 1;

            } while (true);
        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println(positive+" positives\n"+zero+" zero\n"+negative+" negatives");



        //Question 16
        try {
            System.out.println("Enter integer number to reverse it :");
            int number_Q16 = scanner.nextInt();
            String string = Integer.toString(number_Q16); //convert the integer to string to be revers

            int lengtQ16 = string.length();
            String reverseString = "";
            for (int i = lengtQ16 - 1; i >= 0; i--) {
                reverseString = reverseString + string.charAt(i);
            }
            int reverseNumber = Integer.parseInt(reverseString);//return from string to int

            System.out.println(reverseNumber);
        }catch (InputMismatchException e){
            System.out.println("You didn't enter integer number");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 17
        try {
            System.out.print("Enter how many number you want to compare:");
            int count_Q17 = scanner.nextInt();
            int large = 0, small = 0;

            for (int i = 0; i < count_Q17; i++) {
                System.out.print("Enter the number:");
                int number_Q17 = scanner.nextInt();
                if (i == 0)
                    small = number_Q17;
                if (number_Q17 < small)
                    small = number_Q17;
                if (number_Q17 > large)
                    large = number_Q17;
            }
            System.out.println("The large number: " + large + "\nThe small number: " + small);
        }catch (InputMismatchException e){
            System.out.println("Invalid input");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        //Question 18
        System.out.println("Enter string:");
        String input_Q18 = scanner.nextLine();
        int lengthOfInput = input_Q18.length();
        int counter_Q18 =0;
        for(int i=0; i< lengthOfInput; i++){
            if('a' == input_Q18.charAt(i))
                counter_Q18++;

        }
        System.out.println("Numbers of a's: "+counter_Q18);

    }

    //Method question 6
    public static void reverseWord(String word){
    try {
        if (word.contains("0") || word.contains("1") || word.contains("2") || word.contains("3") || word.contains("4")
                || word.contains("5") || word.contains("6") || word.contains("7") || word.contains("8") || word.contains("9")
                || word.contains("!") || word.contains("@") || word.contains("#") || word.contains("$") || word.contains("%")
                || word.contains("^") || word.contains("&") || word.contains("*") || word.contains("(") || word.contains(")")
                || word.contains("_") || word.contains("-") || word.contains("+") || word.contains("=") || word.contains("\\")
                || word.contains("'") || word.contains("\"") || word.contains("?") || word.contains("<") || word.contains(">")
                || word.contains("/") || word.contains(",") || word.contains(".") || word.contains(":") || word.contains(";")
                || word.contains("~") || word.contains("}") || word.contains("{") || word.contains("[") || word.contains("]")
                || word.contains("|"))
            throw new Exception("you should enter a word");

        int lengthOfWord = word.length();

        System.out.print("Reverse word: ");
        for (int i = lengthOfWord - 1; i >= 0; i--) {
            System.out.print(word.charAt(i));
        }
    }catch (Exception e){
        System.out.println(e.getMessage());
    }
    }

    //Method Question 12
    public static void checkSecond(int second)throws Exception{
        if(second<0)
            throw new Exception("Second can't be negative");
    }


}
