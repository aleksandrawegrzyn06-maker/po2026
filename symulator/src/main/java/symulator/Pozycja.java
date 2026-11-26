package symulator;
public class Pozycja {

    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Pozycja przemieszcz(double dt, double v, Pozycja cel) {

        if (cel == null) {
            throw new IllegalArgumentException("Brak celu");
        }

        if (dt < 0 || v < 0) {
            throw new IllegalArgumentException(
                    "Ujemny czas lub predkosc");
        }

        double dx = cel.x - this.x;
        double dy = cel.y - this.y;

        double odleglosc = Math.sqrt(dx * dx + dy * dy);

        double droga = v * dt;

        if (droga >= odleglosc) {
            return cel;
        }

        if (droga == 0) {
            return this;
        }

        double ulamek = droga / odleglosc;

        double noweX = x + dx * ulamek;
        double noweY = y + dy * ulamek;

        return new Pozycja(noweX, noweY);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void wypisz() {
        System.out.println("(" + x + ", " + y + ")");
    }
}
