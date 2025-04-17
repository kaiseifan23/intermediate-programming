package SuperStore;

import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class Job {
    public String name;
    public long salary;
    public ImageIcon jobImage;
    public String Category;

    // Constructor to initialize a job
    public Job(String name, int minSalary, int maxSalary, String imagePath, String Category) {
        this.name = name;
        this.salary = generateRandomSalary(minSalary, maxSalary) * 1000L;
        this.jobImage = scaledImage(imagePath);
        this.Category = Category;
    }
    public Job() {

    }

    private int generateRandomSalary(int min, int max) {
        Random random = new Random();
        return random.nextInt(min, max + 1);
    }

    private ImageIcon scaledImage(String filename) {
        ImageIcon originalIcon = new ImageIcon(filename);
        Image scaledImage = originalIcon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    // Getters
    public String getName() {
        return name;
    }

    public long getSalary() {
        return salary;
    }

    public ImageIcon getJobImage() {
        return jobImage;
    }

    public String getSalaryString() {
        return "$" + salary;
    }
    public long Raise() {
        return 0;
    }
    public String getCategoryString() {
        return Category;
    }
}