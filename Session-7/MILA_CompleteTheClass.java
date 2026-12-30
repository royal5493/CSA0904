/**
 * CSA0904 - Programming in Java | Session 7
 * MILA POGIL Activity: Complete the Class (Book, Account, Student)
 * Demonstrates Classes, Objects, Reference Variables, and Stack vs Heap allocation.
 */

class Book {
    String title;
    String author;
    double price;

    void setDetails(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.printf("Book[Title='%s', Author='%s', Price=Rs.%.2f]%n", title, author, price);
    }
}

class Account {
    String accountNo;
    String holderName;
    double balance;

    void init(String accNo, String name, double initialBalance) {
        accountNo = accNo;
        holderName = name;
        balance = initialBalance;
    }

    void credit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void display() {
        System.out.printf("Account[No=%s, Holder='%s', Balance=Rs.%.2f]%n", accountNo, holderName, balance);
    }
}

class Student {
    String regNo;
    String name;
    int[] marks;

    void setStudent(String r, String n, int[] m) {
        regNo = r;
        name = n;
        marks = m;
    }

    double average() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    void display() {
        System.out.printf("Student[RegNo=%s, Name='%s', Avg=%.2f]%n", regNo, name, average());
    }
}

public class MILA_CompleteTheClass {
    public static void main(String[] args) {
        System.out.println("=== Session 7 MILA: Complete the Class ===");

        // 1. Book object on Heap, reference 'b1' on Stack
        Book b1 = new Book();
        b1.setDetails("Effective Java", "Joshua Bloch", 799.00);
        b1.display();

        // Reference aliasing demonstration (b2 points to same Heap object as b1)
        Book b2 = b1;
        b2.price = 699.00;
        System.out.print("After updating b2.price (alias of b1): ");
        b1.display();

        // 2. Account object
        Account acc = new Account();
        acc.init("ACC1001", "N. Jashwanth Royal", 5000.00);
        acc.credit(1500.00);
        acc.display();

        // 3. Student object
        Student s1 = new Student();
        s1.setStudent("192424256", "N. Jashwanth Royal", new int[]{92, 88, 95, 90});
        s1.display();
    }
}
