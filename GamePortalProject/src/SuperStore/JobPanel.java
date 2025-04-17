package SuperStore;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class JobPanel extends JFrame{
    private static List<String> names = new ArrayList<>();
    private static HashMap<String, JButton> buttonProps = new HashMap<>();
    public JobPanel() {
        this.setSize(200, 300);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        buttonProps.put("Quit", new JButton("Quit"));
        buttonProps.put("Get a Raise", new JButton("Get a Raise"));
        buttonProps.put("Extra Hours", new JButton("Extra Hours"));
        if (names.isEmpty()) {
            names.addAll(buttonProps.keySet());
        }
        JPanel gridPanel = new JPanel(new GridLayout(3, 1, 0, 5));
        for (int i = 0; i < 3 && i < names.size(); i++) {
            String ButtonNames = names.get(i);
            JPanel buttonPanel = new JPanel(new BorderLayout());
            JButton buttons = buttonProps.get(ButtonNames);
            if (buttons != null) {
                buttons.setPreferredSize(new Dimension(90, 90));
                buttons.setBorder(BorderFactory.createEmptyBorder());
                buttons.setFocusPainted(false);
                buttons.setActionCommand(ButtonNames);
                buttons.addActionListener(new Listener());
                buttonPanel.add(buttons, BorderLayout.CENTER);
                gridPanel.add(buttonPanel);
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
    private class Listener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String ButtonName = e.getActionCommand();
            System.out.println(ButtonName);
                if (ButtonName.equals("Quit")) {
                    String[] options = new String[] {"Yes", "No"};
                    int choice;
                    choice = JOptionPane.showOptionDialog(null, "Are you Sure You Want to Quit your Job?",
                    null, JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE,
                     null, options, options[0]);
                    if (choice == 0) {
                        LifeGame.clickedJobs.clear();
                        LifeGame.HaveJob = false;
                        dispose();
                        LifeGame.playGame();
                        choice = -1;
                    } else {
                        ButtonName = null;
                    }
            }
            // @Copyright David Rukin
            if (ButtonName.equals("Get a Raise")) {
                String cat = LifeGame.currentJob.getCategoryString();
                if (cat == "Tech") {
                    Tech tech = new Tech();
                    tech.Raise();
                    dispose();
                    LifeGame.playGame();
                } else if (cat == "Health") {
                    Health health = new Health();
                    health.Raise();
                    dispose();
                    LifeGame.playGame();
                } else if (cat == "Finance") {
                    Finance finance = new Finance();
                    finance.Raise();
                    dispose();
                    LifeGame.playGame();
                } else if (cat == "Manual Labor") {
                    ManualLabor ml = new ManualLabor();
                    ml.Raise();
                    dispose();
                    LifeGame.playGame();
                }

            }
            if (ButtonName.equals("Extra Hours")) {
                dispose();
               JFrame frame = new JFrame("A Simple GUI");
                frame.setVisible(true);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(500, 500);
                frame.setLocation(430, 100);
                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
                frame.add(panel);
                JLabel lbl = new JLabel("Select one of the possible choices and click OK");
                lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
                panel.add(lbl);
                String[] choices = {"22", "24", "26", "28", "30", "32", "34", "36", "38", "40", "42", "44", "46", "48", "50", "52"};
                final JComboBox<String> cb = new JComboBox<String>(choices);
                cb.setMaximumSize(cb.getPreferredSize());
                cb.setAlignmentX(Component.CENTER_ALIGNMENT);
                panel.add(cb);

                JButton btn = new JButton("OK");
                btn.setAlignmentX(Component.CENTER_ALIGNMENT);
                panel.add(btn);
                frame.setVisible(true);
                btn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        frame.dispose();
                        LifeGame.playGame();
                    }
                });
                    }
                };
                }
            }
