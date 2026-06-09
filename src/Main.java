public class Main {
    public static void main(String[] args) {
        Device[] devices = {
                new SmartPhone(1, "iPhone 15"),
                new Laptop(2, "MacBook Pro"),
                new Television(3, "Samsung OLED")
        };

        System.out.println("=== QUẢN LÝ THIẾT BỊ ===\n");

        for (Device d : devices) {
            d.showInfo();
            d.turnOn();
            if (d instanceof Connectable) {
                Connectable c = (Connectable) d;
                c.connectWifi();
            }

            if (d instanceof Chargeable) {
                Chargeable ch = (Chargeable) d;
                ch.charge();
            }

            d.turnOff();
            System.out.println("-----------------------------------");
        }
    }
}