package Janken;


/*
import java.util.Random;
import java.util.Scanner;

public class JankenGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String user_hand;
        String program_hand;
        
        System.out.println("最初はグー、じゃんけん");

        while (true) {

            // 正しい入力がされるまで繰り返す
            while (true) {
                System.out.println("（\"グー\" \"チョキ\" \"パー\"のいずれかを入力してください。）");
                user_hand = scanner.nextLine();

                if (user_hand.equals("グー") ||
                    user_hand.equals("チョキ") ||
                    user_hand.equals("パー")) {
                    break;
                }
            }

            // プログラム側の手を決定
            int hand = random.nextInt(3);

            if (hand == 0) {
                program_hand = "グー";
            } else if (hand == 1) {
                program_hand = "チョキ";
            } else {
                program_hand = "パー";
            }

            // 勝敗判定
            if (user_hand.equals(program_hand)) {
                System.out.println("私が出した手は、" + program_hand + "でした。あいこで、");
                continue;
            }

            if ((user_hand.equals("グー") && program_hand.equals("チョキ")) ||
                (user_hand.equals("チョキ") && program_hand.equals("パー")) ||
                (user_hand.equals("パー") && program_hand.equals("グー"))) {

                System.out.println("私が出した手は、" + program_hand + "でした。あなたの勝ちです。");

            } else {

                System.out.println("私が出した手は、" + program_hand + "でした。私の勝ちです。");
            }

            break;
        }

        scanner.close();
    }
}

*/

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class JankenGame extends JFrame implements ActionListener {

    private JButton guButton;
    private JButton chokiButton;
    private JButton paButton;

    private Random random = new Random();

    public JankenGame() {

        setTitle("じゃんけんゲーム");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        guButton = new JButton("グー");
        chokiButton = new JButton("チョキ");
        paButton = new JButton("パー");

        guButton.setBounds(20, 40, 100, 40);
        chokiButton.setBounds(140, 40, 100, 40);
        paButton.setBounds(260, 40, 100, 40);

        guButton.addActionListener(this);
        chokiButton.addActionListener(this);
        paButton.addActionListener(this);

        add(guButton);
        add(chokiButton);
        add(paButton);

        JOptionPane.showMessageDialog(this, "最初はグー、じゃんけん");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String user_hand = "";

        if (e.getSource() == guButton) {
            user_hand = "グー";
        } else if (e.getSource() == chokiButton) {
            user_hand = "チョキ";
        } else {
            user_hand = "パー";
        }

        while (true) {

            String program_hand;

            int hand = random.nextInt(3);

            if (hand == 0) {
                program_hand = "グー";
            } else if (hand == 1) {
                program_hand = "チョキ";
            } else {
                program_hand = "パー";
            }

            // あいこ
            if (user_hand.equals(program_hand)) {
                JOptionPane.showMessageDialog(
                        this,
                        "私が出した手は、" + program_hand + "でした。\nあいこで、最初はグー、じゃんけん");
                continue;
            }

            // ユーザー勝ち
            if ((user_hand.equals("グー") && program_hand.equals("チョキ"))
                    || (user_hand.equals("チョキ") && program_hand.equals("パー"))
                    || (user_hand.equals("パー") && program_hand.equals("グー"))) {

                JOptionPane.showMessageDialog(
                        this,
                        "私が出した手は、" + program_hand + "でした。\nあなたの勝ちです。");
            } else {

                // ユーザー負け
                JOptionPane.showMessageDialog(
                        this,
                        "私が出した手は、" + program_hand + "でした。\n私の勝ちです。");
            }

            break;
        }
    }

    public static void main(String[] args) {
        JankenGame frame = new JankenGame();
        frame.setVisible(true);
    }
}