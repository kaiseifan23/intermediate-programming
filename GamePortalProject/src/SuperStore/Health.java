package SuperStore;

public class Health extends Job {

    public Health(String name, int minSalary, int maxSalary, String imagePath, String Category) {
        super(name, minSalary, maxSalary, imagePath, Category);
    }
    public Health() {

    }
    @Override
    public long Raise() {
        long newSalary = LifeGame.currentJob.getSalary();
        newSalary *= 1.2;
        System.out.println(newSalary);
        LifeGame.currentJob.salary = newSalary;
        return newSalary;
    }
}
