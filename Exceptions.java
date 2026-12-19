
import java.io.FileReader;
import java.io.IOException;
// import java.io.SyncFailedException;

class File_Reader implements AutoCloseable {
    // Java interface that allows a resource to be automatically closed 

    private final FileReader /*built in java class */ reader /* variable */;

    //Constructor 
    File_Reader(String fileName) throws IOException {
        reader = new FileReader(fileName);
        // this.reader = fileName;
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }

    public static void main(String[] args) throws IOException {

        // suppress warning exception 
        try (@SuppressWarnings("unused")
        File_Reader file = new File_Reader("varargs.java")) {
            // Read the file here.
        }
        // Exception in thread "main" java.io.FileNotFoundException: data.txt (The system cannot find the file specified)
    }
}

//  TRY - CATCH

class Try_Catch {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            System.out.println(a / b);
        }

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program continues");
    }
}

// MULTIPLE CATCH BLOCKS

class Array_Length_Exception {
    public static void main(String[] args) {

        try {
            int[] arr = {10, 20, 30};

            System.out.println(arr[5]);
        }

        catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

        catch (Exception e) {
            System.out.println("General exception");

                    //  Invalid array index
        }
    }
}

// FINALLY 

class Finally {
    public static void main(String[] args) {

        try {
            int a = 10 / 2;
            System.out.println(a);
        }

        catch (Exception e) {
            System.out.println("Error occurred");
        }

        finally {
            System.out.println("Finally executed");

            //   5
            //   Finally executed
        }
    }
}

// THROW 

class Age_Exceptions {
    public static void main(String[] args) {

        int age = 16;

        if (age < 18) {
            System.out.println("Not Eligible ");
            throw new IllegalArgumentException("Not eligible");
        }

        // Exception in thread "main" java.lang.IllegalArgumentException: Not eligible
        System.out.println("Eligible");
    }
}

// THROWS

class IO_Exception {

    static void checkFile() throws IOException {
        throw new IOException("File error");
    }

    public static void main(String[] args) {

        try {
            checkFile();
        }

        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

// flowchart TD
//     A([Start]) --> B[Enter try block]
//     B --> C[Divide 10 by 0]
//     C --> D{Exception occurs?}
//     D -->|Yes| E[Find matching catch]
//     E --> F[Catch ArithmeticException]
//     F --> G[Print error message]
//     G --> H[Continue program]
//     D -->|No| I[Continue try]
//     I --> H
//     H --> J([End])

/*
flowchart TD
    A[main method] --> B[Call divide]
    B --> C[Exception occurs]
    C --> D[divide has no handler]
    D --> E[Exception propagates to main]
    E --> F[main catches exception]
    F --> G[Program continues]
*/

// CUSTOM EXCEPTIONS 

class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {

    private int balance = 5000;

    void withdraw(int amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        balance = balance - amount;

        System.out.println("Withdrawal successful");
        System.out.println("Balance: " + balance);
    }
}

public class Exceptions {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        try {

            account.withdraw(800);
            // Withdrawal successful
            // Balance: 4200
            // Program completed

            account.withdraw(8000);
            // Insufficient balance
            // Program completed

        } catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }

        System.out.println("Program completed");
    }
}


/*
!FileReader: Reads characters from a file.
?private: Restricts direct access to the field.
?final: Prevents reassignment of the reader reference.
~implements AutoCloseable: Allows your custom class to be used as an auto-closeable resource.
!throws IOException: Declares that an I/O exception may propagate.
^@Override: Confirms that your method implements or overrides a method.
~close(): Releases the file resource.
~try-with-resources:	Automatically calls close() when the try block finishes.
!FileNotFoundException: Means Java could not open the requested file.
*/