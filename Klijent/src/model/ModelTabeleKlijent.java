/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author milic
 */
public class ModelTabeleKlijent extends AbstractTableModel {

    private Map<String, List<String>> recnik;
    private String[] kolone = {"Rec na eng.", "Prevod/i na srpski"};
    private List<String> engReci;

    public List<String> getEngReci() {
        return engReci;
    }

    public void setEngReci(List<String> engReci) {
        this.engReci = engReci;
    }
    
    

    public ModelTabeleKlijent(Map<String, List<String>> recnik) {
        this.recnik = recnik;
        engReci = new ArrayList<>(recnik.keySet());
    }

    @Override
    public int getRowCount() {
        return recnik.size();
        // return engReci.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        String eng = engReci.get(rowIndex);
        List<String> prevodi = recnik.get(eng);
        switch (columnIndex) {
            case 0:
                return eng;
            case 1:
                return String.join(";", prevodi);
            default:
                return "NA";
        }

    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

}
