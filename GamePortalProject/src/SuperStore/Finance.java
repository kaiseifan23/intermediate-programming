package SuperStore;

public class Finance extends Job {

    public Finance(String name, int minSalary, int maxSalary, String imagePath, String Category) {
        super(name, minSalary, maxSalary, imagePath, Category);
    }
    public Finance() {

    }
    @Override
    public long Raise() {
        long newSalary = LifeGame.currentJob.getSalary();
        newSalary *= 1.5;
        System.out.println(newSalary);
        LifeGame.currentJob.salary = newSalary;
        return newSalary;
    }
}
