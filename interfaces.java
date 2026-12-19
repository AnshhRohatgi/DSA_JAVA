
interface Mother {

    // default void features(){
    // String eye = "Brown";
    // int fingers = 11;
    // Boolean Has_Dimples = true;
    // }
    

    default void Features() {
        System.out.println("\nMother's Features : ");
        System.out.println("Brown Eyes");
        System.out.println("no. of Fingers : 11");
        System.out.println("Has Dimples : YES");
    }
    
    void alergies();
}


interface Father {

    void BirthMarks();
    // default void features(){
    // String hair = "Black";
    // Double Height = 6.1;
    // Boolean Jacked = true;
    // }

    default void FFeatures() {
        System.out.println("\nFather's Features : ");
        System.out.println("Black Hairs");
        System.out.println("Height : 6.1 feet ");
        System.out.println("JACKED !!!");
    }

}

class Child implements Mother, Father {
    @Override
    public void alergies() {
    System.out.println("\nMother's Alergies : ");
    System.out.println("PCOD !");
    }

    @Override
    public void BirthMarks(){
    System.out.println("\nFather's BirthMarks : ");
    System.out.println("Moles on Left Chest");
    }

    @Override
    public void Features() {
        Mother.super.Features();
        //Father.super.Features();
    }

    // Father F = new Father() {
    //     @Override 
    //     public void BirthMarks(){
    //     System.out.println("Moles on Left Chest");
    // }
    
    // };
    // Mother M = new Mother() {
    //     @Override
    //     public void alergies() {
    //         System.out.println("PCOD !");
    //     }
    // };

}

public class interfaces {
    public static void main(String[] args) {
        
    
    // Father F = new Child();
    // F.Features();
    // F.BirthMarks();
    
    // Mother M = new Child();
    // M.Features();
    // M.alergies();

    Child C = new Child();
    C.Features();
    C.alergies();
    C.FFeatures();
    C.BirthMarks();

    
    }
}

/*
Mother's Features : 
Brown Eyes                      1
no. of Fingers : 11
Has Dimples : YES

Father's Features : 
Black Hairs                     2
Height : 6.1 feet 
JACKED !!!

Father's BirthMarks : 
Moles on Left Chest

Mother's Features : 
Brown Eyes                      3
no. of Fingers : 11
Has Dimples : YES

Father's Features : 
Black Hairs                     4
Height : 6.1 feet 
JACKED !!!

Mother's Alergies : 
PCOD !

*/