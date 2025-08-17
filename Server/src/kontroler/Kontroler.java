/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import forme.ServerskaForma;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import model.User;

/**
 *
 * @author milic
 */
public class Kontroler {

    private ServerskaForma sf;
    private static Kontroler instance;
    private List<User> users = new ArrayList<>();
    private Map<String, List<String>> recnik;

    public static Kontroler getInstance() {
        if (instance == null) {
            instance = new Kontroler();
        }
        return instance;
    }

    private Kontroler() {
        recnik = new HashMap<>();
        recnik.put("code", Arrays.asList("kod", "sifra", "kodirati"));
        List<String> l1 = new ArrayList<>();
        l1.add("lista");
        l1.add("spisak");
        l1.add("popis");
        recnik.put("list", l1);
        List<String> l2 = new ArrayList<>();
        l2.add("moj");
        l2.add("moja");
        l2.add("moje");
        l2.add("moji");
        l2.add("moje");
        l2.add("rudnik");
        recnik.put("mine", l2);

        User u1 = new User("user1", "user1", "user1@gmail.com", "user1", "-");
        User u2 = new User("user2", "user2", "user2@gmail.com", "user2", "-");
        User u3 = new User("user3", "user3", "user3@gmail.com", "user3", "-");
        users.add(u1);
        users.add(u2);
        users.add(u3);

    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public User login(User uzalogin) {
        for (User u : users) {
            if (u.equals(uzalogin)) {
                LocalDateTime sad = LocalDateTime.now();
                u.setStatus("prijavljen" + " " + sad);
                return u;
            }
        }
        return null;
    }

    public ServerskaForma getSf() {
        return sf;
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }

    public String logout(User user) {
        for (User u : users) {
            if (u.equals(user)) {
                LocalDateTime sad = LocalDateTime.now();
                u.setStatus("odjavljen" + " " + sad);
                return "USPEH";
            }
        }
        return "ERROR";
    }

    public Map<String, List<String>> ucitajRecnik() {
        return recnik;
    }

    public String pretraga(String parametar) {
        List<String> prevodi = recnik.get(parametar);
        if (prevodi != null) {
            return String.join(";", prevodi);
        } else {
            return "ERR! Ne postoji ta rec!";
        }
    }

    public String dodaj(Map<String, List<String>> unos) {
        try {
            recnik.putAll(unos);
            return "USPEH!";
        } catch (Exception e) {
            return "ERR";
        }
    }

    public String obrisi(String recZaBrisanje) {
        if(recnik.containsKey(recZaBrisanje)){
            recnik.remove(recZaBrisanje);
            return "USPEH";
        }else{
            return "ERR";
        }        
    }

}
