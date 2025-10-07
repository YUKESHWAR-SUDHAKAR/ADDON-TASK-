package problems;
public class string {
    public static void main(String[] args) {
        String Str = "java";
        char c = 'a';
        int count = 0;
        for(int i = 0; i < Str.length(); i++) {
            if(Str.charAt(i) == c) { 
                count++;
            }
        }
        System.out.println(count);
    }
}
