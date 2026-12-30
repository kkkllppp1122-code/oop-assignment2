public class Puppy extends Dog{
    private int trainingLevel;
    public Puppy(String name,int age ,Owner owner, String diagnosis,boolean vaccinated, String breed,int trainingLevel ) {
        super(name, age, owner, diagnosis, vaccinated, breed);
        if (trainingLevel < 1 || trainingLevel > 5) {
            throw new IllegalArgumentException("training level must be between 1 and 5");
        }
        this.trainingLevel = trainingLevel;
    }
    public int getTrainingLevel(){
        return trainingLevel;
    }
    public void train(){
        System.out.println(getName()+" is learning new commands");
    }
    @Override
    public double calculateCareCost(){
        return super.calculateCareCost()+2000;
    }
    @Override
    public String toString(){
        return "puppy "+super.toString()+" training level: "+trainingLevel;
    }
}
