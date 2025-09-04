package Lab2_2.zad3;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

abstract class Contact {
    String date;

    public Contact(String date) {
        this.date = date;
    }

    public boolean isNewerThan(Contact c) {
        return date.compareTo(c.date) > 0;
    }

    public abstract String getType();
}

class EmailContact extends Contact {

    String email;

    public EmailContact(String date, String email) {
        super(date);
        this.email = email;
    }

    @Override
    public String getType() {
        return "Email";
    }

    @Override
    public String toString() {
        return "\"" + email + "\"";
    }

    public String getEmail() {
        return email;
    }
}

enum Operator {
    VIP, ONE, TMOBILE
}

class PhoneContact extends Contact {
    String phone;
    Operator operator;

    public PhoneContact(String date, String phone) {
        super(date);
        this.phone = phone;
    }

    @Override
    public String getType() {
        return "Phone";
    }

    public String getPhone() {
        return phone;
    }

    public Operator getOperator() {
        String[] niza = phone.split("/");
        String broj = niza[0];
        if (broj.equals("070") || broj.equals("071") || broj.equals("072"))
            operator = Operator.TMOBILE;
        else if (broj.equals("075") || broj.equals("076"))
            operator = Operator.ONE;
        else operator = Operator.VIP;
        return operator;
    }

    @Override
    public String toString() {
        return "\"" + phone + "\"";
    }
}

class Student {
    Contact[] contacts;
    String firstName;
    String lastName;
    String city;
    int age;
    long index;

    public Student(String firstName, String lastName, String city, int age, long index) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
        this.age = age;
        this.index = index;
        this.contacts = new Contact[0];
    }

    public void addEmailContact(String date, String email) {
        contacts = Arrays.copyOf(contacts, contacts.length + 1);
        contacts[contacts.length - 1] = new EmailContact(date, email);
    }

    public void addPhoneContact(String date, String phone) {
        contacts = Arrays.copyOf(contacts, contacts.length + 1);
        contacts[contacts.length - 1] = new PhoneContact(date, phone);
    }

    public Contact[] getEmailContacts() {
        Contact[] nova = new Contact[0];
        for (Contact c : contacts) {
            if (c.getType().equals("Email")) {
                nova = Arrays.copyOf(nova, nova.length + 1);
                nova[nova.length - 1] = c;
            }
        }
        return nova;
    }

    public Contact[] getPhoneContacts() {
        Contact[] nova = new Contact[0];
        for (Contact c : contacts) {
            if (c.getType().equals("Phone")) {
                nova = Arrays.copyOf(nova, nova.length + 1);
                nova[nova.length - 1] = c;
            }
        }
        return nova;
    }

    public String getCity() {
        return city;
    }

    public long getIndex() {
        return index;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int numOfContacts(){
        return contacts.length;
    }

    public Contact getLatestContact() {
        Contact latest = contacts[0];
        for (Contact c : contacts)
            if (c.isNewerThan(latest))
                latest = c;

        return latest;
    }

    // {"ime":"Petar", "prezime":"Jovanov", "vozrast":25, "grad":"Bitola", "indeks":17996023, "telefonskiKontakti":["076/329-291", "071/015-129"], "emailKontakti":["gfdqphpeqcgioxk@gmail.com", "qubhmlupjjn@finki.ukim.mk", "tqflgvnlneil@gmail.com", "dkedtqdoy@gmail.com"]}
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("{\"ime\":\"%s\", \"prezime\":\"%s\", \"vozrast\":%d, \"grad\":\"%s\", \"indeks\":%d, \"telefonskiKontakti\":", firstName, lastName, age, city, index));
        Contact[] contacts1=getPhoneContacts();
        sb.append("[");
        for(int i=0;i<contacts1.length;i++){
            sb.append(contacts1[i].toString());
            if(i<contacts1.length-1)
                sb.append(", ");
        }
        sb.append("]");

        sb.append(", \"emailKontakti\":");
        sb.append("[");
        Contact[] contacts2=getEmailContacts();
        for(int i=0;i<contacts2.length;i++){
            sb.append(contacts2[i].toString());
            if(i<contacts2.length-1)
                sb.append(", ");
        }
        sb.append("]");
        sb.append("}");
        return sb.toString();
    }


}

class Faculty {
    String name;
    Student[] students;

