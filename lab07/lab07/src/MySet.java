import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.HashMap;

public class MySet<E> implements Set<E> {
    private final HashMap<E, Object> Mapmyset = new HashMap<>();

    @Override
    public int size() {
        return Mapmyset.size();
    }

    @Override
    public boolean isEmpty() {
        return Mapmyset.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return Mapmyset.containsKey(o);
    }

    @Override
    public Iterator<E> iterator() {
        return Mapmyset.keySet().iterator();
    }

    @Override
    public Object[] toArray() {
        return Mapmyset.keySet().toArray();
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return Mapmyset.keySet().toArray(a);
    }

    @Override
    public boolean add(E e) {
        if (e == null) {
            IO.println("Add " + e + " fail");
            return false;
        }else if(contains(e)){
            IO.println(e + " is already in the set.");
            return false;
        }else{Mapmyset.put(e, new Object());
            IO.println("Add " + e + " success");
            return true;
        }
    }

    @Override
    public boolean remove(Object o) {
        if (!contains(o)) {
            IO.println("Remove " + o + " fail");
            return false;
        }
        Mapmyset.remove(o);
        IO.println("Remove " + o + " success");
        return true;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c){
            if (!contains(o)){
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        if (c == null) {
            return false;
        }
        int o = Mapmyset.size();
        for (E e : c) {
            add(e);
        }
        return o < Mapmyset.size();
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        if(c == null){
            return false;
        }else{
            return Mapmyset.keySet().retainAll(c);
        }
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        if(c == null){
            return false;
        }else{
            return Mapmyset.keySet().removeAll(c);
        }
    }

    @Override
    public void clear() {
        Mapmyset.clear();
    }

    @Override
    public boolean equals(Object o) {
        return o == this || Mapmyset.keySet().equals(o);
    }

    @Override
    public int hashCode() {
        return Mapmyset.keySet().hashCode();
    }

    @Override
    public String toString() {
        return Mapmyset.keySet().toString();
    }
}
