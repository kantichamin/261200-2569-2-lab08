import  java.util.Set;

public class Lab07 {
    void main(){
        MySet set1 = new MySet<>();
        MySet set2 = new MySet<>();

        set1.add(1);
        set1.add(2);
        set1.add("help");
        set1.add("me");
        set2.add(3);
        set2.add(2);
        set2.add("help");

        IO.println("set1 : size = " + set1.size());
        IO.println("set2 : size = " + set2.size());

        set1.add(1);
        IO.println("set1 : size = " + set1.size());

        set1.remove("me");
        IO.println("set1 : size = " + set1.size());
        IO.println("retainAll : " + set1.retainAll(set2));
        IO.println("set1 : size = " + set1.size());
        IO.println("isEmpty : " + set1.isEmpty());
        set1.clear();
        IO.println("isEmpty : " + set1.isEmpty());
        IO.println("Addall : " + set1.addAll(set2));
        IO.println("set1 : size = " + set1.size());
        IO.println("removeAll: " + set1.removeAll(set2));
        IO.println("set1 : size = " + set1.size());
    }
}
