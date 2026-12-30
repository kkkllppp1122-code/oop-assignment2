public class Cat extends Pet{
    private boolean indoor;
    public Cat(String name,int age,Owner owner , String diagnosis ,boolean vaccinated ,boolean indoor){
        super(name,age, owner, diagnosis,vaccinated);
        this.indoor=indoor;
    }
    public boolean isIndoor(){
        return indoor;
    }
    public void meow(){
        System.out.println(getName()+" says:meow");
    }

    @Override
    public double calculateCareCost(){
        return super.calculateCareCost()+2500;
    }
    @Override
    public String describe(){
        return super.describe()+ " indoor cat: "+indoor+" type: cat";
    }
    @Override
    public String toString(){
        return "cat "+super.toString();
    }
}
