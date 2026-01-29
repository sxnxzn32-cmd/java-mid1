package string;

public class SbMain {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        sb.append("A");
        sb.append("B");
        sb.append("C");
        sb.append("D");
        sb.insert(4, "JAVA");
        sb.delete(4, 7);
        sb.reverse();

        System.out.println(sb);
    }
}
