public class ClassA {
    void getName(String name) {
        try {
            if(name==null){
                throw new Exception("Name cannot be null");
            }
            System.out.println("Name is: " + name);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public void getDisplay(){
        try{
            int result = 10 / 0; // This will cause an ArithmeticException
            System.out.println("Result is: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }

}
