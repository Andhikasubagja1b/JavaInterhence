package konversisuhu;

public class KonversiSuhu2 extends KonversiSuhu {
    // tidak perlu override celciusToFahrenheit jika sudah ada di induk
    // tapi jika kamu menulisnya di sini, pastikan implementasinya benar:
    // public double celciusToFahrenheit(double c) {
    //     return (c * 9.0 / 5.0) + 32;
    // }

    public double fahrenheitToReamur(double f) {
        return (f - 32) * 4.0 / 9.0;
    }

    public double reamurToCelcius(double r) {
        return r * 5.0 / 4.0;
    }

    public double reamurToFahrenheit(double r) {
        return (r * 9.0 / 4.0) + 32;
    }
}
