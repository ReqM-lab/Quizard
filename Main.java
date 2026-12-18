import javax.swing.SwingUtilities;
import java.util.ArrayList;

public static void main(String[] args){
    Player p1 = new Player("Player 1");
    Player p2 = new Player("Player 2");

    ArrayList<Question> questions = new ArrayList<>();
    questions.add(new Question("2 + 2 = ?", new String[]{"3", "4", "5", "6"}, 1));
    questions.add(new Question("Capital of Cambodia?", new String[]{"Phnom Penh", "Bangkok", "Hanoi", "Vientiane"}, 0));
    questions.add(new Question("5 x 3 = ?", new String[]{"8", "53", "15", "10"}, 2));

    SwingUtilities.invokeLater(() -> new GameFrame(questions, p1, p2));
}