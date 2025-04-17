package SuperStore;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import javax.swing.*;

public class JobMarket extends JFrame {
    private static HashMap<String, Job> allJobs = new HashMap<>();
    private static List<String> lastJobList = new ArrayList<>();
    public String JobCat;
    public JobMarket(int age) {
        this.setTitle("Get a Job");
        this.setSize(500, 650);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        // Reset clicked jobs if the player's age has changed
        if (age != LifeGame.lastJobMarket) {
            LifeGame.clickedJobs.clear();
            LifeGame.lastJobMarket = LifeGame.Age;
            lastJobList.clear();
                allJobs.put("Software Engineer", new Job("Software Engineer", 70, 120, "src/SuperStore/computermanager.png", "Tech"));
                allJobs.put("Surgeon", new Job("Surgeon", 120, 250, "src/SuperStore/surgeon.jpg", "Health"));
                allJobs.put("Data Scientist", new Job("Data Scientist", 80, 150, "src/SuperStore/DataAnalysist.png", "Tech"));
                allJobs.put("Electrician", new Job("Electrician", 40, 80, "src/SuperStore/electrician.jpg", "Manual Labor"));
                allJobs.put("Registered Nurse", new Job("Registered Nurse", 50, 100, "src/SuperStore/nurse.png", "Health"));
                allJobs.put("Marketing Manager", new Job("Marketing Manager", 60, 120, "src/SuperStore/marketing.jpg", "Finance"));
                allJobs.put("Police Officer", new Job("Police Officer", 45, 90, "src/SuperStore/police.png", "Manual Labor"));
                allJobs.put("Construction Manager", new Job("Construction Manager", 70, 130, "src/SuperStore/construction.png", "Manual Labor"));
                allJobs.put("Accountant", new Job("Accountant", 50, 95, "src/SuperStore/accoutant.jpg", "Finance"));
                allJobs.put("Graphic Designer", new Job("Graphic Designer", 40, 90, "src/SuperStore/graphic.jpeg", "Tech"));
                allJobs.put("Retail Worker", new Job("Retail Worker", 25, 45, "src/SuperStore/retail.jpg", "Manual Labor"));
                allJobs.put("Receptionist", new Job("Receptionist", 30, 50, "src/SuperStore/receptionist.png", "Manual Labor"));
        }
        // Shuffle jobs and pick 9 if it's empty
        if (lastJobList.isEmpty()) {
            lastJobList.addAll(allJobs.keySet());
            Collections.shuffle(lastJobList);
        }

        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 5, 5));

        // Pick 9 jobs from shuffled list
        for (int i = 0; i < 9 && i < lastJobList.size(); i++) {
            String jobName = lastJobList.get(i);
            Job job = allJobs.get(jobName);

            if (job != null) {
                JPanel jobPanel = new JPanel(new BorderLayout());
                JButton jobButton = new JButton(job.getJobImage());
                jobButton.setPreferredSize(new Dimension(90, 90));
                jobButton.setBorder(BorderFactory.createEmptyBorder());
                jobButton.setFocusPainted(false);
                jobButton.setActionCommand(jobName);
                jobButton.addActionListener(new JobSelectionListener());

                JLabel jobLabel = new JLabel("<html><center>" + job.getName() + "<br>" + job.getSalaryString() + "</center></html>", SwingConstants.CENTER);
                jobLabel.setFont(new Font("Arial", Font.BOLD, 11));

                jobPanel.add(jobButton, BorderLayout.CENTER);
                jobPanel.add(jobLabel, BorderLayout.SOUTH);
                gridPanel.add(jobPanel);
            }
        }

        JButton backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(100, 30));
        backButton.addActionListener(e -> {
            dispose();
            LifeGame.playGame();
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);

        this.add(gridPanel, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
        this.setVisible(true);
    }

    // Handles job selection
    public class JobSelectionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selectedJob = e.getActionCommand();
            if (!LifeGame.clickedJobs.contains(selectedJob)) {
                LifeGame.clickedJobs.add(selectedJob);

                Random random = new Random();
                int interview = random.nextInt(1, 10);

                if (interview > 7) {
                    String answer = JOptionPane.showInputDialog("What Makes You a Good Fit for this Job?");
                    if (answer != null && answer.length() > 15) {
                        int getJob = random.nextInt(0, 3);
                        if (getJob <= 2) {
                            LifeGame.HaveJob = true;
                            LifeGame.currentJob = allJobs.get(selectedJob);
                            LifeGame.playGame();
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(null, "You didn't get the job");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "You didn't get the job");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "They Don't Want You, Try Next Year");
                }
            } else {
                JOptionPane.showMessageDialog(null, "You Already Clicked this Button, Come Back Next Year");
            }
        }
    }
}
