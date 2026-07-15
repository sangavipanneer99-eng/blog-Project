
    public class Reversestring {
    public static void main(String[] args){

        String input = "456";
        StringBuilder obj = new StringBuilder(input);
        obj.reverse();
        String reversed = obj.toString();
        System.out.println("orginal: " +  input);
        System.out.println("reversed: " + reversed);
    }

}



