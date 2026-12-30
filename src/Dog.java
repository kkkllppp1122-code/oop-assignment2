public class Dog extends Pet {
    private String breed;

    public Dog(String name,int age,Owner owner,String diagnosis, boolean vaccinated, String breed){
        super(name,age,owner,diagnosis,vaccinated);

        if(breed==null || breed.isBlank()){
            throw new IllegalArgumentException("breed cant be null");
        }
        this.breed=breed;
    }
    public String getBreed(){
        return breed;
    }

    public void bark(){
        System.out.println(getName()+" says:woof");
    }

    @Override
    public double calculateCareCost(){
        return super.calculateCareCost()+3000;
    }
    @Override
    public String describe(){
        return super.describe()+ " breed: "+breed+" type:dog";
    }
    @Override
    public String toString(){
        return "dog: "+super.toString();
    }
}
