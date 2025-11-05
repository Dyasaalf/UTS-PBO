class AkunBank {
    
    private String nomorAkun = "082133905522"; 
    
    protected double saldo = 5000000.0; 
    
    public String namaPemilik = "Maulana Alif Dyas"; 

    public String getNomorAkun() {
        return nomorAkun;
    }
    
    public void tampilkanSaldo() {
        System.out.println("Saldo Akun: Rp" + saldo);
    }
}

class RekeningTabungan extends AkunBank {
    void tampilkanInfoLengkap() {
        System.out.println("Detail Rekening Tabungan : ");
        System.out.println("1. No. Akun (via Public Getter): " + getNomorAkun());
        System.out.println("2. Saldo (Protected): Rp" + saldo);
        System.out.println("3. Nama Pemilik (Public): " + namaPemilik);
    }
}

public class RekeningBank {
    public static void main(String[] args) {
        System.out.println("Nama: Dyas Alif Maulana");
        System.out.println("NIM : 32602400015");
        System.out.println("===============================");
        System.out.println("--- Pengaruh Access Modifier ---");

        RekeningTabungan rekening = new RekeningTabungan();
        rekening.tampilkanInfoLengkap();

        System.out.println("\n--- Akses dari Objek Luar (Main Class) ---");
        System.out.println("No. Akun: " + rekening.getNomorAkun()); 
        
        rekening.tampilkanSaldo(); 
        rekening.namaPemilik = "Dyas Alif Maulana"; 
        System.out.println("Nama Pemilik setelah diubah: " + rekening.namaPemilik);
    }
}