# 📘 Tugas 1 Pemrograman Berorientasi Object
### Meliputi materi :
1. **Class dan Object (Pertemuan 2)**
2. **Encapsulation (Pertemuan 3)**
3. **Constructor (Pertemuan 4)**

```
Nama : Minkhatu Bunga Mahmudah
NIM : 32602400031
```

---

## 💻 Analisa Kode Berikut

### Kode `MakhlukHidup.java` dan `TestAccess.java` versi `ERROR`
><div style="color: blue">
><strong>Tugas:<br/>
>1. Temukan, jelaskan, dan perbaiki setiap error berkaitan dengan materi pada MakhlukHidup.java dan TestAccess.java. Ada 10+ kesalahan. Setiap kesalahan memiliki skor (lihat pada tabel skor). Skor minimal LULUS = 60.
><br/>
>2. Tuliskan output dari TestAccess jika kode sudah diperbaiki
></strong>
</div>
 
## KODE SOAL
```java

public class MakhlukHidup {

    private string nama;       
    private String jenis;
    public double berat = -1.0;  
    private int umur;


    public MakhlukHidup() {
        this.nama = "Unknown";
        this.jenis = "Unknown";
        this.umur = 15;
        this.berat = 10.0;
    }

    public void MakhlukHidup(String nama) { 
        this.nama = nama;
        this.jenis = "Salah";
        this.umur = 12;
        this.berat = 170.0;
    }

    public makhlukHidup(String nama, String jenis, int umur, double berat) { 
        this.nama = jenis;  
        this.jenis = nama; 
        this.umur = umur;
        this.berat = berat;
    }

    public MakhlukHidup(MakhlukHidup other) {
        this.nama = nama; 
        this.jenis = other.jenis; 
        this.umur = this.umur; 
        this.berat = other.berat;
    }


    public void setUmur(String umur) { 
        this.umur = umur;
    }

    public void setNama(String nama) {
        nama = this.nama; 
    }

    public int getInfo() { 
        return "Nama=" + nama + ", Jenis=" + jenis 
        + ", Umur=" + umur + ", Berat=" + berat;
    }
}

```

```java
class TestAccess {
    public static void main(String[] args) {
        MakhlukHidup m = new MakhlukHidup();
        
        m.nama = "Kucing";  
        
        MakhlukHidup m2 = new MakhlukHidup("Harimau", "Hewan", 3, 120.0);
        
        MakhlukHidup m3 = new MakhlukHidup(m2);
 
        System.out.println(m.getInfo());
        
        System.out.println(m2.getInfo());
        
        m2.MakhlukHidup("Kuda"); 
                
        System.out.println(m2.getInfo());
        
        m3.setUmur(-10); 
        
        System.out.println(m3.getInfo());

        
    }
}
```
## KODE PENYELESAIAN
```java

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
        this.umur = umur; 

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

```

