package bank;

import java.util.Random;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Banka {

    public static void main(String[] args) {

        ArrayList<NorekinuKarte> cards = new ArrayList<>();

        String[] options = {
            "Izveidot karti",
            "Pieslēgties ar esošu karti",
            "Iziet"
        };

        int choice = JOptionPane.showOptionDialog(
            null,
            "Ko vēlaties darīt?",
            "Banka",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );

        Random random = new Random();

        switch (choice) {

            case 0: {
                String owner = JOptionPane.showInputDialog(
                    null,
                    "Ievadiet vārdu un uzvārdu:"
                );

                if (owner != null && !owner.trim().isEmpty()) {

                    String number = "" + (random.nextInt(9) + 1);

                    for (int i = 1; i < 16; i++) {
                        number += random.nextInt(10);
                    }

                    String cvc = "" + (random.nextInt(900) + 100);

                    NorekinuKarte card = new NorekinuKarte(
                        number, owner, cvc, 0.0
                    );

                    cards.add(card);

                    JOptionPane.showMessageDialog(
                        null,
                        "Karte veiksmīgi izveidota!\n"
                        + "Kartes numurs: " + number
                        + "\nCVC: " + cvc
                        + "\nĪpašnieks: " + owner
                    );
                }

                break;
            }

            case 1: {
                String cardNumber = JOptionPane.showInputDialog(
                    null,
                    "Ievadiet savas kartes numuru:"
                );

                break;
            }

            case 2:
                JOptionPane.showMessageDialog(
                    null,
                    "Uz redzēšanos!"
                );
                break;
        }
    }
}