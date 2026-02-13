import java.util.Scanner;
interface IVehicle {
    void drive();
    void refuel();
}

class Car implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() {
        System.out.println("Машина " + brand + " " + model + " едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Машина " + brand + " " + model + " заправляется топливом " + fuelType );
    }
}

class Motorcycle implements IVehicle {
    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() {
        System.out.println("Мотоцикл типa " + type + " (" + engineVolume + "cc) едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Мотоцикл типa " + type + " (" + engineVolume + "cc) заправляется.");
    }
}

class Truck implements IVehicle {
    private double capacity;
    private int axles;

    public Truck(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Грузовик с грузоподъёмностью " + capacity + " тонн и " + axles + " осями едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Грузовик с " + axles + " осями заправляется.");
    }
}

class Bus implements IVehicle {
    private String brand;
    private int seats;

    public Bus(String brand, int seats) {
        this.brand = brand;
        this.seats = seats;
    }

    @Override
    public void drive() {
        System.out.println("Автобус марки " + brand + " с количеством мест: " + seats + " едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Автобус марки " + brand + " заправляется.");
    }
}

abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}

class CarFactory extends VehicleFactory {
    private String brand, model,fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle createVehicle() {
        return new Car(brand, model, fuelType);
    }
}

class MotorcycleFactory extends VehicleFactory {
    private String type;
    private int engineVolume;
    public MotorcycleFactory(String type, int  engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public IVehicle createVehicle() {
        return new Motorcycle(type, engineVolume);
    }
}

class TruckFactory extends VehicleFactory {
    private double capacity;
    private int axles;
    public TruckFactory(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public IVehicle createVehicle() {
        return new Truck(capacity, axles);
    }
}

class BusFactory extends VehicleFactory {
    private String brand;
    private int seats;

    public BusFactory(String brand, int seats) {
        this.brand = brand;
        this.seats = seats;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(brand, seats);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleFactory factory = null;

        // Меню выбора типа транспорта
        System.out.println("Выберите тип транспорта:");
        System.out.println("1. Автомобиль");
        System.out.println("2. Мотоцикл");
        System.out.println("3. Грузовик");
        System.out.println("4. Автобус");
        System.out.print("Введите номер типа транспорта: ");

        int choice = 0;
        while (true) {
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= 1 && choice <= 4) {
                    break;
                }
            } else {
                scanner.nextLine();
            }
            System.out.print("Пожалуйста, введите корректный номер (1-4): ");
        }

        // Ввод параметров для выбранного транспорта
        switch (choice) {
            case 1:
                System.out.print("Введите марку автомобиля: ");
                String carBrand = scanner.nextLine();
                System.out.print("Введите модель автомобиля: ");
                String carModel = scanner.nextLine();
                System.out.print("Введите тип топлива: ");
                String fuelType = scanner.nextLine();
                factory = new CarFactory(carBrand, carModel, fuelType);
                break;
            case 2:
                System.out.print("Введите тип мотоцикла: ");
                String motoType = scanner.nextLine();
                int engineVolume = -1;
                while (true) {
                    System.out.print("Введите объем двигателя (куб.см): ");
                    String line = scanner.nextLine();
                    try {
                        engineVolume = Integer.parseInt(line.trim());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Пожалуйста, введите целое число:");
                    }
                }
                factory = new MotorcycleFactory(motoType, engineVolume);
                break;
            case 3:
                double capacity = -1.0;
                while (true) {
                    System.out.print("Введите грузоподъемность (тонн): ");
                    String line = scanner.nextLine();
                    try {
                        capacity = Double.parseDouble(line.trim());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Пожалуйста, введите число:");
                    }
                }
                int axles = -1;
                while (true) {
                    System.out.print("Введите количество осей: ");
                    String line = scanner.nextLine();
                    try {
                        axles = Integer.parseInt(line.trim());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Пожалуйста, введите целое число:");
                    }
                }
                factory = new TruckFactory(capacity, axles);
                break;
            case 4:
                System.out.print("Введите марку автобуса: ");
                String busBrand = scanner.nextLine();
                int seats = -1;
                while (true) {
                    System.out.print("Введите количество мест: ");
                    String line = scanner.nextLine();
                    try {
                        seats = Integer.parseInt(line.trim());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Пожалуйста, введите целое число:");
                    }
                }
                factory = new BusFactory(busBrand, seats);
                break;

            default:
                System.out.println("Неизвестный тип транспорта!");
        }

        if (factory != null) {
            IVehicle vehicle = factory.createVehicle();
            vehicle.drive();
            vehicle.refuel();
        }

        scanner.close();
    }
}
