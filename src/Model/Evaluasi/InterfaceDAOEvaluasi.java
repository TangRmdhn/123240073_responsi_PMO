/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Evaluasi;

import java.util.List;

/**
 *
 * @author Lab Informatika
 */


public interface InterfaceDAOEvaluasi {
    void insert(Evaluasi eval);
    void update(Evaluasi eval);
    void delete(int id);
    List<Evaluasi> getAll();
}
