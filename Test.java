import edu.diu.F43.alif.SafeHashtable;

public class Test {
    public static void main(String[] args) {
        SafeHashtable<Integer, String> students = new SafeHashtable<>();

        students.put(101, "Alif");
        students.put(102, "Shuvo");

        System.out.println(students.get(101));
        System.out.println(students.containsKey(102));
        System.out.println(students.size());

        students.remove(102);
        System.out.println(students.isEmpty());

        students.clear();
        System.out.println(students.size());
    }
}