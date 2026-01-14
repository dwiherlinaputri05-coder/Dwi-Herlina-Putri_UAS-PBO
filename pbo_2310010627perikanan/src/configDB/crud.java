package configDB;

import java.io.File;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 * @author LENOVO
 */
public class crud {

  
    public ResultSet getAllEkosistem() {
        
        try {
            String sql = "SELECT * FROM ekosistem"; // Ganti nama tabel jika salah
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            return ds;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return null;
        }
    }
    private String database = "perikanan";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost:3306/" + database;
    public Connection koneksiDB;
    public String var_nama, var_jenis, var_produksi, var_deskripsi = null;
    public boolean validasi = false;

    public crud() {
        try {
            Driver driverKoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverKoneksi);

            koneksiDB = DriverManager.getConnection(url, username, password);
            System.out.println("Koneksi Berhasil!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void loadData(JTable tabel, String sql) {
        try {
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            model.addColumn("ID Ikan");
            model.addColumn("Nama Ikan");
            model.addColumn("Jenis Ikan");
            model.addColumn("Produksi");
            model.addColumn("Deskripsi");

            model.getDataVector().clear();
            model.fireTableDataChanged();

            while (ds.next()) {
                Object[] baris = new Object[kolom];
                for (int j = 1; j <= kolom; j++) {
                    baris[j - 1] = ds.getObject(j);
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void simpanBudidayaPrepared(String idbudidaya, String jenisbudidaya, String lokasibudidaya, String hasil, String tahun) {
        try {
            String checkPrimary = "SELECT * FROM budidaya WHERE id_budidaya = ?";
            PreparedStatement checkData = koneksiDB.prepareStatement(checkPrimary);
            checkData.setString(1, idbudidaya);
            ResultSet res = checkData.executeQuery();

            if (res.next()) {
                String isi = "ID: " + res.getString("id_budidaya")
                        + "\nJenis Budidaya: " + res.getString("jenis_budidaya")
                        + "\nLokasi: " + res.getString("lokasi")
                        + "\nHasil: " + res.getString("hasil")
                        + "\nTahun: " + res.getString("tahun");
                JOptionPane.showMessageDialog(null, "ID Budidaya sudah terdaftar!\n" + isi);
                this.validasi = true;
            } else {
                String sql = "INSERT INTO budidaya(id_budidaya, jenis_budidaya, lokasi, hasil, tahun) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement perintah = koneksiDB.prepareStatement(sql);
                perintah.setString(1, idbudidaya);
                perintah.setString(2, jenisbudidaya);
                perintah.setString(3, lokasibudidaya);
                perintah.setString(4, hasil);
                perintah.setString(5, tahun);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Budidaya berhasil disimpan!");
                this.validasi = false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void simpanIkanPrepared(String id, String nama, String jenis, String produksi, String deskripsi) {
        try {
            String checkPrimary = "SELECT * FROM ikan WHERE id_ikan = ?";
            PreparedStatement checkData = koneksiDB.prepareStatement(checkPrimary);
            checkData.setString(1, id);
            ResultSet res = checkData.executeQuery();

            if (res.next()) {
                String isi = "\nNama ikan: " + res.getString("nama_ikan")
                        + "\nJenis: " + res.getString("jenis")
                        + "\nProduksi: " + res.getString("produksi")
                        + "\nDeskripsi: " + res.getString("deskripsi");

                JOptionPane.showMessageDialog(null, "ID Ikan sudah terdaftar!\n" + isi);

                this.validasi = true;
                this.var_nama = null;
                this.var_jenis = null;
                this.var_produksi = null;
                this.var_deskripsi = null;
            } else {
                String sql = "INSERT INTO ikan(id_ikan, nama, jenis, produksi, deskripsi) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement perintah = koneksiDB.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, nama);
                perintah.setString(3, jenis);
                perintah.setString(4, produksi);
                perintah.setString(5, deskripsi);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Ikan berhasil disimpan!");

                this.validasi = false;
                this.var_nama = null;
                this.var_jenis = null;
                this.var_produksi = null;
                this.var_deskripsi = null;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void ubahIkanPrepared(String id, String nama, String jenis, String produksi, String deskripsi) {
        try {
            String sqlUbah = "UPDATE ikan SET nama = ?, jenis = ?, produksi = ?, deskripsi = ? WHERE id_ikan = ?";

            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nama);
            ubah.setString(2, jenis);
            ubah.setString(3, produksi);
            ubah.setString(4, deskripsi);
            ubah.setString(5, id);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void hapusIkanPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM ikan WHERE id_ikan = ?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id);
            hapus.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void ubahBudidayaPrepared(String id, String jenis, String lokasi, String hasil, String tahun) {
        try {
            String sqlUbah = "UPDATE budidaya SET jenis_budidaya = ?, lokasi = ?, hasil = ?, tahun = ? WHERE id_budidaya = ?";

            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, jenis);
            ubah.setString(2, lokasi);
            ubah.setString(3, hasil);
            ubah.setString(4, tahun);
            ubah.setString(5, id);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data budidaya berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void hapusBudidayaPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM budidaya WHERE id_budidaya = ?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id);
            hapus.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data budidaya berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    
    public void simpanEkosistem(String jenis, String lokasi, String deskripsi) {
        
        String sql = "INSERT INTO ekosistem(jenis_ekosistem, lokasi, deskripsi) VALUES (?, ?, ?)";

        try (PreparedStatement perintah = koneksiDB.prepareStatement(sql)) {
            perintah.setString(1, jenis);
            perintah.setString(2, lokasi);
            perintah.setString(3, deskripsi);
            perintah.executeUpdate();

            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error simpan ekosistem: " + e.getMessage());
        }
    }

    
    public void deleteEkosistem(int id) {
        String sqlHapus = "DELEE FROM ekosistem WHERE id_ekosistem = ?";

        try (PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus)) {
            hapus.setInt(1, id); // 
            hapus.executeUpdate();

           
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error hapus ekosistem: " + e.getMessage());
        }
    }

    public void tampilikann(JTable tabelikann, String Cari) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void cetakLaporan(String fileLaporan, String sql){
    try {
        File laporan = new File(fileLaporan);
        JasperDesign designLaporan = JRXmlLoader.load(laporan);
        JRDesignQuery queryLaporan = new JRDesignQuery();
        queryLaporan.setText(sql);
        designLaporan.setQuery(queryLaporan);
        JasperReport objekLaporan = JasperCompileManager.compileReport(designLaporan);
        JasperPrint objekPrint = JasperFillManager.fillReport(objekLaporan, null, this.koneksiDB);
        JasperViewer.viewReport(objekPrint, false);
    } catch (Exception e) {
    }
}

    public void simpanTangkap(String id, String alat_tangkap, String armada, String jumlah_nelayan, String tahun) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void cetaklaporan(String srclaporanlaporanTangkapjrxml, String select__from_tangkap) {
         // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void simpanEkosistemPRT(String id, String nm, String sts, String tlp){
    try {
        String sql = "INSERT INTO ekosistem (id_ekosistem, jenis_ekosistem, lokasi, deskripsi) VALUE (?, ?, ?, ?)";
        String checkPrimary = "SELECT * FROM ekosistem WHERE id_ekosistem = '"+id+"'";
        Statement checkdata = koneksiDB.createStatement();
        ResultSet data = checkdata.executeQuery(checkPrimary);
        if (data.next()){
            String isi = "\nid : " + data.getString("id_ekosistem") + 
                    "\njenis : " + data.getString("jenis_ekosistem") + 
                    "\nlokasi : " + data.getString("lokasi")+
                    "\ndeskripsi : " + data.getString("deskripsi") ;
            JOptionPane.showMessageDialog(null, "id ekosistem sudah terdaftar" + isi);
            
            this.validasi = true;
            this.var_produksi = data.getString("produksi");
            this.var_jenis = data.getString("jenis");
            this.var_deskripsi = data.getString("deskripsi");
            
        } else {
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setString(1, id);
            perintah.setString(2, nm);
            perintah.setString(3, sts);
            perintah.setString(4, tlp);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "BERHASIL DISIMPAN");
            
            this.validasi = false;
            this.var_produksi = null;
            this.var_jenis = null;
            this.var_deskripsi = null;
        }
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
//          System.err.print(e.getMessage());
    }
}

    public ResultSet getAllTangkap() {
        try {
        String sql = "SELECT * FROM tangkap";
        Statement st = koneksiDB.createStatement();
        return st.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
        return null;
    } 
    // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void tampilTangkap(JTable tabel) {
    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Alat Tangkap");
    model.addColumn("Armada");
    model.addColumn("Jumlah Nelayan");
    model.addColumn("Tahun");

    try {
        ResultSet rs = getAllTangkap();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id_tangkap"),
                rs.getString("alat_tangkap"),
                rs.getString("armada"),
                rs.getInt("jumlah_nelayan"),
                rs.getString("tahun")
            });
        }

        tabel.setModel(model);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}

} 
