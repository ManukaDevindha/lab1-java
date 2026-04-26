public class Q8 {
    public static void main(String[] args) {
        String input = "one potato two potato three potato";

        String first = input.substring(0, input.length()/2);
        String second = input.substring(input.length()/2);

        System.out.println(first);
        System.out.println(second);
    }
}