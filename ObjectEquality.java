
// class Student {
//     String name;

//     Student(String name) {
//         this.name = name;
//     }
// }

// public class ObjectEquality {
//     public static void main(String[] args) {

//         Student s1 = new Student("Anshh");
//         Student s2 = new Student("Anshh");

//         System.out.println(s1 == s2);                           // FALSE
//         System.out.println(s1.equals(s2));                      // FALSE
//     }

// }

import java.util.Objects;

class Student2 {
    private String name;
    private int age;

    Student2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student2)) {
            return false;
        }

        Student2 S = (Student2) obj;
        return age == S.age && Objects.equals(name, S.name);
    }

}

public class ObjectEquality {
    public static void main(String[] args) {

        Student2 S1 = new Student2("Anshh", 19);
        Student2 S2 = new Student2("Anshh", 19);

        System.out.println(S1 == S2); // FALSE
        System.out.println(S1.equals(S2)); // TRUE

        String a = "Ansh";
        String b = "Ansh";

        System.out.println(a.hashCode());    // returns a hash code {  a.equals(b) = a.hashCode() == b.hashCode()  }
        System.out.println(b.hashCode());

    }
}

// THIS DOSEN'T WORK WITH DOUBLE DATATYPE
