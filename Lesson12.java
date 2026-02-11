package homework;

public class Lesson12 {
    public static void main(String[] args) {


        Employee employee = new Employee(
                "Cтепаненко Дмитро Іванович",
                "Лікар",
                "dima@gmail.com",
                "+380671234567",
                40
        );


        System.out.println(employee.getFullName());
        System.out.println(employee.getPosition());
        System.out.println(employee.getEmail());
        System.out.println(employee.getPhone());
        System.out.println(employee.getAge());


        Car car = new Car();
        car.start();
    }
}


final class Employee {

    private final String fullName;
    private final String position;
    private final String email;
    private final String phone;
    private final int age;


    public Employee(String fullName, String position, String email, String phone, int age) {
        this.fullName = fullName;
        this.position = position;
        this.email = email;
        this.phone = phone;
        this.age = age;
    }


    public String getFullName() {
        return fullName;
    }

    public String getPosition() {
        return position;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }
}


class Car {


    public void start() {
        startElectricity();
        startCommand();
        startFuelSystem();
        System.out.println("Автомобіль успішно заведений");
    }


    private void startElectricity() {
        System.out.println("Електросистема запущена");
    }

    private void startCommand() {
        System.out.println("Команда на запуск двигуна подана");
    }

    private void startFuelSystem() {
        System.out.println("Паливна система запущена");
    }



}
