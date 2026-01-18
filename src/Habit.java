public class Habit {
    private String nama;
    private String deskripsi;
    private int targetHarian;
    private int progres;

    public Habit(String nama, String deskripsi, int targetHarian) {
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.targetHarian = targetHarian;
        this.progres = 0;
    }

    public void tambahProgres() {
        if (progres < targetHarian) {
            progres++;
        }
    }

    @Override
    public String toString() {
        return nama + " | " + deskripsi +
                " | Progres: " + progres + "/" + targetHarian;
    }
}
