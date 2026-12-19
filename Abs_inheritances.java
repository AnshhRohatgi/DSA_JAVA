
abstract class engine {

    // private String E = "V6";
    private int speed;
    public int gears = 0;

    void setspeed(int speed) {
        this.speed = speed;
    }

    void setgears(int gears) {
        this.gears = gears;
    }

    int getspeed() {
        return speed;
    }

    // int getgears(){
    // return gears;
    // }

}

abstract class accelerator extends engine {
    boolean clutch = false;

    protected void speed(int kmph) {
        if (kmph == 0) {
            clutch = true;
        }
        if (kmph <= 10) {
            gears = 1;
        } else if (kmph > 10 && kmph <= 25) {
            gears = 2;
        } else if (kmph > 25 && kmph <= 50) {
            gears = 3;
        } else if (kmph > 50 && kmph <= 80) {
            gears = 4;
        } else if (kmph > 80 && kmph <= 120) {
            gears = 5;
        } else {
            gears = 6;
        }
    }

}

abstract class features extends accelerator {
    boolean ADAS = true;
    String breaks = "DISC BREAK";
    boolean climatecontrol = true;
}

abstract class interior extends features {

    final int sitter = 7;
    boolean musicsystem = true;

}

abstract class exterior extends interior {

    public String color = "Black";
    public String alloys = "Diamond";

}

class DieselCar extends exterior {
    public final String Name = "Scorpio S11";
    public final int doors = 5;
}

class ElectricCar extends exterior {
    public final String Name = "BMW-EV";
    public final int doors = 4;
}

public class Abs_inheritances extends DieselCar {
    public static void main(String[] args) {

        // int gears = 0;

        DieselCar C = new DieselCar();

        // inheritances(){
        C.setspeed(55);
        C.speed(55);
        System.out.println("Car name : " + C.Name + "\n" +
                "Color : " + C.color + "\n" +
                "No. of Doors : " + C.doors);
        System.out.println("Speed : " + C.getspeed() + "Kmph\ngear : " + C.gears);

        System.out.println("Car alloys : " + C.alloys + "\n" +
                "Clutch : " + C.clutch + "\n" +
                "Climate Control : " + C.climatecontrol + "\n");

        ElectricCar E = new ElectricCar();

        E.setspeed(0);
        E.speed(0);
        System.out.println("Car name : " + E.Name + "\n" +
                "Color : " + E.color + "\n" +
                "No. of Doors : " + E.doors);
        System.out.println("Speed : " + E.getspeed() + "Kmph\ngear : " + E.gears);

        System.out.println("Car alloys : " + E.alloys + "\n" +
                "Clutch : " + E.clutch + "\n" +
                "Climate Control : " + E.climatecontrol);

        // }

        // features f = new features() {
        //     System.out.println(f.breaks);                    INVALID FOR ABSTRACT CLASSES
        // };


    }
}

/*
 * exterior -> interior -> features -> accelerator -> engine
 */