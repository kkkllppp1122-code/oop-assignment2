public class PetTest {
    private static int passed =0;
    private static int failed= 0;

    public static void check(String testName,boolean condition){
        if(condition){
            System.out.println("pass: "+ testName);
            passed++;
        }
        else{
            System.out.println("fail: "+testName);
            failed++;
        }
    }

    public static void main(String[] args){
        Owner owner= new Owner("Bob");
        Dog dog = new Dog ("Mia",8,owner,"healthy",true,"chihuahua");
        Cat cat = new Cat("Henry",5,owner,"healthy",true,true);
        Puppy puppy= new Puppy("Max",1,owner,"needs regularly checkup",false,"husky",2);

        check("dog care cost ", dog.calculateCareCost()==8800);
        check("cat care cost ",cat.calculateCareCost()==8000);
        check("puppy care cost ",puppy.calculateCareCost()==10100);

        check("puppy inherits getName from Pet",puppy.getName().equals("Max"));

        owner.setName("Cale");
        check("dog and cat share same owner",dog.getOwner().getName().equals("Cale")&& cat.getOwner().getName().equals("Cale"));

        check("pet has its own medical record",dog.getMedicalInformation().contains("healthy"));

        Puppy littlePuppy = new Puppy("Bee",0,owner,"healthy",false,"poodle",1);
        check("age zero is accepted",littlePuppy.getAge()==0);

        boolean invalid=false;
        try{
            Dog invalidDog= new Dog("Alex",-10, owner,"needs regularly checkup",false,"bulldog");
        }
        catch(IllegalArgumentException e){
            invalid=true;
        }
        check("invalid negative age",invalid);

        check("every pet has unique id",dog.getId()!=cat.getId()&& cat.getId()!=puppy.getId());

        System.out.println("results");
        System.out.println("passed: "+passed);
        System.out.println("failed: "+ failed);
        System.out.println("total: "+(passed+failed));
    }
}
