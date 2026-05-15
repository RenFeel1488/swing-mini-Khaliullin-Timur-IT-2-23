package guessnumber;

import javax.swing.*;
import java.awt.*;

public class GuessNumberGame extends JFrame {
    protected JLabel infoLabel = new JLabel("Введите число (1-100):");
    protected JTextField inputField = new JTextField(10);
    protected JButton guessButton = new JButton("Проверить");
    protected JLabel resultLabel = new JLabel("Начните игру!");

    public GuessNumberGame() {
        setTitle("Угадай число");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(infoLabel);
        add(inputField);
        add(guessButton);
        add(resultLabel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new GuessNumberGame();
    }
}