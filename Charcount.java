package pst;
public class Charcount {
    public static void main(String[] args) {
        String str = "Hello, world!";
        int count = 0;
        for (char c : str.toCharArray()) {
            count++;
        }

        System.out.println("Number of characters: " + count);
    }
}
