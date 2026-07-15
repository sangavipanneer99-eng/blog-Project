public class Version {
    

    public static void main(String[] args) {

        String v1 = "3.11.54.2";
        String v2 = "3.11.53.1";

        String[] a = v1.split("\\.");
        String[] b = v2.split("\\.");

        int length = Math.max(a.length, b.length);

        for (int i = 0; i < length; i++) {

            int num1 = (i < a.length) ? Integer.parseInt(a[i]) : 0;
            int num2 = (i < b.length) ? Integer.parseInt(b[i]) : 0;

            if (num1 > num2) {
                System.out.println("Latest Version: " + v1);
                return;
            }

            if (num2 > num1) {
                System.out.println("Latest Version: " + v2);
                return;
            }
        }

        System.out.println("Both versions are equal.");
    }
}

