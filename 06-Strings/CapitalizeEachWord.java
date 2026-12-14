public class CapitalizeEachWord {
    public static void main(String[] args) {
        String s = "welcome to java programming";
        StringBuilder sb = new StringBuilder();
        for (String w : s.split("\\s+")) {
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
