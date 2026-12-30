public class Main {
    public static void main(String[] args){
        Owner owner= new Owner ("Sara");

        Dog dog=new Dog("Max",6,owner,"healthy",true,"golden retriever");
        Cat cat= new Cat("Pushok",4,owner,"needs regular checkup",true,true);
        Puppy puppy=new Puppy("Cookie",1,owner,"healthy",false,"labrador",2);

        System.out.println("pet info");
        System.out.println(dog);
        System.out.println();

        System.out.println(cat);
        System.out.println();

        System.out.println(puppy);
        System.out.println();

        System.out.println("inherited methods");
        dog.setAge(5);

        System.out.println("dog aname: "+dog.getName());
        System.out.println("dog age "+dog.getAge());
        puppy.train();
        System.out.println();

        System.out.println("own methods");
        dog.bark();
        cat.meow();
        System.out.println();

        System.out.println("care cost");
        System.out.println("dog cost: "+ dog.calculateCareCost());
        System.out.println("cat cost: "+ cat.calculateCareCost());
        System.out.println("puppy cost: "+puppy.calculateCareCost());
        System.out.println();

        System.out.println("aggregation");
        System.out.println("before changing owner name: ");
        System.out.println(dog.getOwner().getName());
        System.out.println(cat.getOwner().getName());

        owner.setName("Maria");
        System.out.println("after changing owner name: ");
        System.out.println(dog.getOwner().getName());
        System.out.println(cat.getOwner().getName());
        System.out.println();

        System.out.println("validation");
        try{
            Dog invalidDog= new Dog("Larry",-3,owner,"healthy",true,"bulldog");
        }catch(IllegalArgumentException e){
            System.out.println("error: "+ e.getMessage());
        }
    }
}
