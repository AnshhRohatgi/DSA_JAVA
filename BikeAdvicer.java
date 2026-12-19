
/*
company :input
model : input
cc : input

output : matched
*/

import java.util.ArrayList;

class Details {
    static ArrayList<String> company = new ArrayList<>();
    ArrayList<String> model = new ArrayList<>();
    ArrayList<Integer> CC = new ArrayList<>();

    int cc;

    Details() {

        company.add("Royal Enfield");

        company.add("Honda");

        company.add("Suzuki");

        company.add("yamaha");

        company.add("kawasaki");

        // 125
        model.add("Activa"); //1
        model.add("Access");
        model.add("Burgman");
        model.add("Fasino"); // 4

        // 125-250

        model.add("Arrox"); //5
        model.add("hunter");
        model.add("R15");
        model.add("Karizma"); // 8

        // 250-350
        model.add("Standard");
        model.add("Classic");
        model.add("Electra");
        model.add("Intruder"); // 12

        // 350-600
        model.add("Gixer");
        model.add("R 3.5");
        model.add("CBZ"); // 15

        // 600-650
        model.add("GT650");
        model.add("Thunder Bird");
        model.add("ZX 6R"); // 18

        // 650-900
        model.add("Z900"); // 19

        // 900-1000
        model.add("CB1000 RR");
        model.add("Katana");
        model.add("R1 M");
        model.add("Ninja H2");
        model.add("ZX 10R");
        model.add("Z1000"); // 25

        CC.add(125);
        CC.add(250);
        CC.add(350);
        CC.add(600);
        CC.add(650);
        CC.add(900);
        CC.add(1000);

    }

    public ArrayList<String> getCompany() {
        return company;
    }

    public ArrayList<String> getModel() {
        return model;
    }

    public ArrayList<Integer> getCC() {
        return CC;
    }

    String Check(int cc) {

        if (cc <= 125) {
            for (int i = 0; i < 4; i++) {
                System.out.println(model.get(i));
            }
        } else if (cc <= 250 && cc > 125) {
            for (int i = 4; i < 8; i++) {
                System.out.println(model.get(i));
            }
        } else if (cc <= 350 && cc > 250) {
            for (int i = 8; i < 12; i++) {
                System.out.println(model.get(i));
            }
        } else if (cc <= 600 && cc > 350) {
            for (int i = 12; i < 15; i++) {
                System.out.println(model.get(i));
            }
        } else if (cc <= 650 && cc > 600) {
            for (int i = 15; i < 18; i++) {
                System.out.println(model.get(i));
            }
        } else if (cc <= 900 && cc > 650) {
            System.out.println(model.get(18));
        } else if (cc <= 1001 && cc > 900) {
            for (int i = 19; i < 25; i++) {
                System.out.println(model.get(i));
            }
        } else {
            System.out.println("Invalid");
        }
        return null;
    }

    String CheckComp(String Company) {

        if (Company == "Royal Enfield") {
            System.out.println(Details.company.get(0));
            System.out.println(model.get(5));
            System.out.println(model.get(8));
            System.out.println(model.get(9));
            System.out.println(model.get(10));
            System.out.println(model.get(15));
            System.out.println(model.get(16));
        }

        else if (Company == "Honda") {
            System.out.println(Details.company.get(1));
            System.out.println(model.get(0));
            System.out.println(model.get(7));
            System.out.println(model.get(14));
            System.out.println(model.get(19));
        }

        else if (Company == "Suzuki") {
            System.out.println(Details.company.get(2));
            System.out.println(model.get(1));
            System.out.println(model.get(2));
            System.out.println(model.get(11));
            System.out.println(model.get(12));
            System.out.println(model.get(20));
        }

        else if (Company == "Yamaha") {
            System.out.println(Details.company.get(3));
            System.out.println(model.get(3));
            System.out.println(model.get(4));
            System.out.println(model.get(6));
            System.out.println(model.get(14));
            System.out.println(model.get(21));
        }
        
        else if (Company == "Kawasaki") {
            System.out.println(Details.company.get(4));
            System.out.println(model.get(17));
            System.out.println(model.get(18));
            System.out.println(model.get(22));
            System.out.println(model.get(23));
            System.out.println(model.get(24));
        }
        return null;
    }
}

public class BikeAdvicer {
    public static void main(String[] args) {

        Details B = new Details();
        B.Check(1000);
        System.out.println("\nFind by Company : ");
        B.CheckComp("Royal Enfield");
         System.out.println("\n");
        B.CheckComp("Kawasaki");

        // System.out.println(B.model + "\n");

    }
}

// [Activa, Access, Burgman, Fasino,
// Arrox, hunter, R15, Karizma,
// Standard, Classic, Electra, Intruder, Gixer,
// R30, CBZ,
// GT650, Thunder Bird, ZX 6R,
// Z900,
// CB1000 RR, Katana, R1 M, Ninja H2, ZX 10R, Z1000]