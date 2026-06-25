package aplikasibangungeometri;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Aplikasi Bangun Geometri - tampilInfo() di main class
 * VERSI FIX: Thread pool terpisah per bangun sesuai input user
 */
public class AplikasiBangunGeometri extends JFrame {

    CardLayout cardLayout;
    JPanel mainPanel;
    Persegi persegiTerakhir;

    // Panel komponen
    JPanel persegiPanel, limasPanel, prismaPanel, demoPanel;
    JTextField txtSisiPersegi, txtSisiLimas, txtTinggiLimas, txtSisiPrisma, txtTinggiPrisma;
    JTextArea areaPersegi, areaLimas, areaPrisma;

    // Demo
    JTextField txtJumlah;
    JTextField txtThreadPersegi, txtThreadLimas, txtThreadPrisma;
    JProgressBar pbPersegi, pbLimas, pbPrisma;
    JTextArea areaStatus;
    JButton btnMulai;

    public AplikasiBangunGeometri() {
        setTitle("Aplikasi Bangun Geometri");
        setSize(700, 500);
        setMinimumSize(new Dimension(500, 400));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        buatMenu();
        buatPersegiPanel();
        buatLimasPanel();
        buatPrismaPanel();
        buatDemoPanel();

        add(mainPanel);
        setVisible(true);
    }

