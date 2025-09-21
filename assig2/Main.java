
interface Transport {
    void drive();
}

class Car implements Transport {
    @Override
    public void drive() {
        System.out.println("Я еду на машине 🚗");
    }
}


class Bike implements Transport {
    @Override
    public void drive() {
        System.out.println("Я еду на велосипеде 🚲");
    }
}


class TransportFactory {
    public Transport createTransport(String type) {
        if (type.equalsIgnoreCase("car")) {
            return new Car();
        } else if (type.equalsIgnoreCase("bike")) {
            return new Bike();
        } else {
            throw new IllegalArgumentException("Неизвестный тип транспорта: " + type);
        }
    }
}


public class Main {
    public static void main(String[] args) {
        TransportFactory factory = new TransportFactory();


        Transport car = factory.createTransport("car");
        car.drive();


        Transport bike = factory.createTransport("bike");
        bike.drive();
    }
}