import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class RPS_GUI extends JFrame implements ActionListener {

    private JLabel resultLabel, compLabel, scoreLabel;
    private JButton rockBtn, paperBtn, scissorsBtn;
    private int userScore = 0, compScore = 0;
    private Random rand = new Random();

    public RPS_GUI() {
        setTitle("Rock Paper Scissors");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel main = new JPanel();
        main.setBackground(new Color(18, 18, 18));
        main.setLayout(new BorderLayout(15, 15));
        main.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // TITLE
        JLabel title = new JLabel("ROCK • PAPER • SCISSORS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        // CENTER CARD PANEL
        JPanel card = new JPanel();
        card.setBackground(new Color(40, 40, 40));
        card.setLayout(new BorderLayout(10,10));
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new GridLayout(1,3,20,0));
        buttonPanel.setBackground(new Color(40,40,40));

        rockBtn = createButton("Rock");
        paperBtn = createButton("Paper");
        scissorsBtn = createButton("Scissors");

        buttonPanel.add(rockBtn);
        buttonPanel.add(paperBtn);
        buttonPanel.add(scissorsBtn);

        // RESULT AREA
        JPanel resultPanel = new JPanel(new GridLayout(3,1,5,5));
        resultPanel.setBackground(new Color(40,40,40));

        compLabel = new JLabel(" ", JLabel.CENTER);
        compLabel.setForeground(Color.LIGHT_GRAY);

        resultLabel = new JLabel("Choose your move", JLabel.CENTER);
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        resultLabel.setForeground(Color.YELLOW);

        scoreLabel = new JLabel("You: 0 | Computer: 0", JLabel.CENTER);
        scoreLabel.setForeground(Color.WHITE);

        resultPanel.add(compLabel);
        resultPanel.add(resultLabel);
        resultPanel.add(scoreLabel);

        card.add(buttonPanel, BorderLayout.CENTER);
        card.add(resultPanel, BorderLayout.SOUTH);

        main.add(title, BorderLayout.NORTH);
        main.add(card, BorderLayout.CENTER);

        add(main);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        btn.addActionListener(this);

        // hover effect
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(100, 160, 210));
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(70, 130, 180));
            }
        });

        return btn;
    }

    public void actionPerformed(ActionEvent e) {

        String user = e.getActionCommand().toLowerCase();
        String[] arr = {"rock","paper","scissors"};
        String comp = arr[rand.nextInt(3)];

        compLabel.setText("Computer chose: " + comp);

        if(user.equals(comp)) {
            resultLabel.setText("Draw!");
        }
        else if(
            (user.equals("rock") && comp.equals("scissors")) ||
            (user.equals("paper") && comp.equals("rock")) ||
            (user.equals("scissors") && comp.equals("paper"))
        ){
            resultLabel.setText("You Win!");
            userScore++;
        } else {
            resultLabel.setText("You Lose!");
            compScore++;
        }

        scoreLabel.setText("You: " + userScore + " | Computer: " + compScore);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RPS_GUI().setVisible(true));
    }
}