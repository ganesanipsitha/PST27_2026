package pst;
public class Lengthofstring {
    public static void main(String[] args) {
        String str = "Hello, world!";
        int count =0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            
        }

        System.out.println("Length of the string: " + count);
    }
}
