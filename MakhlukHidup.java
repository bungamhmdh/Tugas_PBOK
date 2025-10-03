public class MakhlukHidup {

    private String nama;       //string harusnya String (error)
    private String jenis;
    public double berat = -1.0;  //berat tidak mungkin negatif. Tindakan sia-sia
    private int umur;


    public MakhlukHidup() {
        this.nama = "Unknown";
        this.jenis = "Unknown";
        this.umur = 15;
        this.berat = 10.0;
    }

    public void Makhluk(String nama) { //seharusnya ini bukan constructor, sebaiknya nama yang sama dengan class dihindari
        this.nama = nama;
        this.jenis = "Salah";
        this.umur = 12;
        this.berat = 170.0;
    }

    public MakhlukHidup(String nama, String jenis, int umur, double berat) { //nama class harusnya diawali huruf besar
        this.nama = nama;//terbalik, seharusnya this.nama = nama; (error)
        this.jenis = jenis; //terbalik, seharusnya this.jenis = jenis; (error)
        this.umur = umur;
        this.berat = berat;
    }
    
    public MakhlukHidup(MakhlukHidup other) { 
        this.nama = other.nama; //seharusnya this.nama = other.nama; (error) mengikuti atribut objek other
        this.jenis = other.jenis; 
        this.umur = other.umur; //seharusnya this.umur = other.umur; (error)
        this.berat = other.berat;
    }

    public void setUmur(int umur) { //seharusnya parameter bertipe int (error)
        if (umur >= 0){
            this.umur = umur;
        }else {
            System.out.println("Umur tidak boleh negatif");
        }
    }

    public void setNama(String nama) {
        //nama = this.nama; terbalik tidak mengefek apa-apa tetapi salah logika
        this.nama = nama;
    }

    public String getInfo() { //seharusnya return type String (error)
        return "Nama=" + nama + ", Jenis=" + jenis 
        + ", Umur=" + umur + ", Berat=" + berat;
    }
}