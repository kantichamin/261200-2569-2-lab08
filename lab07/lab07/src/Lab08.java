import java.util.*;

public class Lab08 {
    public static class Shortlex implements Comparator<String> {

        @Override
        public int compare(String s1, String s2) {

            if (s1.length() != s2.length()) {
                return s1.length() - s2.length();
            }

            return s1.compareToIgnoreCase(s2);
        }
    }

    public static <E> Comparator<Set<E>> setComparator(Comparator<E> comparator) {
        return new Comparator<Set<E>>() {

            @Override
            public int compare(Set<E> s1, Set<E> s2) {
                List<E> list1 = new ArrayList<>(s1);
                List<E> list2 = new ArrayList<>(s2);
                Collections.sort(list1, comparator);
                Collections.sort(list2, comparator);

                int min = Math.min(list1.size(), list2.size());
                for (int i = 0; i < min; i++) {
                    int result = comparator.compare(list1.get(i), list2.get(i));
                    if (result != 0) {
                        return result;
                    }
                }
                return list1.size() - list2.size();
            }
        };
    }

    void main() {
        Set<String> s1 = new MySet<>();
        Set<String> s2 = new MySet<>();
        Set<String> s3 = new MySet<>();
        Set<String> s4 = new MySet<>();
        s1.add("help");
        s1.add("me");
        s2.add("me");
        s2.add("help");
        s3.add("yaa");
        s4.add("ABCD");
        s4.add("huu");

        IO.println("equals : " + s1.equals(s2));
        IO.println("hashCode : " + s1.hashCode());

        Object[] array1 = s1.toArray();
        IO.println("toArray : " + Arrays.toString(array1));

        String[] array2 = s1.toArray(new String[0]);
        IO.println(Arrays.toString(array2));

        IO.println("---------------------------------");

        List<String> l1 = new ArrayList<>();

        l1.add("AHHH");
        l1.add("Zoo");
        l1.add("ABCDE");
        l1.add("com");
        l1.add("help");

        Comparator<String> shortlex = new Shortlex();
        Collections.sort(l1, shortlex);
        IO.println("Shortlex : " + l1);

        IO.println("---------------------------------");

        Comparator<Set<String>> setcomparator = setComparator(shortlex);

        IO.println("s1 s2 comparator : " + setcomparator.compare(s1, s2));
        IO.println("s2 s4 comparator : " + setcomparator.compare(s2, s4));

        IO.println("---------------------------------");

        List<Set<String>> sets = new ArrayList<>();

        sets.add(s1);
        sets.add(s2);
        sets.add(s3);
        sets.add(s4);

        Collections.sort(sets, setcomparator);

        for (Set<String> s : sets) {
            IO.println(s);
        }

        IO.println("---------------------------------");

        Set<String> mySet = new MySet<>();
        Set<String> yourSet = new HashSet<>();

        mySet.add("hello");
        mySet.add("Bro");

        yourSet.add("Bro");
        yourSet.add("hello");

        IO.println("equals : " + mySet.equals(yourSet));
        IO.println("hashCode mySet : " + mySet.hashCode());
        IO.println("hashCode javaSet : " + yourSet.hashCode());
    }
}
