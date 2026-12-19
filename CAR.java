


class cars{

    protected int Number;
    protected String Color;
    protected int Doors;
    // String window_tinted enum("yes","no");

    void CarNumber(int Number){
        this.Number = Number;
    }

    void CarColor(String Color){
        this.Color= Color;
    }

    void Doors(int Doors){
        this.Doors = Doors;
    }

    // String windows_tinted(enum("yes","no"))
    //     if('yes'){
    //         return "illegal";
    //     } else{
    //         return "legal"
    //     }
}

public class CAR extends cars{
    public static void main(String[] args) {
        
        cars c1 = new cars();
        c1.CarNumber(1234);
        c1.CarColor("Black");
        c1.Doors(4);
        System.out.println(c1.Number + "\n" + c1.Color + "\n" + c1.Doors);

    }
}
