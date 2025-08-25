package tugas_pak_bas;


    import java.util.Scanner;

class card {
    private int saldo;


    public card(int saldoAwal) {
        this.saldo = saldoAwal;
    }


    public int getSaldo() {
        return saldo;
    }


    public void tapIn() {
        if (saldo >= 10000) {
            saldo -= 3000;
            System.out.println("Tap in berhasil! Saldo berkurang Rp3000");
        } else {
            System.out.println("Tap in gagal! Saldo kurang dari Rp10.000, silakan isi ulang.");
        }
    }


    public void isiSaldo(int nominal) {
        saldo += nominal;
        System.out.println("Isi saldo berhasil! Saldo bertambah Rp" + nominal);
    }
}

public class etoll {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Masukkan saldo awal kartu: ");
        int saldoAwal = input.nextInt();
        card kartu = new card(saldoAwal);

        int pilihan;
        do {
            System.out.println("\n=== Menu Kartu Elektronik ===");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Tap In");
            System.out.println("3. Isi Saldo");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Saldo Anda: Rp" + kartu.getSaldo());
                    break;
                case 2:
                    kartu.tapIn();
                    break;
                case 3:
                    System.out.print("Masukkan nominal isi saldo: ");
                    int nominal = input.nextInt();
                    kartu.isiSaldo(nominal);
                    break;
                case 4:
                    System.out.println("Terima kasih sudah menggunakan layanan kartu.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);

        input.close();
    }
}

