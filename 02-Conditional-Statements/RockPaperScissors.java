import java.util.*;
public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] choices = {"rock", "paper", "scissors"};
        String comp = choices[new Random().nextInt(3)];
        System.out.print("Enter rock, paper, or scissors: ");
        String user = sc.next().toLowerCase();
        System.out.println("Computer chose: " + comp);
        if (user.equals(comp)) System.out.println("Draw!");
        else if ((user.equals("rock") && comp.equals("scissors")) ||
                 (user.equals("paper") && comp.equals("rock")) ||
                 (user.equals("scissors") && comp.equals("paper"))) System.out.println("You Win!");
        else System.out.println("Computer Wins!");
        sc.close();
    }
}
