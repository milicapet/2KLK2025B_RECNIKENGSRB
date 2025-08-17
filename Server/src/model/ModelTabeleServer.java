/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import kontroler.Kontroler;

/**
 *
 * @author milic
 */
public class ModelTabeleServer extends AbstractTableModel{
    List<User> users;
    String[] kolone = {"ime","prezime","mail","status"};

    public ModelTabeleServer(List<User> users) {
        this.users=users;
    }
    
    

    @Override
    public int getRowCount() {
        return users.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        User red = users.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return red.getIme();
            case 1:
                return red.getPrezime();
            case 2:
                return red.getEmail();
            case 3:
                return red.getStatus();
            default: return "NA";
        }        
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
    
}
