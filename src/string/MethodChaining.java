package string;

public class MethodChaining {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        String string = sb.append("A").append("B").append("C").append("D")
                .insert(4, "JAVA")
                .delete(4, 7)
                .reverse()
                .toString();

        System.out.println(string);
    }
}
