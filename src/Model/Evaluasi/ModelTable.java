/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Evaluasi;

import java.util.List;
import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lab Informatika
 */
public class ModelTable extends AbstractTableModel{
    List <Evaluasi> daftarKaryawan;
    String[] kolom = {"Nama, Divisi, NilaiTarget, NilaiDisiplin. NilaiInovasi, NilaiAkhir, Status"};
    
    public ModelTable(List<Evaluasi> d) {
        this.daftarKaryawan = d;
    }
    
    @Override
    public int getRowCount() {
        return daftarKaryawan.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public Object getValueAt(int row, int col) {
        switch (col) {
            case 0: return daftarKaryawan.get(row).getNama();
            case 1: return daftarKaryawan.get(row).getDivisi();
            case 2: return daftarKaryawan.get(row).getNilaiTarget();
            case 3: return daftarKaryawan.get(row).getNilaiDisiplin();
            case 4: return daftarKaryawan.get(row).getNilaiInovasi();
            case 5: return daftarKaryawan.get(row).getNilaiAkhir();
            case 6: return daftarKaryawan.get(row).getStatus();
            default: return null;    
        }
    }
    
    public Integer getIdKaryawan(int row){
        return daftarKaryawan.get(row).getId();
    }
    
}
