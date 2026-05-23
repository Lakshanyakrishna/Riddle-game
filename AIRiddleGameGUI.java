import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AIRiddleGameGUI extends JFrame implements ActionListener {

    // Components
    JLabel titleLabel;
    JTextArea riddleArea;
    JTextField answerField;
    JButton submitButton;
    JLabel messageLabel;
    JLabel scoreLabel;

    // Game Data
    String[] riddles = {
            "What has to be broken before you can use it?",
                "What gets wetter the more it dries?",
                "What has hands but cannot clap?",
                "What has one eye but cannot see?",
                "What has many keys but cannot open a lock?",
                "What runs but never walks?",
                "What has a neck but no head?",
                "What can travel around the world while staying in one corner?",
                "What has teeth but cannot bite?",
                "What goes up but never comes down?",
                "What can fill a room but takes no space?",
                "What has legs but cannot walk?",
                "What kind of band never plays music?",
                "What has a face and two hands but no arms or legs?",
                "What comes down but never goes up?",
                "What has words but never speaks?",
                "What building has the most stories?",
                "What can you catch but not throw?",
                "What month has 28 days?",
                "What is full of holes but still holds water?",
                "What has a thumb and four fingers but is not alive?",
                "What begins with T, ends with T, and has tea inside?",
                "What goes up when rain comes down?",
                "What can you keep after giving it to someone?",
                "What has an eye but no mouth?",
                "What has ears but cannot hear?",
                "What comes once in a minute, twice in a moment, but never in a thousand years?",
                "What has a ring but no finger?",
                "What kind of tree can you carry in your hand?",
                "What has a tail but no body?",
                "What has cities but no houses?",
                "What can fly without wings?",
                "What has one head, one foot, and four legs?",
                "What is easy to lift but hard to throw?",
                "What has four wheels and flies?",
                "What has an end but no beginning?",
                "What can run but cannot move?",
                "What gets bigger the more you take away?",
                "What belongs to you but others use it more than you do?",
                "What can you hear but not touch?",
                "What has no life but can die?",
                "What comes before thunder?",
                "What has roots nobody sees?",
                "What can you break without touching it?",
                "What has a bottom at the top?",
                "What is always in front of you but cannot be seen?",
                "What kind of room has no doors or windows?",
                "What goes around the world but stays in one place?",
                "What can you hold without touching it?",
                "What gets sharper the more you use it?"
    };

    String[] answers = {
           "egg",
                "towel",
                "clock",
                "needle",
                "piano",
                "water",
                "bottle",
                "stamp",
                "comb",
                "age",
                "light",
                "table",
                "rubber band",
                "clock",
                "rain",
                "book",
                "library",
                "cold",
                "all",
                "sponge",
                "glove",
                "teapot",
                "umbrella",
                "promise",
                "storm",
                "corn",
                "m",
                "phone",
                "palm",
                "coin",
                "map",
                "time",
                "bed",
                "feather",
                "garbage truck",
                "rope",
                "nose",
                "hole",
                "name",
                "voice",
                "battery",
                "lightning",
                "mountain",
                "promise",
                "leg",
                "future",
                "mushroom",
                "stamp",
                "breath",
                "brain"
    };

    String[] hint1 = {
           "You eat it.",
                "Used after bathing.",
                "It shows time.",
                "Used in sewing.",
                "Used for music.",
                "Found in rivers.",
                "Used to store water.",
                "Used on letters.",
                "Used for hair.",
                "Everyone has it.",
                "It removes darkness.",
                "Found in houses.",
                "It stretches.",
                "You look at it often.",
                "Related to weather.",
                "You read it.",
                "Contains books.",
                "People get this in winter.",
                "Think carefully.",
                "Used for cleaning.",
                "Worn on hands.",
                "Used in kitchen.",
                "Used during rain.",
                "You should keep it.",
                "Related to weather.",
                "Found in farms.",
                "It is a letter.",
                "Used for calling.",
                "Part of your hand.",
                "Used as money.",
                "Used for directions.",
                "Never stops.",
                "Used for sleeping.",
                "Very light object.",
                "Collects waste.",
                "Used for pulling.",
                "Part of your face.",
                "Digging creates it.",
                "People call you with it.",
                "You can hear it.",
                "Found in electronics.",
                "Seen in storms.",
                "Very tall natural thing.",
                "You make it with words.",
                "Body part.",
                "Not happened yet.",
                "A fungus.",
                "Postal item.",
                "Needed for life.",
                "Used for thinking."
    };

    String[] hint2 = {
           "Comes from a chicken.",
                "Absorbs water.",
                "Hangs on a wall.",
                "Very thin and sharp.",
                "Black and white keys.",
                "Flows continuously.",
                "You drink from it.",
                "Small sticky paper.",
                "Barbers use it.",
                "Increases every year.",
                "Bulbs produce it.",
                "You place things on it.",
                "Made of rubber.",
                "Round object.",
                "Falls from clouds.",
                "Has pages.",
                "A public place.",
                "You sneeze with it.",
                "Every month has it.",
                "Soft and absorbs.",
                "Winter clothing item.",
                "Contains hot tea.",
                "Protects your head.",
                "You should not break it.",
                "Comes before rain.",
                "Yellow vegetable.",
                "Middle letter.",
                "It rings.",
                "Starts with P.",
                "Has heads and tails.",
                "Used in geography.",
                "Cannot be controlled.",
                "Found in bedroom.",
                "Bird feather.",
                "Big vehicle.",
                "Long and flexible.",
                "Used for smelling.",
                "Empty space.",
                "Your identity.",
                "Sound from mouth.",
                "Stores power.",
                "Bright flash.",
                "Rocky and huge.",
                "Trust-related.",
                "Used for walking.",
                "Related to tomorrow.",
                "Looks like umbrella.",
                "Needs postage.",
                "Air from lungs.",
                "Inside your head."
    };

    String[] hint3 = {
             "Starts with E.",
                "Starts with T.",
                "Starts with C.",
                "Starts with N.",
                "Starts with P.",
                "Starts with W.",
                "Starts with B.",
                "Starts with S.",
                "Starts with C.",
                "Starts with A.",
                "Starts with L.",
                "Starts with T.",
                "Starts with R.",
                "Starts with C.",
                "Starts with R.",
                "Starts with B.",
                "Starts with L.",
                "Starts with C.",
                "Starts with A.",
                "Starts with S.",
                "Starts with G.",
                "Starts with T.",
                "Starts with U.",
                "Starts with P.",
                "Starts with S.",
                "Starts with C.",
                "Single letter answer.",
                "Starts with P.",
                "Starts with P.",
                "Starts with C.",
                "Starts with M.",
                "Starts with T.",
                "Starts with B.",
                "Starts with F.",
                "Starts with G.",
                "Starts with R.",
                "Starts with N.",
                "Starts with H.",
                "Starts with N.",
                "Starts with V.",
                "Starts with B.",
                "Starts with L.",
                "Starts with M.",
                "Starts with P.",
                "Starts with L.",
                "Starts with F.",
                "Starts with M.",
                "Starts with S.",
                "Starts with B.",
                "Starts with B."
    };

    int currentRiddle = 0;
    int currentHintLevel = 0;
    int score = 0;

    public AIRiddleGameGUI() {

        setTitle(" Riddle Game");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 20, 20));

        // Title
        titleLabel = new JLabel("RIDDLE SYSTEM");
        titleLabel.setBounds(180, 20, 400, 40);
        titleLabel.setForeground(Color.CYAN);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel);

        // Score Label
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setBounds(30, 20, 150, 30);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(scoreLabel);

        // Riddle Area
        riddleArea = new JTextArea();
        riddleArea.setBounds(80, 90, 520, 100);
        riddleArea.setEditable(false);
        riddleArea.setLineWrap(true);
        riddleArea.setWrapStyleWord(true);
        riddleArea.setBackground(new Color(40, 40, 40));
        riddleArea.setForeground(Color.WHITE);
        riddleArea.setFont(new Font("Arial", Font.PLAIN, 18));
        riddleArea.setBorder(BorderFactory.createLineBorder(Color.CYAN, 2));
        panel.add(riddleArea);

        // Answer Field
        answerField = new JTextField();
        answerField.setBounds(180, 230, 300, 40);
        answerField.setFont(new Font("Arial", Font.PLAIN, 18));
        panel.add(answerField);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.setBounds(270, 290, 120, 45);
        submitButton.setBackground(Color.CYAN);
        submitButton.setForeground(Color.BLACK);
        submitButton.setFont(new Font("Arial", Font.BOLD, 18));
        submitButton.addActionListener(this);
        panel.add(submitButton);

        // Message Label
        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setBounds(80, 360, 520, 50);
        messageLabel.setForeground(Color.ORANGE);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(messageLabel);

        // Add panel
        add(panel);

        // Show first riddle
        loadRiddle();

        setVisible(true);
    }

    public void loadRiddle() {

        if (currentRiddle < riddles.length) {

            riddleArea.setText("Riddle " + (currentRiddle + 1) + ":\n\n"
                    + riddles[currentRiddle]);

            answerField.setText("");
            currentHintLevel = 0;

        } else {

            JOptionPane.showMessageDialog(this,
                    "Game Over!\nFinal Score: " + score,
                    "Result",
                    JOptionPane.INFORMATION_MESSAGE);

            System.exit(0);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userAnswer = answerField.getText().trim().toLowerCase();

        if (userAnswer.equals(answers[currentRiddle])) {

            score++;
            scoreLabel.setText("Score: " + score);

            messageLabel.setForeground(Color.GREEN);
            messageLabel.setText("✅ Correct Answer!");

            currentRiddle++;

            Timer timer = new Timer(1500, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    loadRiddle();
                }
            });

            timer.setRepeats(false);
            timer.start();

        } else {

            currentHintLevel++;

            messageLabel.setForeground(Color.ORANGE);

            if (currentHintLevel == 1) {

                messageLabel.setText("❌ Wrong! Hint 1: "
                        + hint1[currentRiddle]);

            } else if (currentHintLevel == 2) {

                messageLabel.setText("❌ Hint 2: "
                        + hint2[currentRiddle]);

            } else if (currentHintLevel == 3) {

                messageLabel.setText("❌ Final Hint: "
                        + hint3[currentRiddle]);

            } else {

                JOptionPane.showMessageDialog(this,
                        "Wrong Again!\nCorrect Answer: "
                                + answers[currentRiddle]);

                currentRiddle++;
                loadRiddle();
            }
        }
    }

    public static void main(String[] args) {

        new AIRiddleGameGUI();
    }
}
    

