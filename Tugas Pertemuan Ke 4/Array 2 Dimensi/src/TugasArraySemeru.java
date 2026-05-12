import java.util.Scanner;

public class TugasArraySemeru {
    public static void main(String[] args) {

//Inisialisasi Peta berdasarkan gambar (6 baris x 12 kolom)
//H = Hijau (Bisa dilewati), X = Merah (Jurang), P = (Puncak), dll.

String [][] map = {
{"P","X","X","X","X","X","X","X","X","H","H","H"},
{"H","X","H","H","H","X","X","P3","X","H","X","H"},
{"H","X","X","X","H","P4","H","H","H","H","X","H"},
{"H","TC","H","H","H","X","H","H","X","X","X","H"},
{"H","H","X","H","H","X","P2","X","X","X","X","H"},
{"P5","H","X","RK","H","X","H","H","H","H","H","P1"}
};

try (Scanner sc = new Scanner(System.in)) {
    {
    
    //Input User
    System.out.println("Masukkan Tenaga Awal:");
    int tenaga = sc.nextInt();
    System.out.println("Masukkan Jalur Pergerakan:");
    String jalur = sc.next();
    
    //Posisi awal di P1 (Baris 5, kolom 11)
    int barisAktual = 5;
    int kolomAktual = 11;
    //Loop setiap langkah dalam jalur
    for (int i = 0; i < jalur.length(); i++){
        char langkah = jalur.charAt(i);
        tenaga--;
    if (map[barisAktual][kolomAktual].equals("X")){
    }
    
    //Jika istirahat 'r'
    if (langkah == 'r') {
        String lokasi = map[barisAktual][kolomAktual];
    
    //Cek apakah di pos(P1,P2,P3,P4,P5,RK,TC)
    if (lokasi.equals("H")|| lokasi.equals("X")|| lokasi.equals("P")){
        System.out.println("Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia");
        return;
        } else {
            tenaga += 10;
            continue; 
    //Istirahat tidak mengurangi tenaga normal dan tidak pindah Posisi
        }
    }
    //Gerak berarti kurangi 1 tenaga--;
    //Logika Pergerakan
        if (langkah =='L') kolomAktual--;
        else if (langkah =='R') kolomAktual++;
        else if (langkah =='U') barisAktual--;
        else if (langkah =='D') barisAktual++;
    
    //Cek batas Array dan Jurang (X)
    if (barisAktual <0 || barisAktual >= 6 || kolomAktual <0||
        kolomAktual >= 12 || map[barisAktual][kolomAktual].equals("X")){
            break;
        }
       
    //Cek jika tenaga hanis di tengah jalan (sebelum sampai tujuan akhir)
    if (tenaga <0){
        break;
    }
    }
    //Output akhir berdasarkan kondisi
    System.out.println("------------------------------------");
    if (map[barisAktual][kolomAktual].equals("X")) {
        System.out.println("Jalur anda salah, anda masuk ke jurang/blank 45");
    } else if (tenaga <0){
            System.out.println("Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
        } else if (map[barisAktual][kolomAktual].equals("P")){
            System.out.println("Selamat Pendakian anda berhasil mencapai puncak Mahameru, sisa tenaga anda : " + tenaga);
    
        } else {
    //Jika sampai di jalur benar tapi bukan puncak setelah string habbis 
    System.out.println("Pendakian berakhir di koordinat[" +barisAktual + ","+ kolomAktual + "], namun belum mencapai Puncak.");
    
        }
       sc.close();
      }
}
}
}
