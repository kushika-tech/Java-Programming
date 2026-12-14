public class QuizApplication {
    public static void main(String[] args) {
        String[] q = {"Capital of India?", "2 + 2 * 2 = ?"};
        String[] ans = {"New Delhi", "6"};
        String[] user = {"New Delhi", "6"};
        int score = 0;
        for (int i = 0; i < q.length; i++) if (ans[i].equalsIgnoreCase(user[i])) score++;
        System.out.println("Quiz Score: " + score + "/" + q.length);
    }
}
