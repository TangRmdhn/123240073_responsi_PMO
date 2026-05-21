/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Evaluasi.*;
import View.Karyawan.ViewData;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class Controller {
    ViewData viewData;
    InterfaceDAOEvaluasi daoEval;
    List<Evaluasi> daftarEval;
    
    public Controller(ViewData viewData){
        this.viewData = viewData;
        this.daoEval = new DAOEvaluasi();
    }
    
    public void ShowAllKaryawan(){
        daftarEval = daoEval.getAll();
        ModelTable tbl = new ModelTable(daftarEval);
        viewData.getTableKaryawan().setModel(tbl);
    }
    
    public void insertKaryawan(){
        try {
            if("".equals(viewData.getInputNama()) || "".equals(viewData.getInputDivisi()) || "".equals(viewData.getInputTarget()) || "".equals(viewData.getInputDisipin()) || "".equals(viewData.getInputInovasi()))
                        throw new Exception("Tidak Boleh Kosong");
            
            double target = Double.parseDouble(viewData.getInputTarget());
            double disiplin = Double.parseDouble(viewData.getInputDisipin());
            double inovasi = Double.parseDouble(viewData.getInputInovasi());
            
            double akhir = (target/2) + (disiplin * 3 / 10) + (inovasi *2 / 10);

            Evaluasi ev = new Evaluasi();
            ev.setNama(viewData.getInputNama());
            ev.setDivisi((String) viewData.getInputDivisi());
            ev.setNilaiTarget(target);
            ev.setNilaiDisiplin(disiplin);
            ev.setNilaiInovasi(inovasi);
            ev.setNilaiAkhir(akhir);
            ev.setDivisi("PROMOSI");
            
            daoEval.insert(ev);
            ShowAllKaryawan();
            
                    
        } catch (Exception e) {
        }
    }
}


