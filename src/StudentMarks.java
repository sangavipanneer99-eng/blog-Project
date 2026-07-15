import java.util.HashMap;
public class StudentMarks {
    public static void main(String[] args) {
        HashMap<String,Integer>marks = new HashMap<>();
        marks.put("Ravi", 90);
        marks.put("Arun", 85);
        marks.put("Kumar", 95);
        System.out.println("Ravi's marks: " + marks.get("Ravi"));
    }

}
