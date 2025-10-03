class TestAccess {
    public static void main(String[] args) {
        MakhlukHidup m = new MakhlukHidup();
        
        m.setNama("Kucing"); //error karena nama atribut bersifat private (gunaakan setter)
        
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
