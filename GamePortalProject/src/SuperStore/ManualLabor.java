package SuperStore;

public class ManualLabor extends Job{
    public ManualLabor(String name, int minSalary, int maxSalary, String imagePath, String Category) {
        super(name, minSalary, maxSalary, imagePath, Category);
    }
    public ManualLabor() {

    }
    @Override
    public long Raise() {
        long newSalary = LifeGame.currentJob.getSalary();
        newSalary *= 1.05;
        System.out.println(newSalary);
        LifeGame.currentJob.salary = newSalary;
        return newSalary;
    }
}