```java
class TestAccess {
    public static void main(String[] args) {
        MakhlukHidup m = new MakhlukHidup();
        
        m.setNama("Kucing"); //error karena nama atribut bersifat private (gunakan setter)
        
        MakhlukHidup m2 = new MakhlukHidup("Harimau", "Hewan", 3, 120.0);
        
        //mengcopy objek m2 ke m3 
        MakhlukHidup m3 = new MakhlukHidup(m2);
 
        System.out.println(m.getInfo());
        
        System.out.println(m2.getInfo());
        
        m2.Makhluk("Kuda"); //ubah nama method sesuai perubahan di Class MakhlukHidup 
                
        System.out.println(m2.getInfo());
        
        m3.setUmur(10); //Umur negatif tidak logis, tetapi tidak ada  validasi di setter 
        
        System.out.println(m3.getInfo());

        
    }
}

```
```
Output 

Nama=Kucing, Jenis=Unknown, Umur=15, Berat=10.0
Nama=Harimau, Jenis=Hewan, Umur=3, Berat=120.0 
Nama=Kuda, Jenis=Salah, Umur=12, Berat=170.0   
Nama=Harimau, Jenis=Hewan, Umur=10, Berat=120.0
```
## PENYELESAIAN 
| No |    Class   |Kesalahan|Perbaikan|
|----|------------|---------|---------|
| 1  |MakhlukHidup|   `string` pada atribut nama salah penulisan.    |   seharusnya `String` huruf S-nya harus kapital.      |
| 2  |MakhlukHidup| Pada `double berat` berisikan inisialisasi berisi `-10`.    |  Seharusnya berat badan itu tidak logis jika `negatif`. Dengan itu tindakan tersebut sia-sia dan lebih baik tidak usah diinisialisasikan. |
|3  |MakhlukHidup   | Pada `public void MakhlukHidup`. |Bukan constructor karena ada void(dihindari nama method yang sama dengan nama class). Dengan itu mengganti nama method menjadi `public void Makhluk`
| 4  |MakhlukHidup|  Salah penulisan nama constructor `makhlukHidup`.  |    Seharusnya `MakhlukHidup` sama dengan nama classnya yaitu menggunakan M kapital.             |
| 5  |MakhlukHidup|  Pada `this.nama = jenis`.       |    Seharusnya itu `this.nama = nama` itu terbalik dengan bawahnya.   |
| 6  |MakhlukHidup| Pada `this.jenis = nama`.        |    Seharusnya itu `this.jenis = jenis` itu terbalik dengan atasnya.     |
| 7  |MakhlukHidup|     Pada `this.nama = nama`.    | Seharusnya `this.nama = other.nama`.         |
| 8  |MakhlukHidup|    Pada `this.umur = this.umur`     | Seharusnya `this.umur = other.umur `        |
| 9  |MakhlukHidup|   Pada `void setUmur` parameter bertuliskan `String`.    |Seharusnya parameternya adalah `integer`.         |
| 10  |MakhlukHidup|     Pada `nama = this.nama`    |   Seharusya `this.nama = nama` itu terbalik penulisannya(Kesalahan logika, tidak terpengaruh apa-apa)     |
| 11 |MakhlukHidup|    Pada `int getInfo`      |     Seharusnya return type nya `String`    |
| 12 |  TestAccess   |     Pada `m.nama = "Kucing"`    |      Karena nama atribut bersifat private maka digunakanlah setter `m.setNama("Kucing")`.   |
| 13 |   TestAccess  |     Pada awalnya `m2.MakhlukHidup("Kuda")`    |    Maka mengganti nama method menyesuaikan dengan class MakhlukHidup `m2.Makhluk("Kuda")`     |
| 14 |   TestAccess  |  Pada `m3.setUmur(-10)`       |    Umur yang negatif tidak logis, tetapi tidak ada  validasi di setter maka dihilangkan negatifnya `m3.setUmur(10)`.     |
```



## Table Score
| No | Error | Materi terkait            | Skor |
|----|-------|---------------------------|------|
| 1  | ERR1  | Class & Object (syntax)   | 10   |
| 2  | ERR2  | Class & Object (type)     | 10   |
| 3  | ERR3  | Constructor/init          | 10   |
| 4  | ERR4  | Encapsulation / Setter    | 10   |
| 5  | ERR5  | Constructor (copy)        | 10   |
| 6  | ERR6  | Constructor (copy)        | 10   |
| 7  | ERR7  | Encapsulation / Setter    | 10   |
| 8  | ERR8  | Class & Object (type)     | 10   |
| 9  | ERR9  | Class & Object (type)     | 10   |
| 10 | ERR10 | Encapsulation / Validation| 10   |
**Total skor : 100**

## Petunjuk Pengerjaan

Temukan semua ERR#, jelaskan kenapa salah dalam bentuk table dengan kolom berikut, selanjutnya tulis kode perbaikannya.

| No | Class        | Kesalahan | Perbaikan |
|----|--------------|-----------|-----------|
| 1 | MakhlukHidup | [contoh] variable `jumlah` salah penulisan akses `publik` | seharusnya `public jumlah = 10`|

2. Kompilasi dan jalankan setelah diperbaiki.
3. Upload kode pada **Github** repository anda dan **upload link nya ke dalam sinau** di topik **Tugas 1 PBO** disertai **file penjelasannya** dalam format word atau markdown

> Peringatan : Penggunaan AI tidak menjamin jawaban anda semuanya benar
