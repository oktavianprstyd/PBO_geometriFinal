package aplikasibangungeometri;

public class LimasPersegi extends Persegi implements Runnable {

    double tinggi;
    double volume;
    double luasPermukaan;
    double sisiMiring;

    public LimasPersegi() {}

    public LimasPersegi(double sisi, double tinggi) throws Exception {
        super(sisi);
        if (tinggi <= 0) {
            Exception ex = new Exception("LimasPersegi: tinggi harus lebih dari 0.");
            throw ex;
        }
        this.tinggi = tinggi;
    }

    @Override
    public double hitungLuas() throws Exception {
        return hitungLuasPermukaan();
    }

    public double hitungVolume() throws Exception {
        if (tinggi <= 0) {
            Exception ex = new Exception("LimasPersegi: tinggi belum diset dengan benar.");
            throw ex;
        }
        volume = (1.0 / 3.0) * super.luas * tinggi;
        return volume;
    }
    
    public double hitungVolume(double sisi, double tinggi) throws Exception {
        if (tinggi <= 0) {
            Exception ex = new Exception("LimasPersegi: tinggi belum diset dengan benar.");
            throw ex;
        }
        volume = (1.0 / 3.0) * super.hitungLuas(sisi) * tinggi;
        return volume;
    }

    public double hitungLuasPermukaan() throws Exception {
        if (tinggi <= 0) {
            Exception ex = new Exception("LimasPersegi: tinggi belum diset dengan benar.");
            throw ex;
        }
        sisiMiring = Math.sqrt(Math.pow(sisi / 2, 2) + Math.pow(tinggi, 2));
        luasPermukaan = super.luas + (4 * (0.5 * sisi * sisiMiring));
        return luasPermukaan;
    }
    
    public double hitungLuasPermukaan(double sisi, double tinggi) throws Exception {
        if (tinggi <= 0) {
            Exception ex = new Exception("LimasPersegi: tinggi belum diset dengan benar.");
            throw ex;
        }
        sisiMiring = Math.sqrt(Math.pow(sisi / 2, 2) + Math.pow(tinggi, 2));
        luasPermukaan = super.hitungLuas(sisi) + (4 * (0.5 * sisi * sisiMiring));
        return luasPermukaan;
    }

    @Override
    public void generateData() {
        sisi = Math.random() * 10 + 1;
        tinggi = Math.random() * 10 + 1;
    }

    @Override
    public void run() {
        try {
            generateData();  // <-- PENTING: Generate data dulu!
            hitungLuas();
            hitungVolume();
            Thread.sleep((int)(Math.random() * 100));
        } catch (Exception e) {
            System.out.println("Limas error: " + e.getMessage());
        }
    }
}