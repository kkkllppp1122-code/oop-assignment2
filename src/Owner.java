public class Owner {
    private String name;
    public Owner(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("owner anme cant be empty");
        }
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("owner  name cant be empty");
        }
        this.name=name;
    }
    @Override
    public String toString(){
        return "owner: "+name;
    }
}