    public Faculty(String name, Student[] students) {
        this.name = name;
        this.students = students;
    }
    public int countStudentsFromCity(String cityName){
        return (int) Arrays.stream(students).filter(s->s.getCity().equals(cityName)).count();
    }
    public Student getStudent(long index){
        return Arrays.stream(students).filter(s->s.getIndex()==index).findFirst().get();
    }
    public double getAverageNumberOfContacts(){
        return Arrays.stream(students).mapToDouble(i->i.numOfContacts()).average().getAsDouble();
    }
    public Student getStudentWithMostContacts(){
        return Arrays.stream(students).max(Comparator.comparingInt((Student s)->s.numOfContacts()).thenComparingLong(s->s.getIndex())).get();
    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append(String.format("{\"fakultet\":\"%s\", \"studenti\":[",name));
        for(int i=0;i<students.length;i++){
            sb.append(students[i].toString());
            if(i<students.length-1)
                sb.append(", ");
        }
        sb.append("]");
        sb.append("}");
        return sb.toString();
    }
}


public class ContactsTester {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int tests = scanner.nextInt();
        Faculty faculty = null;

        int rvalue = 0;
        long rindex = -1;

        DecimalFormat df = new DecimalFormat("0.00");

        for (int t = 0; t < tests; t++) {

            rvalue++;
            String operation = scanner.next();

            switch (operation) {
                case "CREATE_FACULTY": {
                    String name = scanner.nextLine().trim();
                    int N = scanner.nextInt();

                    Student[] students = new Student[N];

                    for (int i = 0; i < N; i++) {
                        rvalue++;

                        String firstName = scanner.next();
                        String lastName = scanner.next();
                        String city = scanner.next();
                        int age = scanner.nextInt();
                        long index = scanner.nextLong();

                        if ((rindex == -1) || (rvalue % 13 == 0))
                            rindex = index;

                        Student student = new Student(firstName, lastName, city,
                                age, index);
                        students[i] = student;
                    }

                    faculty = new Faculty(name, students);
                    break;
                }

                case "ADD_EMAIL_CONTACT": {
                    long index = scanner.nextInt();
                    String date = scanner.next();
                    String email = scanner.next();

                    rvalue++;

                    if ((rindex == -1) || (rvalue % 3 == 0))
                        rindex = index;

                    faculty.getStudent(index).addEmailContact(date, email);
                    break;
                }

                case "ADD_PHONE_CONTACT": {
                    long index = scanner.nextInt();
                    String date = scanner.next();
                    String phone = scanner.next();

                    rvalue++;

                    if ((rindex == -1) || (rvalue % 3 == 0))
                        rindex = index;

                    faculty.getStudent(index).addPhoneContact(date, phone);
                    break;
                }

                case "CHECK_SIMPLE": {
                    System.out.println("Average number of contacts: "
                            + df.format(faculty.getAverageNumberOfContacts()));

                    rvalue++;

                    String city = faculty.getStudent(rindex).getCity();
                    System.out.println("Number of students from " + city + ": "
                            + faculty.countStudentsFromCity(city));

                    break;
                }

                case "CHECK_DATES": {

                    rvalue++;

                    System.out.print("Latest contact: ");
                    Contact latestContact = faculty.getStudent(rindex)
                            .getLatestContact();
                    if (latestContact.getType().equals("Email"))
                        System.out.println(((EmailContact) latestContact)
                                .getEmail());
                    if (latestContact.getType().equals("Phone"))
                        System.out.println(((PhoneContact) latestContact)
                                .getPhone()
                                + " ("
                                + ((PhoneContact) latestContact).getOperator()
                                .toString() + ")");

                    if (faculty.getStudent(rindex).getEmailContacts().length > 0
                            && faculty.getStudent(rindex).getPhoneContacts().length > 0) {
                        System.out.print("Number of email and phone contacts: ");
                        System.out
                                .println(faculty.getStudent(rindex)
                                        .getEmailContacts().length
                                        + " "
                                        + faculty.getStudent(rindex)
                                        .getPhoneContacts().length);

                        System.out.print("Comparing dates: ");
                        int posEmail = rvalue
                                % faculty.getStudent(rindex).getEmailContacts().length;
                        int posPhone = rvalue
                                % faculty.getStudent(rindex).getPhoneContacts().length;

                        System.out.println(faculty.getStudent(rindex)
                                .getEmailContacts()[posEmail].isNewerThan(faculty
                                .getStudent(rindex).getPhoneContacts()[posPhone]));
                    }

                    break;
                }

                case "PRINT_FACULTY_METHODS": {
                    System.out.println("Faculty: " + faculty.toString());
                    System.out.println("Student with most contacts: "
                            + faculty.getStudentWithMostContacts().toString());
                    break;
                }

            }

        }

        scanner.close();
    }
}
