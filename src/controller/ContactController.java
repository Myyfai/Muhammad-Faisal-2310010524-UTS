package controller;

import java.util.ArrayList;
import model.Contact;

//Controller untuk mengatur data
//ArrayList untuk penyimpanan Sementara

public class ContactController {
    private ArrayList<Contact> listKontak = new ArrayList<>();

    public void tambahKontak(Contact c) {
        listKontak.add(c);
    }
    
     public void updateKontak(int index, Contact c) {
        if(index >= 0 && index < listKontak.size()) {
            listKontak.set(index, c);
        }
    }

    public void hapusKontak(int index) {
        if(index >= 0 && index < listKontak.size()) {
            listKontak.remove(index);
        }
    }

    public ArrayList<Contact> getAllKontak() {
        return listKontak;
    }
    
    public java.util.List<Contact> getKontakList() {
        return listKontak;
    }
}
