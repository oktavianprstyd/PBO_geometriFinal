package aplikasibangungeometri;

public class Persegi implements Runnable {

    double sisi;
    double luas;
    double keliling;

    public Persegi() {}

    public Persegi(double sisi) throws Exception {
        if (sisi <= 0) {
            Exception ex = new Exception("Persegi: sisi harus lebih dari 0.");
            throw ex;
        }
        this.sisi = sisi;
    }

    public double hitungLuas() throws Exception {
        if (sisi <= 0) {
            Exception ex = new Exception("Persegi: sisi belum diset dengan benar.");
            throw ex;
        }
        luas = sisi * sisi;
        return luas;
    }
    
    public double hitungLuas(double sisi) throws Exception {
        if (sisi <= 0) {
            Exception ex = new Exception("Persegi: sisi belum diset dengan benar.");
            throw ex;
        }
        luas = sisi * sisi;
        return luas;
    }

    public double hitungKeliling() throws Exception {
        if (sisi <= 0) {
            Exception ex = new Exception("Persegi: sisi belum diset dengan benar.");
            throw ex;
        }
        keliling = 4 * sisi;
        return keliling;
    }
    
    public double hitungKeliling(double sisi) throws Exception {
        if (sisi <= 0) {
            Exception ex = new Exception("Persegi: sisi belum diset dengan benar.");
            throw ex;
        }
        keliling = 4 * sisi;
        return keliling;
    }

    public void generateData() {
        sisi = Math.random() * 10 + 1;
    }

    @Override
    public void run() {
        try {
            generateData();  // <-- PENTING: Generate data dulu!
            hitungLuas();
            hitungKeliling();
            Thread.sleep((int)(Math.random() * 100));
        } catch (Exception e) {
            System.out.println("Persegi error: " + e.getMessage());
        }
    }
}