package guessnumber;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GuessNumberGame extends JFrame {
    private JLabel infoLabel = new JLabel("Введите число (1-100):");
    private JTextField inputField = new JTextField(10);
    private JButton guessButton = new JButton("Проверить");
    private JLabel resultLabel = new JLabel("Начните игру!");

    private int targetNumber;
    private int attempts = 0; // Счетчик попыток
    private Random random = new Random();

    public GuessNumberGame() {
        setTitle("Угадай число");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        targetNumber = random.nextInt(100) + 1;

        add(infoLabel);
        add(inputField);
        add(guessButton);
        add(resultLabel);

        guessButton.addActionListener(e -> {
            try {
                int userGuess = Integer.parseInt(inputField.getText());
                attempts++; // Увеличиваем счетчик при каждом нажатии

                if (userGuess < targetNumber) {
                    resultLabel.setText("Больше! (Попытка: " + attempts + ")");
                } else if (userGuess > targetNumber) {
                    resultLabel.setText("Меньше! (Попытка: " + attempts + ")");
                } else {
                    resultLabel.setText("Угадал за " + attempts + " попыток!");
                    guessButton.setEnabled(false); // Выключаем кнопку после победы
                    inputField.setEditable(false); // Запрещаем ввод
                }
            } catch (NumberFormatException ex) {
                resultLabel.setText("Введите корректное число!");
            }
            inputField.setText("");
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GuessNumberGame());
    }
}