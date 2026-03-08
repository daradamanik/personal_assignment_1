import java.util.Scanner;
//library untuk menerima input user

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //array untuk simpan 5 objek mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];

        //buat objek lalu simpan ke array
        daftar[0] = new Mahasiswa("Budi","12345","Informatika",2.75);
        daftar[1] = new Mahasiswa("Dani","54321","Kedokteran",3.75);
        daftar[2] = new Mahasiswa("Ani","67890","Peternakan",3.25);
        daftar[3] = new Mahasiswa("Tono","09876","Matematika",2.65);
        daftar[4] = new Mahasiswa("Rina","34251","Sosiologi",3.55);

        System.out.println("=== Data Mahasiswa ===");
        for (int i = 0; i < daftar.length; i++){
            daftar[i].tampilkanInfo();
        }

        //menerima input user
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate IPK: ");
        String searchNim = input.nextLine(); //search nim
        boolean found = false;

        //proses mencari nim dan merubah IPK
        for (int i = 0; i < daftar.length; i++) {
            if (daftar[i].getNim().equals(searchNim)) {
                found = true;
                //ubah ipk
                System.out.print("Masukkan IPK baru: ");
                double ipkBaru = input.nextDouble();

                daftar[i].updateIpk(ipkBaru);

                //data terbaru
                System.out.println("\n=== Data Setelah Update ===");
                daftar[i].tampilkanInfo();
                break;
            }
        }

        //kondisi apabila nim tidak ditemukan
        if (!found) {
            System.out.println("NIM tidak ditemukan/tidak valid.");
        }

        input.close();
    }
}