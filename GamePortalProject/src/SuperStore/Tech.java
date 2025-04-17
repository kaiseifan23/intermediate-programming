package SuperStore;

public class Tech extends Job {
    public Tech(String name, int minSalary, int maxSalary, String imagePath, String Category) {
        super(name, minSalary, maxSalary, imagePath, Category);
    }
    public Tech() {

    }
    @Override
    public long Raise (){
        long newSalary = LifeGame.currentJob.getSalary();
        newSalary *= 1.1;
        System.out.println(newSalary);
        LifeGame.currentJob.salary = newSalary;
        return newSalary;
    }


 }
