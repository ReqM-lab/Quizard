import javax.swing.*;
import java.util.ArrayList;

public class GameFrame extends JFrame {
    public GameFrame(ArrayList<Question> questions, Player p1, Player p2) {
        setTitle("Quizard");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setVisible(true);
    }
}
