/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hedgeyourbet;



    // Your code here...


/**
 *
 * @author Admin
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HedgeYourBet extends JFrame implements ActionListener {

    JLabel questionLabel, scoreLabel;
    JCheckBox answer1, answer2, answer3;
    JButton submitButton;

    String[] questions = {
        "Which South African city is known as the City of Gold?",
        "Which city is famous for Table Mountain?",
        "Which city is known for the Golden Mile?",
        "Which city is the largest city in Gauteng?",
        "Which city is famous for its V&A Waterfront?"
    };

    String[] answers = {
        "Johannesburg",
        "Cape Town",
        "Durban"
    };

    // 0 = Johannesburg, 1 = Cape Town, 2 = Durban
    int[] correctAnswers = {0, 1, 2, 0, 1};

    int questionNumber = 0;
    int score = 0;

    public HedgeYourBet() {
        setTitle("Hedge Your Bet");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 1));

        JLabel titleLabel = new JLabel("HEDGE YOUR BET", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));

        answer1 = new JCheckBox();
        answer2 = new JCheckBox();
        answer3 = new JCheckBox();

        submitButton = new JButton("SUBMIT");
        submitButton.addActionListener(this);

        scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);

        panel.add(titleLabel);
        panel.add(questionLabel);
        panel.add(answer1);
        panel.add(answer2);
        panel.add(answer3);
        panel.add(submitButton);
        panel.add(scoreLabel);

        add(panel);

        displayQuestion();
        setVisible(true);
    }

    public void displayQuestion() {
        questionLabel.setText(
            "Question " + (questionNumber + 1) + ": " + questions[questionNumber]
        );

        answer1.setText(answers[0]);
        answer2.setText(answers[1]);
        answer3.setText(answers[2]);

        answer1.setSelected(false);
        answer2.setSelected(false);
        answer3.setSelected(false);
    }

    public void checkAnswer() {
        int selectedCount = 0;

        if (answer1.isSelected()) selectedCount++;
        if (answer2.isSelected()) selectedCount++;
        if (answer3.isSelected()) selectedCount++;

        boolean correct = false;

        if (correctAnswers[questionNumber] == 0 && answer1.isSelected()) {
            correct = true;
        } else if (correctAnswers[questionNumber] == 1 && answer2.isSelected()) {
            correct = true;
        } else if (correctAnswers[questionNumber] == 2 && answer3.isSelected()) {
            correct = true;
        }

        if (correct) {
            if (selectedCount == 1) {
                score += 5;
            } else if (selectedCount == 2) {
                score += 2;
            } else if (selectedCount == 3) {
                score += 1;
            }
        }

        scoreLabel.setText("Score: " + score);

        questionNumber++;

        if (questionNumber < questions.length) {
            displayQuestion();
        } else {
            showFinalResult();
        }
    }

    public void showFinalResult() {
        String message;

        if (score > 21) {
            message = "Fantastic!";
        } else if (score > 15) {
            message = "Very good!";
        } else {
            message = "OK";
        }

        JOptionPane.showMessageDialog(
            this,
            "Quiz finished!\nYour score is: " + score + " out of 25\n\n" + message,
            "Final Result",
            JOptionPane.INFORMATION_MESSAGE
        );

        submitButton.setEnabled(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            checkAnswer();
        }
    }

    public static void main(String[] args) {
        new HedgeYourBet();
    }
}