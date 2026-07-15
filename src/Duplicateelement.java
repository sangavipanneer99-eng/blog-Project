import java.util.HashSet;
public class Duplicateelement {
public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        HashSet<Integer> set = new HashSet<>();
        boolean duplicate = false;
        for(int num:arr){
            if(set.contains(num)){
                duplicate = true;
                break;
            }else{
                set.add(num);
            }
        }
        if(duplicate){
            System.out.println("Duplicate element found");}
            else{
                System.out.println("No duplicate element found");
            }
        }
    }
       
