import java.time.DayOfWeek;
import java.time.LocalDate;

public class HitungHariForm extends javax.swing.JFrame {

    public HitungHariForm() {
        initComponents();
        setTitle("Aplikasi Perhitungan Hari");
        setLocationRelativeTo(null);

        // Hapus item default
        cmbBulan.removeAllItems();

        // Tambahkan daftar bulan
        String[] bulan = {
            "Januari", "Februari", "Maret", "April", "Mei", "Juni",
            "Juli", "Agustus", "September", "Oktober", "November", "Desember"
        };
        for (String b : bulan) {
            cmbBulan.addItem(b);
        }

        // Tahun default
        spinTahun.setValue(2025);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblBulan = new javax.swing.JLabel();
        cmbBulan = new javax.swing.JComboBox<>();
        lblTahun = new javax.swing.JLabel();
        spinTahun = new javax.swing.JSpinner();
        btnHitung = new javax.swing.JButton();
        lblHasil = new javax.swing.JLabel();
        lblHariPertama = new javax.swing.JLabel();
        lblHariTerakhir = new javax.swing.JLabel();
        lblKalender = new javax.swing.JLabel();
        kalender = new com.toedter.calendar.JCalendar();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(240, 248, 255));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblJudul.setText("Aplikasi Perhitungan Hari");

        lblBulan.setText("Pilih Bulan:");

        cmbBulan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbBulan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbBulanActionPerformed(evt);
            }
        });

        lblTahun.setText("Masukkan Tahun:");

        btnHitung.setBackground(new java.awt.Color(70, 130, 180));
        btnHitung.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHitung.setForeground(new java.awt.Color(255, 255, 255));
        btnHitung.setText("Hitung Jumlah Hari");
        btnHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHitungActionPerformed(evt);
            }
        });

        lblHasil.setText("Jumlah hari: -");

        lblHariPertama.setText("Hari pertama: -");

        lblHariTerakhir.setText("Hari terakhir: -");

        lblKalender.setText("Kalender:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(kalender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnHitung)
                            .addComponent(lblHasil)
                            .addComponent(lblHariPertama)
                            .addComponent(lblHariTerakhir)
                            .addComponent(lblKalender)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblBulan)
                                    .addComponent(lblTahun))
                                .addGap(86, 86, 86)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmbBulan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(spinTahun)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(212, 212, 212)
                        .addComponent(lblJudul)))
                .addContainerGap(235, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBulan)
                    .addComponent(cmbBulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTahun)
                    .addComponent(spinTahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnHitung)
                .addGap(48, 48, 48)
                .addComponent(lblHasil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblHariPertama)
                .addGap(9, 9, 9)
                .addComponent(lblHariTerakhir)
                .addGap(34, 34, 34)
                .addComponent(lblKalender)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(kalender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
  
    private void cmbBulanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbBulanActionPerformed
        updateKalender();
    }//GEN-LAST:event_cmbBulanActionPerformed

    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHitungActionPerformed
        int bulan = cmbBulan.getSelectedIndex() + 1;
        int tahun = (int) spinTahun.getValue();

        LocalDate tanggal = LocalDate.of(tahun, bulan, 1);
        int jumlahHari = tanggal.lengthOfMonth();
        DayOfWeek hariPertama = tanggal.getDayOfWeek();
        DayOfWeek hariTerakhir = tanggal.withDayOfMonth(jumlahHari).getDayOfWeek();

        lblHasil.setText("Jumlah hari: " + jumlahHari);
        lblHariPertama.setText("Hari pertama: " + hariPertama);
        lblHariTerakhir.setText("Hari terakhir: " + hariTerakhir);
    }//GEN-LAST:event_btnHitungActionPerformed
                                        
    private void spinTahunStateChanged(javax.swing.event.ChangeEvent evt) {                                        
        updateKalender();
    }                                       

    private void updateKalender() {
    int bulan = cmbBulan.getSelectedIndex(); // 0 = Januari
    int tahun = (int) spinTahun.getValue();

    java.util.Calendar cal = kalender.getCalendar();
    cal.set(java.util.Calendar.YEAR, tahun);
    cal.set(java.util.Calendar.MONTH, bulan);
    cal.set(java.util.Calendar.DAY_OF_MONTH, 1);
    kalender.setCalendar(cal);
}
    
    public static void main(String args[]) {
        try {
            javax.swing.UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            System.out.println("Look and Feel tidak tersedia, menggunakan default.");
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HitungHariForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHitung;
    private javax.swing.JComboBox<String> cmbBulan;
    private com.toedter.calendar.JCalendar kalender;
    private javax.swing.JLabel lblBulan;
    private javax.swing.JLabel lblHariPertama;
    private javax.swing.JLabel lblHariTerakhir;
    private javax.swing.JLabel lblHasil;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKalender;
    private javax.swing.JLabel lblTahun;
    private javax.swing.JSpinner spinTahun;
    // End of variables declaration//GEN-END:variables
}
