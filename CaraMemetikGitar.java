class AlatMusik {
    String nama;

    public AlatMusik(String nama) {
        this.nama = nama;
    }

    void mainkan() {
        System.out.println(nama + " gitar lagi dimainkan");
    }
}

class Gitar extends AlatMusik {
    public Gitar(String nama) {
        super(nama);
    }

    void petikSenar() {
        System.out.println(nama + " dipetik, menghasilkan suara yang indah");
    }

    @Override
    void mainkan() {
        System.out.println(nama + " berbunyi: kentrung-kentrung");
    }
}

public class CaraMemetikGitar {
    public static void main(String[] args) {
        System.out.println("Nama: Dyas Alif Maulana");
        System.out.println("NIM : 32602400015");
        System.out.println("===============================");
        System.out.println("---Pewarisan Sederhana---");

        AlatMusik piano = new AlatMusik("Piano");
        piano.mainkan();

        Gitar gitarAkustik = new Gitar("Gitar Akustik");
        gitarAkustik.mainkan(); 
        gitarAkustik.petikSenar(); 
    }
}