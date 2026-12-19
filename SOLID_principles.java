
// S - Single Responsibility Principle
// Each class has only one responsibility.

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Invoice {
    void generateInvoice() {
        System.out.println(" Invoice Generated ");
    }
}

// O - Open/Closed Principle
// Open for extension, closed for modification.
@FunctionalInterface 
interface Payment {
    void pay();
}

class UpiPayment implements Payment {
    @Override 
    public void pay() {
        System.out.println("Paid through UPI");
    }
}

class CardPayment implements Payment {
    @Override 
    public void pay() {
        System.out.println("Paid through Card");
    }
}

// L - Liskov Substitution Principle
// Child objects can replace their parent objects.

abstract class Bird {
//PARENT
    abstract void fly();

    void eat() {
        System.out.println("Bird is eating");
    }
}

class Sparrow extends Bird {
    @Override //CHILD
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class Owl extends Bird {
    @Override 
    public void fly() {
        System.out.println("Owl is flying, But \"Quitly\" ");
    }
}

// I - Interface Segregation Principle
// Separate small interfaces instead of one large interface.

@FunctionalInterface //both

interface Printer {
    void print();
}

interface Scanner {
    void scan();
}

class OfficeMachine implements Printer, Scanner {
    @Override 
    public void print() {
        System.out.println("Printing document");
    }

    @Override 
    public void scan() {
        System.out.println("Scanning document");
    }
}

// D - Dependency Inversion Principle
// Depend on abstraction, not concrete classes.

interface Database {
    void connect();
}

class MySQL implements Database {
    public void connect() {
        System.out.println("MySQL Connected");
    }
}

class Application {
    private Database db;

    Application(Database db) {
        this.db = db;
    }

    void start() {
        db.connect();
    }
}

// Main Class
public class SOLID_principles {
    public static void main(String[] args) {

        // SRP
        // Customer c = 
        new Customer("Ansh");
        Invoice invoice = new Invoice();
        invoice.generateInvoice();

        // OCP
        Payment p = new UpiPayment();
        p.pay();

        Payment p2 = new CardPayment();
        p2.pay();

        // LSP
        Bird b = new Sparrow();
        b.eat();
        Owl b1 = new Owl();
        b1.eat();

        // ISP
        OfficeMachine machine = new OfficeMachine();
        machine.print();
        machine.scan();

        // DIP
        Database database = new MySQL();
        Application app = new Application(database);
        app.start();
    }
}
