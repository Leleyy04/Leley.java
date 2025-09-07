import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

class Person {
    String name;
    int age;
    
    
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    
    String getInfo() {
        return name + " is " + age + " years old";
    }
}

public class Tabilin {
    public static void main(String[] args) {
        
        LocalDateTime myDateObj = LocalDateTime.now();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate = myDateObj.format(myFormatObj);
        
        // Print the formatted date instead of the raw date object
        System.out.println("Current date and time: " + formattedDate);
        
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Enter first person name: ");
        String name1 = scanner.nextLine();
        
        
        System.out.print("Enter first person age: ");
        int age1 = scanner.nextInt();
        scanner.nextLine(); 
        
        
        System.out.print("Enter second person name: ");
        String name2 = scanner.nextLine();
        
        System.out.print("Enter second person age: ");
        int age2 = scanner.nextInt();
        
        Person person1 = new Person(name1, age1);
        Person person2 = new Person(name2, age2);
        
        
        String info1 = person1.getInfo();
        String info2 = person2.getInfo();
        
        System.out.println("\nPerson 1: " + info1);
        System.out.println("Person 2: " + info2);
        
        
    }
}