package SuperStore;

import Game.Game;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.HashSet;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import Game.GameWriteable;

public class LifeGame implements GameWriteable {
    public static boolean HaveJob = false;
    public static Job currentJob = null;
    public static JButton jobButton;
    private static JPanel salaryPanel = new JPanel(new BorderLayout());
    public static JLabel salaryLabel;
    private static JPanel networthPanel = new JPanel(new BorderLayout());
    private static JLabel networthLabel;
    public static String final_score;
    private static boolean gameOver = false;
    public LifeGame(){

    }

   public static int Age = 0;
   public static int lastJobMarket = -1;
   public static HashSet<String> clickedJobs = new HashSet<>();
    private static HashSet<String> askedQuestions = new HashSet<>();
    static long Networth = 0;
    public static void playGame() {
        networthLabel = new JLabel("<html><center><font color='black'>" + "Age: " + Age + " Networth: " + Networth + "</center></font></html>", SwingConstants.CENTER);
        networthLabel.setFont(new Font("Arial", Font.BOLD, 11));
        Frame frame = new Frame();
        JButton age = new JButton("Age");
        frame.add(age);
        Person person = new Person("src/SuperStore/person.png", frame);
        JButton SB = new JButton("Get a Job");
        SB.setBounds(250, 50, 300, 100);
        frame.add(SB);
        Setup(frame);
        frame.revalidate();
        frame.repaint();
        age.setBounds(250, 700, 100, 100);
        if (HaveJob == false) {
        SB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (Age < 17) {
                    JOptionPane.showMessageDialog(frame, "You're Not Old Enough To Get A Job");
                } else {

                frame.dispose();
                new JobMarket(Age);
                }
            }
        });
    } else {
        frame.remove(SB);
        if (currentJob != null) {
            jobButton = new JButton(currentJob.getJobImage());
            jobButton.setBounds(400, 50, 100, 100);
            salaryPanel.removeAll();
            salaryLabel = new JLabel(
                "<html><center><font color='black'><br>"
                + currentJob.getName() + "<br>"
                + currentJob.getSalaryString()
                + "</center></font></html>",
                SwingConstants.CENTER
            );
            salaryLabel.setFont(new Font("Arial", Font.BOLD, 11));
            salaryPanel.setBounds(400, 140, 100, 50);
            salaryPanel.add(salaryLabel, BorderLayout.CENTER);
            salaryPanel.setBackground(Color.gray);
            frame.add(jobButton);
            frame.revalidate();
            frame.repaint();
        }
    }
    if (jobButton != null) {
        jobButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new JobPanel();
            }
        });
    }
        age.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Age++;
                if (HaveJob == true) {
                    long salary = currentJob.getSalary();
                    Networth += salary;
                }
                networthPanel.setBounds(190, 0, 200, 50);
                networthPanel.setBackground(Color.gray);
                networthPanel.removeAll();
                networthLabel = new JLabel("<html><center><font color='black'>" + "Age: " + Age + " Networth: " + Networth + "</center></font></html>", SwingConstants.CENTER);
                networthLabel.setFont(new Font("Arial", Font.BOLD, 11));
                networthPanel.add(networthLabel, BorderLayout.CENTER);
                frame.revalidate();
                Age Death = new Age();
                if (Age == Death.generateDeath()) {
                    JOptionPane.showMessageDialog(frame, "You Died At: " + Age);
                    final_score = String.valueOf((int) Networth);
                    gameOver = true;
                    frame.dispose();
                    return;
                } else {
                    Random random = new Random();
                    int ask = random.nextInt(1, 10);
                    if (Age == 16) {
                        Question DriveTest = new Question("Would you Like to take your Drivers Test?", frame, "Yes", "No");
                        if (DriveTest.getChoice() == 0) {
                            int car = random.nextInt(0, 3);
                            if (car == 1) {
                                JOptionPane.showMessageDialog(frame, "You Passed");
                                int getCar = random.nextInt(0, 4);
                                if (getCar == 1) {
                                    int carPrice = random.nextInt(500, 10000);
                                    JOptionPane.showMessageDialog(frame, "Your Parents Got You a New Car Worth: $" + carPrice);
                                    Networth += carPrice;
                                    networthLabel = new JLabel("<html><center><font color='black'>" + "Age: " + Age + " Networth: " + Networth + "</center></font></html>", SwingConstants.CENTER);
                                    networthPanel.removeAll();
                                    networthPanel.add(networthLabel);
                                    networthLabel.revalidate();
                                    networthLabel.repaint();
                                }
                            } else {
                                JOptionPane.showMessageDialog(frame, "You Failed");
                            }
                        }
                    }
                    if (Age > random.nextInt(100, 130)) {
                        JOptionPane.showMessageDialog(frame, "You Died At: " + Age);
                        JOptionPane.showMessageDialog(frame, "You Ended the game with a networth of: $" + Networth);
                    }
                    if (ask == 1) {
                        if (Age < 13) {
                            int price = random.nextInt(1, 30);
                            String questionText1 = "You Found a Toy";
                            if (!askedQuestions.contains(questionText1)) {
                                Question toy = new Question("You Found a Toy", frame, "Sell it" + " ($" + price + ")", "Keep it");
                                if (toy.getChoice() == 0) {
                                    Networth += price;
                                    networthLabel = new JLabel("<html><center><font color='black'>" + "Age: " + Age + " Networth: " + Networth + "</center></font></html>", SwingConstants.CENTER);
                                    networthPanel.removeAll();
                                    networthPanel.add(networthLabel);
                                    networthLabel.revalidate();
                                    networthLabel.repaint();
                                }
                                askedQuestions.add(questionText1);
                            }
                        }
                    }
                }
            }
        });

    }
    static void Setup(Frame frame) {
        JPanel AB = new JPanel(new BorderLayout());
        JPanel PB = new JPanel();
        JPanel LB = new JPanel();
        JPanel RB = new JPanel();
        AB.setBackground(Color.gray);
        PB.setBackground(Color.gray);
        LB.setBackground(Color.gray);
        RB.setBackground(Color.gray);
        AB.setBounds(0, 650, 700, 300);
        PB.setBounds(0, -100, 700, 300);
        LB.setBounds(0, 0, 100, 800);
        RB.setBounds(490, 0, 100, 800);
        frame.add(networthPanel);
        networthPanel.add(networthLabel, BorderLayout.CENTER);
        networthPanel.setBounds(190, 0, 200, 50);
        networthPanel.setBackground(Color.gray);
        frame.add(salaryPanel);
        frame.add(AB);
        frame.add(PB);
        frame.add(RB);
        frame.add(LB);
    }
    public boolean isGameOver() {
        return gameOver;
    }


    @Override
    public String getGameName() {
        return "Kai's Bitlife Game";
    }

    @Override
    public void play() {
        playGame();

        while(!gameOver){
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }


    }

    @Override
    public String getScore() {
        return final_score;
    }

    @Override
    public boolean isHighScore(String score, String currentHighScore) {
        if (currentHighScore == null){
            return true;
        }
        float currentScore = Float.parseFloat(score);
        float lastScore = Float.parseFloat(currentHighScore);

        return currentScore > lastScore;
    }
}

