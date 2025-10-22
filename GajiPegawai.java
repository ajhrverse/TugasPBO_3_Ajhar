package PBO9_pertemuan3;
public class GajiPegawai {
    public static void main(String[] args) {      
        //    atribut
    int npm = 240117001;
    String nama = "John Doe";
    String alamt = "Jl.Lorem Ipsum, Kecamatan Cianjur, Java Barat";
    String jabatn = "Manajer";
    int gajipok = 2000000;
    int tunjajab = 300000;
    int tunjis = 200000;
    int tunjak = 150000;
    int togaj = gajipok + tunjajab + tunjis + tunjak;
    int treetunj = gajipok + tunjajab + tunjak;
    double persen = 0.1;
    int pajkhas =  (int)(persen * treetunj);
    int gajber = (int)(togaj - pajkhas);   
        
        System.out.println("Nomor Induk Karyawan :" + npm);
        System.out.println("Nama Karyawan        :" + nama);
        System.out.println("Alamat               :" + alamt);
        System.out.println("Jabatan              :" + jabatn);
        System.out.println("Gaji Pokok           :" + gajipok);
        System.out.println("Tunjangan Jabatan    :" + tunjajab);
        System.out.println("Tunjangan Istri      :" + tunjis);
        System.out.println("Tunjangan Anak       :" + tunjak);
        System.out.println("Total Gaji           :" + togaj);
        System.out.println("Pajak Penghasilan    :" + pajkhas);
        System.out.println("Gaji Bersih          :" + gajber);
    }
}
