import java.util.Scanner;
import java.util.regex.MatchResult;
public class MyFirstJavaApp {
    public static void main(String[] args) {
        //Single Class Inline Methods
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello, "+args[0]+"!");
        System.out.println("What is your name? ");
        String name = scanner.nextLine();
        System.out.println("Nice to meet you "+ name+"!");

        //Multiple Class Methods Invoking
        System.out.println("Class 1 Says : "+Class1.getMessage());
        System.out.println("Class 2 Says : "+Class2.getMessage());

        String wordsAndNumbers = """
                Longing rusted furnace
                daybreak 17 benign 
                9 homecoming 1 
                freight car
                """;
        try (Scanner scanner1 = new Scanner(wordsAndNumbers)) {
            scanner1.findAll("e").map(MatchResult::group).forEach(System.out::println);
        }

        // Interface, Class & Static & instance Variable Practice

        // Static Variable
        VariablesPractice vp = new VariablesPractice();
        System.out.println("\n---------- Static Variable Example ---------- ");
        System.out.println("Today's date is : "+vp.getTodayDate());
        VariablesPractice.todayDate = "2024-06-01";
        System.out.println("Changed date is : "+vp.getTodayDate());

        // Instance Variable
        System.out.println("\n---------- Instance Variable Example ---------- ");
        System.out.println("Today's date is : "+vp.getTodayDate1("2024-06-01"));
        System.out.println("Today's date is : "+vp.getTodayDate1("2024-06-02"));
        System.out.println("Today's date is : "+vp.getTodayDate1("2024-06-03"));
    }
}

class Class1{
    static String getMessage(){
        return "Hello from Class1!";
    }
}

class Class2{
    static String getMessage(){
        return "Hello From Class2!";
    }
}