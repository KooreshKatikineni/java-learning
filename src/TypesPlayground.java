public class TypesPlayground {
    static void main (String[] args) {
        int age = 25;
        int year = 2026;
        int salary = 50000;
        long population = 8000000L;
        float price = 99.5f;
        double rating = 4.5;
        char grade = 'A';
        boolean isActive = true;
        int a = 10;
        int b = 3;
        int number = 100;
        double widened = number;
        double priced = 99.99;
        int narrowed = (int) price;
        String first = new String("Java");
        String second = new String("Java");

        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Salary: " + salary);
        System.out.println("Population: " + population);
        System.out.println("Price: " + price);
        System.out.println("Rating: " + rating);
        System.out.println("Grade: " + grade);
        System.out.println("Active: " + isActive);

        System.out.println("Integer division: " + (a/b));
        System.out.println("Decimal division: " + (10.0 / 3));

        System.out.println("Widening: " + widened);
        System.out.println(("Narrowing: " + narrowed));

        System.out.println("Using == : " + (first == second));
        System.out.println("Using equals(): " + first.equals(second));
    }
}
