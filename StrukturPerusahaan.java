class Pegawai {
    String nama;
    
    public Pegawai(String nama) {
        this.nama = nama;
    }

    void bekerja() {
        System.out.println(nama + " sedang melaksanakan tugas harian sebagai Pegawai");
    }
}
class Manajer extends Pegawai {
    public Manajer(String nama) {
        super(nama);
    }
    void memimpin() {
        System.out.println(nama + " bertanggung jawab memimpin tim");
    }
}

class Direktur extends Manajer {
    public Direktur(String nama) {
        super(nama);
    }

    void ambilKeputusanStrategis() {
        System.out.println(nama + " mengambil keputusan penting untuk masa depan perusahaan");
    }
    

    void tampilkanSemuaPerilaku() {
        System.out.println("\nPerilaku Lengkap Direktur " + this.nama + ":");
        bekerja(); 
        memimpin(); 
        ambilKeputusanStrategis();
    }
}
public class StrukturPerusahaan {
    public static void main(String[] args) {
        System.out.println("Nama: Dyas Alif Maulana");
        System.out.println("NIM : 32602400015");
        System.out.println("===============================");
        System.out.println("--- Pewarisan Multilevel ---");
        
        Direktur direkturUtama = new Direktur("Dyas Alif Maulana");
        direkturUtama.tampilkanSemuaPerilaku(); 
    }
}