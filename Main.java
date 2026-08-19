// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {

//         Scanner scanner = new Scanner(System.in);

//         System.out.print("Enter your name: ");
//         String name = scanner.nextLine();

//        System.out.print("Enter your age: ");
//         int age = scanner.nextInt();

//          System.out.print("Enter your gpa: ");
//         double gpa = scanner.nextDouble();

//          System.out.print("are you a student? (true/false): ");
//         boolean isStudent = scanner.nextBoolean();


//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//         System.out.println("GPA: " + gpa);

//         if (isStudent) {
//             System.out.println("You are a student.");
//         } else {
//             System.out.println("You are not a student.");
//         }

        

//         scanner.close();
//     }
// }


// import java.util.Scanner;   // plug in the input tool

// public class Main {
//     public static void main(String[] args) {

//         Scanner scanner = new Scanner(System.in);   // create the "ear" that listens for input

//         // Step 1: declare empty boxes to fill in later
//         String adjective1;
//         String noun1;
//         String adjective2;
//         String verb1;
//         String adjective3;

//         // Step 2: ask + fill each box one at a time
//         System.out.print("Enter an adjective (description): ");
//         adjective1 = scanner.nextLine();

//         System.out.print("Enter a noun (animal or person): ");
//         noun1 = scanner.nextLine();

//         System.out.print("Enter an adjective (description): ");
//         adjective2 = scanner.nextLine();

//         System.out.print("Enter a verb ending with -ing (action): ");
//         verb1 = scanner.nextLine();

//         System.out.print("Enter an adjective (description): ");
//         adjective3 = scanner.nextLine();

//         // Step 3: build the story using the filled-in words
//         System.out.println("\nToday I went to a " + adjective1 + " zoo.");
//         System.out.println("In an exhibit, I saw a " + noun1 + ".");
//         System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
//         System.out.println("I was " + adjective3 + "!");

//         scanner.close();   // clean up, we're done
//     }
// }

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args){
//         Scanner scanner = new Scanner(System.in);
//         String item;
//         int quantity;
//         double price;
//         double total;
//         char currency = 0;

//         System.out.print("Enter the item name: ");
//         item = scanner.nextLine();
//         System.out.print("Enter the quantity: ");
//         quantity = scanner.nextInt();
//         System.out.print("Enter the price: ");
//         price = scanner.nextDouble();
//         total = quantity * price;
//         System.out.println("Total cost: " + total);
//         scanner.close();
//     }
// }



// import java.util.Scanner;


// public class Main {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         double principal;
//         double rate;
//         int years;   
//         int compoundingsPerYear;
//         double amount;

//         System.out.print("Enter the principal amount: ");
//         principal = scanner.nextDouble();
//         System.out.print("Enter the annual interest rate (in decimal): ");
//         rate = scanner.nextDouble() / 100;
//         System.out.print("Enter the time in years: ");
//         years = scanner.nextInt();
//         System.out.print("Enter the number of times interest is compounded per year: ");
//         compoundingsPerYear = scanner.nextInt();

//         amount = principal * Math.pow((1 + rate / compoundingsPerYear), compoundingsPerYear * years);
//         System.out.printf("The amount after %d years is: %.2f%n", years, amount);

//         scanner.close();    
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         // method = a block of reusable code that is executed when called ()

//         happyBirthday("Spongebob", 30);
//         // calling the method, passing in values
//     }

//     static void happyBirthday(String name, int age) {
//         System.out.println("Happy Birthday to you!");
//         System.out.printf("Happy Birthday dear %s!\n", name);
//         System.out.printf("You are %d years old!\n", age);
//         System.out.println("Happy Birthday to you!\n");
//     }

//     static double square(double number) {
//         return number * number;
//     }

//     static double cube(double number) {
//         return number * number * number;
//     }

//     static String getFullName(String first, String last) {
//         return first + " " + last;
//     }

//     static boolean ageCheck(int age) {
//         if (age >= 18) {
//             return true;
//         } else {
//             return false;
//         }
//     }
// }

// import java.util.Scanner;

// public class Main {

//     static Scanner scanner = new Scanner(System.in);

//     public static void main(String[] args) {
    
//         // declare variables

//         double balance = 0.0;
//         boolean isRunning = true;
//         int choice;

//          while (isRunning){

//              // display the menu

//         System.out.println("Welcome to the Bank!");
//         System.out.println("1. Show Balance");
//         System.out.println("2. Deposit");
//         System.out.println("3. Withdraw");
//         System.out.println("4. Exit");

//         // get and process user input

//         System.out.print("Enter your choice: ");
//         choice = scanner.nextInt();

//         switch(choice) {
//             case 1:
//                showBalance(balance);
//                 break;
//             case 2:
//                 balance += deposit();
//                 break;
//             case 3:
//                 balance -= withdraw(balance);
//                 break;
//             case 4:
//                 System.out.println("Exit");
//                 isRunning = false;
//                 break;
//             default:
//                 System.out.println("Invalid choice. Please try again.");
//         }      
//         }
//         scanner.close();
//  }

//  static void showBalance(double balance) {
//     System.out.printf("Your balance is: %.2f\n", balance);
//  }

//  static double deposit(){


//     double amount;
//     System.out.print("Enter the amount to deposit: ");
//     amount = scanner.nextDouble();

//     if (amount > 0) {
//         return amount;
//     } else {
//         System.out.println("Invalid amount. Please try again.");
//         return 0;
//     }

//  }

//  static double withdraw(double balance) {
//     double amount;
//     System.out.print("Enter the amount to withdraw: ");
//     amount = scanner.nextDouble();

//     if (amount > 0 && amount <= balance) {
//         return amount;
//     } else {
//         System.out.println("Invalid amount. Please try again.");
//         return 0;
//     }
//  }

 

    
// }

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
       
//         Scanner scanner = new Scanner(System.in);

//         String[] names = new String[5];

//         for(int i = 0 ; i < names.length; i++) {
//             System.out.print("Enter name " + (i + 1) + ": ");
//             names[i] = scanner.nextLine();
//         }
//         for(String name : names) {
//             System.out.println("Hello, " + name + "!");
//         }
//         scanner.close();
//     }
// }


// public class Main {
//     public static void main(String[] args) {
//         int[] numbers = {2,5,6,1,0,3,4,7,8,9};
//         int target = 3;

//         for(int i = 0; i < numbers.length; i++) {
//             if(target == numbers[i]) {
//                 System.out.println("Found " + target + " at index " + i);
//                 break;
//                 }
//             }

        
//     }
// }

