public class ImmutableClass {
    public static void main(String[] args) {
        User u1 = new User("CJ", "GWL");
        System.out.println(u1);
        u1 = new User("Sam","MH");
        System.out.println(u1);
    }

}



final class User{

    private final String name;
    private final String city;

    public User(String name, String city){
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                '}';
    }


}