package Lab6;

class RGBColor {
    int r, g, b;

    // 1. Дефолтный
    public RGBColor() {
        r = 0;
        g = 0;
        b = 0;
    }

    // 2. С параметрами
    public RGBColor(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    // 3. Копия
    public RGBColor(RGBColor other) {
        this.r = other.r;
        this.g = other.g;
        this.b = other.b;
    }

    // Яркость
    public int brightness() {
        return (r + g + b) / 3;
    }

    // HEX код
    public String hex() {
        return String.format("#%02X%02X%02X", r, g, b);
    }

    // Для вывода
    @Override
    public String toString() {
        return "RGB(" + r + ", " + g + ", " + b + ")";
    }
}
