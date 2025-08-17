/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import kontroler.Kontroler;
import model.User;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;
import operacije.Operacije;

/**
 *
 * @author milic
 */
public class ObradaKlijentskihZahteva extends Thread {

    private Socket s;

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {

        while (true) {

            KlijentskiZahtev kz = primiZahtev();
            ServerskiOdgovor so = new ServerskiOdgovor();

            switch (kz.getOperacija()) {
                case Operacije.LOGIN:
                    User ulogovani = Kontroler.getInstance().login((User) kz.getParametar());
                    so.setOdgovor(ulogovani);
                    break;
                case Operacije.LOGOUT:
                    String poruka = Kontroler.getInstance().logout((User) kz.getParametar());
                    so.setOdgovor(poruka);
                    break;
                case Operacije.UCITAJ_RECNIK:
                    Map<String, List<String>> recnik = Kontroler.getInstance().ucitajRecnik();
                    so.setOdgovor(recnik);
                    break;
                case Operacije.PRETRAGA:
                    String prevodi = Kontroler.getInstance().pretraga((String) kz.getParametar());
                    so.setOdgovor(prevodi);
                    break;
                case Operacije.DODAJ:
                    String status = Kontroler.getInstance().dodaj((Map<String, List<String>>) kz.getParametar());
                    so.setOdgovor(status);
                    break;
                case Operacije.OBRISI:
                    String odgovor = Kontroler.getInstance().obrisi((String) kz.getParametar());
                    so.setOdgovor(odgovor);
                    break;
                default:
                    System.out.println("DEFAULT OPERACIJA!");
            }
            posaljiOdgovor(so);

        }

    }

    private KlijentskiZahtev primiZahtev() {
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            return (KlijentskiZahtev) ois.readObject();

        } catch (IOException | ClassNotFoundException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    private void posaljiOdgovor(ServerskiOdgovor so) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();

        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }

}
