package lab2.contacts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Student {
    private List<Contact> contactList;
    private String firstName;
    private String lastName;
    private String city;
    private int age;
    private long index;

    public Student(String firstName, String lastName, String city, int age, long index) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
        this.age = age;
        this.index = index;
        this.contactList=new ArrayList<>();
    }
    public void addEmailContact(String date,String email){
        contactList.add(new EmailContact(date,email));
    }
    public void addPhoneContact(String date,String phone){
        contactList.add(new PhoneContact(date,phone));
    }

    public List<Contact> getEmailContacts(){
        List<Contact> emailContacts=new ArrayList<>();
        for(Contact c:contactList){
            if(c.getType().equals("Email")){
                emailContacts.add(c);
            }
        }
        return emailContacts;
    }

    public List<Contact> getPhoneContacts(){
        List<Contact> phoneContacts=new ArrayList<>();
        for(Contact c:contactList){
            if(c.getType().equals("Phone")){
                phoneContacts.add(c);
            }
        }
        return phoneContacts;
    }


   /* public Contact[] getEmailContacts() {
        Contact[] nova;
        int i = 0;
        //goleminata ja odreduva
        for (Contact c : contactList) {
            if (c.getType().equals("Email")) {
                i++;
            }
        }
        //predava elementi
        nova = new Contact[i];
        i = 0;
        for (Contact c : contactList) {
            if (c.getType().equals("Email")) {
                nova[i] = c;
                i++;
            }
        }
        return nova;

    }
    public Contact[] getPhoneContacts() {
        Contact[] nova;
        int i = 0;
        for (Contact c : contactList) {
            if (c.getType().equals("Phone")) {
                i++;
            }
        }
        nova = new Contact[i];
        i = 0;
        for (Contact c : contactList) {
            if (c.getType().equals("Phone")) {
                nova[i] = c;
                i++;
            }
        }
        return nova;
    }

    */

    public String getCity() {
        return city;
    }
    public String getFullName(){
        return firstName+" "+lastName;
    }

    public long getIndex() {
        return index;
    }
    public Contact getLatestContact(){
        Contact contact=contactList.stream().max((c1,c2)->c1.isNewerThan(c2) ?1 : -1)
                .orElse(null);
        return contact;
    }

    public List<Contact> getContactList() {
        return contactList;
    }

    @Override
    public String toString() {
        return "{\"ime\":\""+firstName+"\", \"prezime\":\""+lastName+"\", \"vozrast\":"+age+", \"grad\":\""+city+"\", \"indeks\":"+index+", \"telefonskiKontakti\":"+ getPhoneContacts().toString()+", \"emailKontakti\":"+getEmailContacts().toString()+"}";
    }
}
