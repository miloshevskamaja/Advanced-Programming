package lab2.contacts;

public class PhoneContact extends Contact{
    private String phone;
    private Operator operator;

    public PhoneContact(String date,String phone){
        super(date);
        this.phone=phone;
        this.operator=getOperator();
    }

    public Operator getOperator(){
        String[] parts=phone.split("/");
        if(parts[0].equals("070") ||parts[0].equals("071") ||parts[0].equals("072")){
            operator=Operator.TMOBILE;
        }
        else if(parts[0].equals("075")||parts[0].equals("076")){
            operator=Operator.ONE;
        }else{
            operator=Operator.VIP;
        }
        return operator;
    }
    @Override
    public String getType() {
        return "Phone";
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "\"" + phone+ "\"";
    }
}
