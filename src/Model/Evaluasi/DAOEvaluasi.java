/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Evaluasi;
import Model.Connector;
import java.sql.*;

import com.mysql.cj.PreparedQuery;
import com.mysql.cj.jdbc.PreparedStatementWrapper;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class DAOEvaluasi implements InterfaceDAOEvaluasi {

    @Override
    public void insert(Evaluasi eval) {
        try {
            String q = "INSERT INTO evaluasi (nama,divisi,nilai_target,nilai_disiplin,nilai_inovasi,nilai_akhir,status)" + "VALUES (?,?,?,?,?,?,?)";
            PreparedStatement ps = Connector.connect().prepareStatement(q);
            ps.setString(1, eval.getNama());
            ps.setString(2, eval.getDivisi());
            ps.setDouble(3, eval.getNilaiTarget());
            ps.setDouble(4, eval.getNilaiDisiplin());
            ps.setDouble(5, eval.getNilaiInovasi());
            ps.setDouble(6, eval.getNilaiAkhir());
            ps.setString(6, eval.getStatus());
        } catch (Exception e) {
        }
    }

    @Override
    public void update(Evaluasi eval) {
                try {
            String q = "UPDATE evaluasi SET nama=?,divisi=?,nilai_target=?,nilai_disiplin=?,nilai_inovasi=?,nilai_akhir=?,status=?" + "WHERE id=?";
            PreparedStatement ps = Connector.connect().prepareStatement(q);
            ps.setString(1, eval.getNama());
            ps.setString(2, eval.getDivisi());
            ps.setDouble(3, eval.getNilaiTarget());
            ps.setDouble(4, eval.getNilaiDisiplin());
            ps.setDouble(5, eval.getNilaiInovasi());
            ps.setDouble(6, eval.getNilaiAkhir());
            ps.setString(6, eval.getStatus());
        } catch (Exception e) {
        }
    }

    @Override
    public void delete(int id) {
        try {
            String q = "DELETE FROM evaluasi" + "WHERE id=?";
            PreparedStatement ps = Connector.connect().prepareStatement(q);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
        }
    }

    @Override
    public List<Evaluasi> getAll() {
        List<Evaluasi> list = new ArrayList<>();
        try {
            Statement st = Connector.connect().createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM evaluasi");
            while (rs.next()) {
                Evaluasi ev = new Evaluasi();
                ev.setId(rs.getInt("id"));
                ev.setNama(rs.getString("nama"));
                ev.setDivisi(rs.getString("divisi"));
                ev.setNilaiTarget(rs.getDouble("nilai_target"));
                ev.setNilaiDisiplin(rs.getDouble("nilai_disiplin"));
                ev.setNilaiInovasi(rs.getDouble("nilai_inovasi"));
                ev.setNilaiAkhir(rs.getDouble("nilai_akhir"));
                ev.setStatus(rs.getString("status"));
                list.add(ev);
            }
            st.close();
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
        return list;
    }
    
}
