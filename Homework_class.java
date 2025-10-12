public class Homework_class {
    public static void main(String arg[]) {
        User Nur = new User();
        Nur.username = "Nurislam";
        Nur.age = 19;
        Nur.UserInfo();

        Phone Poco = new Phone();
        Poco.model = "x4 pro 5G";
        Poco.color = "Blue";
        Poco.weight = 205.5;
        Poco.ram = 256;
        Poco.price = 20000;
        Poco.Information();
    }
}

class Phone{
    String model;
    String color;
    double weight;
    int ram;
    int price;
    void Information(){
        System.out.println("Phone Model = "+model+ "\n" + "Color = " + color+ "\n" + "Weight = " +weight+ "\n" + "RAM = " +ram+ "\n" + "Price = "+ price );
    }
}

class User{
    String username;
    int age;
    void UserInfo(){
        System.out.println("Name = "+username + "\n" + "Age = "+ age);
    }
}