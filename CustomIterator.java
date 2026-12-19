import java.util.*;

public class CustomIterator {
    public static void main(String[] args) {
        String names[] = {"Ansh","Vansh","CJ"};
        Names obj= new Names(names);

        Iterator<String> it = obj.iterator(); // for each loop

        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}

class Names implements Iterable<String>{
    private String[] names;
    private int size;

    Names(String names[]){
        this.names = names;
        this.size = this.names.length;
    }

    @Override 
    public Iterator<String> iterator(){
        return new Iterator<String>() { //Anonyemass Class
        private int pos = 0;
        @Override 
        public boolean hasNext(){
            return pos<size;
        }

        @Override 
        public String next(){
            return names[pos++];
        }
        };
    } 

    // private class NamesIterator implements Iterator<String>{
 
       
    // }
}