    private JPanel buatBaris(String label, JTextField field) {
        JPanel p = new JPanel(new BorderLayout(8, 0));
        p.setBorder(new EmptyBorder(2, 0, 2, 0));
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(80, 24));
        p.add(lbl, BorderLayout.WEST);
        p.add(field, BorderLayout.CENTER);
        return p;
    }

    // ==================== MENU ====================
    private void buatMenu() {
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setBorder(new EmptyBorder(20, 40, 20, 40));

        JLabel judul = new JLabel("Aplikasi Bangun Geometri", SwingConstants.CENTER);
        judul.setFont(new Font("Dialog", Font.BOLD, 20));

        String[] labels = {
            "Kalkulator Persegi",
            "Kalkulator Limas Persegi",
            "Kalkulator Prisma Bujur Sangkar",
            "Demo Multi-thread"
        };
        String[] cards = {"PERSEGI", "LIMAS", "PRISMA", "DEMO"};

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.weightx = 1;
        gbc.gridx = 0;

        gbc.gridy = 0;
        menuPanel.add(judul, gbc);

        for (int i = 0; i < labels.length; i++) {
            JButton btn = new JButton(labels[i]);
            final String card = cards[i];
            btn.addActionListener(e -> cardLayout.show(mainPanel, card));
            btn.setPreferredSize(new Dimension(280, 36));
            gbc.gridy = i + 1;
            menuPanel.add(btn, gbc);
        }

        mainPanel.add(menuPanel, "MENU");
    }

    // ==================== tampilInfo() METHODS (DI MAIN CLASS) ====================

    private String tampilInfoPersegi(Persegi p) throws Exception {
        p.hitungLuas();
        p.hitungKeliling();
        return """
               ===== PERSEGI =====
               Sisi      : %.2f
               Luas      : %.2f
               Keliling  : %.2f
               """.formatted(p.sisi, p.luas, p.keliling);
    }

    private String tampilInfoLimas(LimasPersegi l) throws Exception {
        l.luas = l.sisi * l.sisi;  // set luas alas langsung, karena hitungLuas() di-override
        l.hitungVolume();
        l.hitungLuasPermukaan();
        return """
               ===== LIMAS PERSEGI =====
               Sisi             : %.2f
               Tinggi           : %.2f
               Luas Alas        : %.2f
               Volume           : %.2f
               Luas Permukaan   : %.2f
               """.formatted(l.sisi, l.tinggi, l.luas, l.volume, l.luasPermukaan);
    }

    private String tampilInfoPrisma(PrismaBujurSangkar p) throws Exception {
        p.luas = p.sisi * p.sisi;      // set luas alas langsung, karena hitungLuas() di-override
        p.keliling = 4 * p.sisi;       // set keliling juga
        p.hitungVolume();
        p.hitungLuasPermukaan();
        return """
               ===== PRISMA BUJUR SANGKAR =====
               Sisi             : %.2f
               Tinggi           : %.2f
               Luas Alas        : %.2f
               Volume           : %.2f
               Luas Permukaan   : %.2f
               """.formatted(p.sisi, p.tinggi, p.luas, p.volume, p.luasPermukaan);
    }

    // ==================== PERSEGI ====================
    private void buatPersegiPanel() {
        persegiPanel = new JPanel(new BorderLayout(8, 8));
        persegiPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

        txtSisiPersegi = new JTextField();

        JPanel input = new JPanel(new GridLayout(0, 1, 4, 4));
        input.add(new JLabel("Kalkulator Persegi"));
        input.add(buatBaris("Sisi :", txtSisiPersegi));

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        JButton btnHitung = new JButton("Hitung");
        JButton btnGenerate = new JButton("Generate");
        JButton btnReset = new JButton("Reset");
        tombol.add(btnHitung);
        tombol.add(btnGenerate);
        tombol.add(btnReset);
        input.add(tombol);

        areaPersegi = new JTextArea();
        areaPersegi.setEditable(false);
        areaPersegi.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JButton btnKembali = new JButton("← Kembali ke Menu");

        persegiPanel.add(input, BorderLayout.NORTH);
        persegiPanel.add(new JScrollPane(areaPersegi), BorderLayout.CENTER);
        persegiPanel.add(btnKembali, BorderLayout.SOUTH);

        btnHitung.addActionListener(e -> {
            try {
                double sisi = Double.parseDouble(txtSisiPersegi.getText().trim().replace(',', '.'));
                Persegi p = new Persegi(sisi);
                persegiTerakhir = p;
                areaPersegi.setText(tampilInfoPersegi(p));
            } catch (Exception ex) {
                tampilError(ex.getMessage());
            }
        });

        btnGenerate.addActionListener(e -> {
            try {
                Persegi p = new Persegi();
                p.generateData();
                persegiTerakhir = p;
                txtSisiPersegi.setText(String.valueOf(p.sisi));
                areaPersegi.setText(tampilInfoPersegi(p));
            } catch (Exception ex) {
                tampilError(ex.getMessage());
            }
        });

        btnReset.addActionListener(e -> {
            txtSisiPersegi.setText("");
            areaPersegi.setText("");
        });

        btnKembali.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        mainPanel.add(persegiPanel, "PERSEGI");
    }

    // ==================== LIMAS ====================
    private void buatLimasPanel() {
        limasPanel = new JPanel(new BorderLayout(8, 8));
        limasPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

        txtSisiLimas = new JTextField();
        txtTinggiLimas = new JTextField();

        JPanel input = new JPanel(new GridLayout(0, 1, 4, 4));
        input.add(new JLabel("Kalkulator Limas Persegi"));
        input.add(buatBaris("Sisi :", txtSisiLimas));
        input.add(buatBaris("Tinggi :", txtTinggiLimas));

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        JButton btnHitung = new JButton("Hitung");
        JButton btnGenerate = new JButton("Generate");
        JButton btnGunakan = new JButton("Pakai Data Persegi");
        JButton btnReset = new JButton("Reset");
        tombol.add(btnHitung);
        tombol.add(btnGenerate);
        tombol.add(btnGunakan);
        tombol.add(btnReset);
        input.add(tombol);

        areaLimas = new JTextArea();
        areaLimas.setEditable(false);
        areaLimas.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JButton btnKembali = new JButton("← Kembali ke Menu");

        limasPanel.add(input, BorderLayout.NORTH);
        limasPanel.add(new JScrollPane(areaLimas), BorderLayout.CENTER);
        limasPanel.add(btnKembali, BorderLayout.SOUTH);

        btnHitung.addActionListener(e -> {
            try {
                double sisi = Double.parseDouble(txtSisiLimas.getText().trim().replace(',', '.'));
                double tinggi = Double.parseDouble(txtTinggiLimas.getText().trim().replace(',', '.'));
                LimasPersegi l = new LimasPersegi(sisi, tinggi);
                areaLimas.setText(tampilInfoLimas(l));
            } catch (Exception ex) {
                tampilError(ex.getMessage());
            }
        });

        btnGenerate.addActionListener(e -> {
            try {
                LimasPersegi l = new LimasPersegi();
                l.generateData();
                txtSisiLimas.setText(String.valueOf(l.sisi));
                txtTinggiLimas.setText(String.valueOf(l.tinggi));
                areaLimas.setText(tampilInfoLimas(l));
            } catch (Exception ex) {
                tampilError(ex.getMessage());
            }
        });

        btnGunakan.addActionListener(e -> {
            if (persegiTerakhir != null) {
                txtSisiLimas.setText(String.valueOf(persegiTerakhir.sisi));
            } else {
                tampilError("Belum ada data Persegi.");
            }
        });

        btnReset.addActionListener(e -> {
            txtSisiLimas.setText("");
            txtTinggiLimas.setText("");
            areaLimas.setText("");
        });

        btnKembali.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        mainPanel.add(limasPanel, "LIMAS");
    }

    // ==================== PRISMA ====================
    private void buatPrismaPanel() {
        prismaPanel = new JPanel(new BorderLayout(8, 8));
        prismaPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

        txtSisiPrisma = new JTextField();
        txtTinggiPrisma = new JTextField();

        JPanel input = new JPanel(new GridLayout(0, 1, 4, 4));
        input.add(new JLabel("Kalkulator Prisma Bujur Sangkar"));
        input.add(buatBaris("Sisi :", txtSisiPrisma));
        input.add(buatBaris("Tinggi :", txtTinggiPrisma));

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        JButton btnHitung = new JButton("Hitung");
        JButton btnGenerate = new JButton("Generate");
        JButton btnGunakan = new JButton("Pakai Data Persegi");
        JButton btnReset = new JButton("Reset");
        tombol.add(btnHitung);
        tombol.add(btnGenerate);
        tombol.add(btnGunakan);
        tombol.add(btnReset);
        input.add(tombol);

        areaPrisma = new JTextArea();
        areaPrisma.setEditable(false);
        areaPrisma.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JButton btnKembali = new JButton("← Kembali ke Menu");

        prismaPanel.add(input, BorderLayout.NORTH);
        prismaPanel.add(new JScrollPane(areaPrisma), BorderLayout.CENTER);
        prismaPanel.add(btnKembali, BorderLayout.SOUTH);

        btnHitung.addActionListener(e -> {
            try {
                double sisi = Double.parseDouble(txtSisiPrisma.getText().trim().replace(',', '.'));
                double tinggi = Double.parseDouble(txtTinggiPrisma.getText().trim().replace(',', '.'));
                PrismaBujurSangkar p = new PrismaBujurSangkar(sisi, tinggi);
                areaPrisma.setText(tampilInfoPrisma(p));
            } catch (Exception ex) {
                tampilError(ex.getMessage());
            }
        });

        btnGenerate.addActionListener(e -> {
            try {
                PrismaBujurSangkar p = new PrismaBujurSangkar();
                p.generateData();
                txtSisiPrisma.setText(String.valueOf(p.sisi));
                txtTinggiPrisma.setText(String.valueOf(p.tinggi));
                areaPrisma.setText(tampilInfoPrisma(p));
            } catch (Exception ex) {
                tampilError(ex.getMessage());
            }
        });

        btnGunakan.addActionListener(e -> {
            if (persegiTerakhir != null) {
                txtSisiPrisma.setText(String.valueOf(persegiTerakhir.sisi));
            } else {
                tampilError("Belum ada data Persegi.");
            }
        });

        btnReset.addActionListener(e -> {
            txtSisiPrisma.setText("");
            txtTinggiPrisma.setText("");
            areaPrisma.setText("");
        });

        btnKembali.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        mainPanel.add(prismaPanel, "PRISMA");
    }

    // ==================== DEMO MULTI-THREAD ====================
    private void buatDemoPanel() {
        demoPanel = new JPanel(new BorderLayout(8, 8));
        demoPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

        txtJumlah = new JTextField("10");
        txtThreadPersegi = new JTextField("10");
        txtThreadLimas   = new JTextField("5");
        txtThreadPrisma  = new JTextField("3");

        pbPersegi = new JProgressBar(0, 100);
        pbLimas = new JProgressBar(0, 100);
        pbPrisma = new JProgressBar(0, 100);
        for (JProgressBar pb : new JProgressBar[]{pbPersegi, pbLimas, pbPrisma}) {
            pb.setStringPainted(true);
        }

        areaStatus = new JTextArea();
        areaStatus.setEditable(false);
        areaStatus.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        btnMulai = new JButton("▶ Mulai Demo");

        JPanel atas = new JPanel(new GridLayout(0, 1, 4, 4));
        atas.add(new JLabel("Demo Multi-thread — masukkan jumlah objek per bangun:"));
        atas.add(buatBaris("Jumlah :", txtJumlah));

        JPanel threadFields = new JPanel(new GridLayout(1, 3, 8, 0));
        JPanel pThread = new JPanel(new BorderLayout(4, 0));
        pThread.add(new JLabel("Thread Persegi:"), BorderLayout.WEST);
        pThread.add(txtThreadPersegi, BorderLayout.CENTER);
        JPanel lThread = new JPanel(new BorderLayout(4, 0));
        lThread.add(new JLabel("Thread Limas:"), BorderLayout.WEST);
        lThread.add(txtThreadLimas, BorderLayout.CENTER);
        JPanel prThread = new JPanel(new BorderLayout(4, 0));
        prThread.add(new JLabel("Thread Prisma:"), BorderLayout.WEST);
        prThread.add(txtThreadPrisma, BorderLayout.CENTER);
        threadFields.add(pThread);
        threadFields.add(lThread);
        threadFields.add(prThread);
        atas.add(threadFields);

        JPanel bars = new JPanel(new GridLayout(3, 2, 8, 4));
        bars.add(new JLabel("Persegi"));  bars.add(pbPersegi);
        bars.add(new JLabel("Limas"));    bars.add(pbLimas);
        bars.add(new JLabel("Prisma"));   bars.add(pbPrisma);
        atas.add(bars);

        JPanel bawah = new JPanel(new BorderLayout(8, 0));
        JButton btnBersih = new JButton("Bersihkan Log");
        JButton btnKembali = new JButton("← Kembali ke Menu");
        bawah.add(btnMulai, BorderLayout.CENTER);
        bawah.add(btnBersih, BorderLayout.EAST);
        bawah.add(btnKembali, BorderLayout.WEST);

        demoPanel.add(atas, BorderLayout.NORTH);
        demoPanel.add(new JScrollPane(areaStatus), BorderLayout.CENTER);
        demoPanel.add(bawah, BorderLayout.SOUTH);

        btnMulai.addActionListener(e -> {
            try {
                int jumlah = Integer.parseInt(txtJumlah.getText().trim());
                int tPersegi = Integer.parseInt(txtThreadPersegi.getText().trim());
                int tLimas   = Integer.parseInt(txtThreadLimas.getText().trim());
                int tPrisma  = Integer.parseInt(txtThreadPrisma.getText().trim());
                if (jumlah <= 0) {
                    Exception ex = new Exception("Jumlah harus > 0.");
                    throw ex;
                }
                if (tPersegi <= 0 || tLimas <= 0 || tPrisma <= 0) {
                    Exception ex = new Exception("Jumlah thread tiap bangun harus > 0.");
                    throw ex;
                }
                mulaiDemo(jumlah, tPersegi, tLimas, tPrisma);
            } catch (Exception ex) {
                tampilError(ex.getMessage());
            }
        });

        btnBersih.addActionListener(e -> areaStatus.setText(""));
        btnKembali.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));

        mainPanel.add(demoPanel, "DEMO");
    }

    // ==================== MULTITHREADING (FIXED) ====================
    private void mulaiDemo(int jumlah, int tPersegi, int tLimas, int tPrisma) {
        pbPersegi.setValue(0);
        pbLimas.setValue(0);
        pbPrisma.setValue(0);
        areaStatus.append("=== Mulai demo: " + jumlah + " objek per bangun ===\n");
        areaStatus.append("Thread Persegi=" + tPersegi + ", Limas=" + tLimas + ", Prisma=" + tPrisma + "\n");
        btnMulai.setEnabled(false);

        AtomicInteger selesaiPersegi = new AtomicInteger(0);
        AtomicInteger selesaiLimas   = new AtomicInteger(0);
        AtomicInteger selesaiPrisma  = new AtomicInteger(0);

        // ===== FIX: 3 POOL TERPISAH SESUAI INPUT =====
        java.util.concurrent.ExecutorService poolPersegi =
            java.util.concurrent.Executors.newFixedThreadPool(tPersegi);
        java.util.concurrent.ExecutorService poolLimas =
            java.util.concurrent.Executors.newFixedThreadPool(tLimas);
        java.util.concurrent.ExecutorService poolPrisma =
            java.util.concurrent.Executors.newFixedThreadPool(tPrisma);

        for (int i = 0; i < jumlah; i++) {
            final int idx = i + 1;

            // POLIMORFISME: p, p1, p2 bertipe Persegi menunjuk ke masing-masing subclass
            Persegi p  = new Persegi();
            Persegi p1 = new LimasPersegi();
            Persegi p2 = new PrismaBujurSangkar();

            // Submit ke pool Persegi (terpisah)
            poolPersegi.submit(() -> {
                try {
                    p.generateData();
                    p.hitungLuas();
                    p.hitungKeliling();
                    Thread.sleep((int)(Math.random() * 100));
                    int done = selesaiPersegi.incrementAndGet();
                    SwingUtilities.invokeLater(() -> {
                        pbPersegi.setValue(done * 100 / jumlah);
                        areaStatus.append(String.format(
                            "[Persegi-%d] sisi=%.2f | luas=%.2f | keliling=%.2f%n",
                            idx, p.sisi, p.luas, p.keliling));
                    });
                } catch (Exception e) {
                    SwingUtilities.invokeLater(() ->
                        areaStatus.append("[Persegi-" + idx + "] Error: " + e.getMessage() + "\n"));
                }
            });

            // Submit ke pool Limas (terpisah)
            poolLimas.submit(() -> {
                try {
                    p1.generateData();
                    p1.luas = p1.sisi * p1.sisi;           // set luas alas via ref Persegi
                    LimasPersegi l = (LimasPersegi) p1;    // cast untuk akses hitungVolume
                    l.hitungVolume();
                    l.hitungLuasPermukaan();
                    Thread.sleep((int)(Math.random() * 100));
                    int done = selesaiLimas.incrementAndGet();
                    SwingUtilities.invokeLater(() -> {
                        pbLimas.setValue(done * 100 / jumlah);
                        areaStatus.append(String.format(
                            "[Limas-%d] sisi=%.2f | tinggi=%.2f | vol=%.2f | LP=%.2f%n",
                            idx, p1.sisi, l.tinggi, l.volume, l.luasPermukaan));
                    });
                } catch (Exception e) {
                    SwingUtilities.invokeLater(() ->
                        areaStatus.append("[Limas-" + idx + "] Error: " + e.getMessage() + "\n"));
                }
            });

            // Submit ke pool Prisma (terpisah)
            poolPrisma.submit(() -> {
                try {
                    p2.generateData();
                    p2.luas     = p2.sisi * p2.sisi;           // set luas alas via ref Persegi
                    p2.keliling = 4 * p2.sisi;                 // set keliling via ref Persegi
                    PrismaBujurSangkar pr = (PrismaBujurSangkar) p2;  // cast untuk akses hitungVolume
                    pr.hitungVolume();
                    pr.hitungLuasPermukaan();
                    Thread.sleep((int)(Math.random() * 100));
                    int done = selesaiPrisma.incrementAndGet();
                    SwingUtilities.invokeLater(() -> {
                        pbPrisma.setValue(done * 100 / jumlah);
                        areaStatus.append(String.format(
                            "[Prisma-%d] sisi=%.2f | tinggi=%.2f | vol=%.2f | LP=%.2f%n",
                            idx, p2.sisi, pr.tinggi, pr.volume, pr.luasPermukaan));
                    });
                } catch (Exception e) {
                    SwingUtilities.invokeLater(() ->
                        areaStatus.append("[Prisma-" + idx + "] Error: " + e.getMessage() + "\n"));
                }
            });
        }

        // Shutdown semua pool
        poolPersegi.shutdown();
        poolLimas.shutdown();
        poolPrisma.shutdown();

        // Monitor thread tunggu semua pool selesai
        Thread monitor = new Thread(() -> {
            try {
                poolPersegi.awaitTermination(Long.MAX_VALUE, java.util.concurrent.TimeUnit.NANOSECONDS);
                poolLimas.awaitTermination(Long.MAX_VALUE, java.util.concurrent.TimeUnit.NANOSECONDS);
                poolPrisma.awaitTermination(Long.MAX_VALUE, java.util.concurrent.TimeUnit.NANOSECONDS);
                SwingUtilities.invokeLater(() -> {
                    pbPersegi.setValue(100);
                    pbLimas.setValue(100);
                    pbPrisma.setValue(100);
                    btnMulai.setEnabled(true);
                    areaStatus.append("=== Semua thread selesai (" + (jumlah * 3) + " task total) ===\n");
                });
            } catch (InterruptedException e) {
                System.out.println("Monitor error: " + e.getMessage());
            }
        });
        monitor.setDaemon(true);
        monitor.start();
    }

    private void tampilError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AplikasiBangunGeometri::new);
    }
}