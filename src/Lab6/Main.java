package Lab6;

public class Main {
    public static void main(String[] args) {
        //Lab6
        // 1. Дефолтный (черный)
        RGBColor color1 = new RGBColor();
        System.out.println("Цвет 1: " + color1);
        System.out.println("Яркость: " + color1.brightness());
        System.out.println("HEX: " + color1.hex());

        // 2. С параметрами
        RGBColor color2 = new RGBColor(255, 100, 50);
        System.out.println("\nЦвет 2: " + color2);
        System.out.println("Яркость: " + color2.brightness());
        System.out.println("HEX: " + color2.hex());

        // 3. Копия
        RGBColor color3 = new RGBColor(color2);
        System.out.println("\nЦвет 3 (копия 2): " + color3);
        System.out.println("Яркость: " + color3.brightness());
        System.out.println("HEX: " + color3.hex());
    }
}
