package symulator;

public class Samochod {

    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
    }

    public void wlacz() {
        silnik.wlacz();
    }

    public void wylacz() {
        silnik.wylacz();

        skrzynia.wcisnijSprzeglo();
        skrzynia.zmienBieg(0);
        skrzynia.puscSprzeglo();
    }
    public int zmienBiegO(int roznica) {
        return skrzynia.zmienBiegO(roznica);
    }
    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }
    public Silnik getSilnik() {
        return silnik;
    }
}
