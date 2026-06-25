package aplikasibangungeometri;

public class PrismaBujurSangkar extends Persegi implements Runnable {

    double tinggi;
    double volume;
    double luasPermukaan;

    public PrismaBujurSangkar() {}

    public PrismaBujurSangkar(double sisi, double tinggi) throws Exception {
        super(sisi);
        if (tinggi <= 0) {
            Exception ex = new Exception("PrismaBujurSangkar: tinggi harus lebih dari 0.");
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
            Exception ex = new Exception("PrismaBujurSangkar: tinggi belum diset dengan benar.");
            throw ex;
        }
        volume = super.luas * tinggi;
        return volume;
    }
    
    public double hitungVolume(double sisi, double tinggi) throws Exception {
        if (tinggi <= 0) {
            Exception ex = new Exception("PrismaBujurSangkar: tinggi belum diset dengan benar.");
            throw ex;
        }
        volume = super.hitungLuas(sisi) * tinggi;
        return volume;
    }
    
    public double hitungLuasPermukaan() throws Exception {
        if (tinggi <= 0) {
            Exception ex = new Exception("PrismaBujurSangkar: tinggi belum diset dengan benar.");
            throw ex;
        }
        luasPermukaan = (2 * super.luas) + (super.keliling * tinggi);
        return luasPermukaan;
    }
    
    public double hitungLuasPermukaan(double sisi,double tinggi) throws Exception {
        if (tinggi <= 0) {
            Exception ex = new Exception("PrismaBujurSangkar: tinggi belum diset dengan benar.");
            throw ex;
        }
        luasPermukaan = (2 * super.hitungLuas(sisi)) + (super.hitungKeliling(sisi) * tinggi);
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
            System.out.println("Prisma error: " + e.getMessage());
        }
    }
}