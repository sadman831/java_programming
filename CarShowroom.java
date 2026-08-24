class Car{
    String name;
    String model;
    static int car_num=0;
    public Car(String name,String model)
    {
        this.name=name;
        this.model=model;
        car_num++;
        System.out.println("Car brand name : "+name+" and model name : "+model);
    }

}

public class CarShowroom {
    public static void main(String[] args) {
        Car car_sample1=new Car("Nissan","sadman21");
        Car car_sample2=new Car("Toyota","sr21");
        Car car_sample3=new Car("BMW","23sd");
        int numbers=Car.car_num;
        System.out.println("Number of total car : "+numbers);
    }
}
