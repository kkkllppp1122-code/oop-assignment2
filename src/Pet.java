import javax.imageio.IIOException;

public class Pet {
    private static int nextId=1;
    private final int id;
    private String name;
    private int age;

    private final MedicalRecord medicalRecord;
    private Owner owner;

    public Pet(String name,int age,Owner owner, String diagnosis, boolean vaccinated){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("name cant be empty");
        }

        if(age <0 ){
            throw new IllegalArgumentException("age cant be negative");
        }

        if(owner == null){
            throw new IllegalArgumentException("owner cant be null");
        }

        this.id=nextId++;
        this.name =name;
        this.age=age;
        this.owner=owner;
        this.medicalRecord= new MedicalRecord(diagnosis, vaccinated);
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public int getAge(){return age;}
    public Owner getOwner(){return owner;}


    public void setName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("name cant be null");
        }
        this.name =name;
    }

    public void setAge(int age){
        if(age < 0 ){
            throw new IllegalArgumentException("age cant be negative");
        }
        this.age=age;
    }

    protected double baseCareCost(){
        return 5000+age*100;
    }
    public double calculateCareCost(){
        return baseCareCost();
    }

    public String describe(){
        return "pet id: " + id+" name: "+name +" age: "+age+" owner: "+owner.getName()+"medical record: "+ medicalRecord.describe();
    }

    public String getMedicalInformation(){
        return medicalRecord.describe();
    }

    @Override
    public String toString(){
        return describe();
    }
}
