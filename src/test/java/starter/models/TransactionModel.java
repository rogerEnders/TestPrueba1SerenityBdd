package starter.models;

public class TransactionModel {


   private String trans_DATE ;
    private  String trans_AMOUNT;

    public String getTrans_DESCRIPTION() {
        return trans_DESCRIPTION;
    }

    public void setTrans_DESCRIPTION(String trans_DESCRIPTION) {
        this.trans_DESCRIPTION = trans_DESCRIPTION;
    }

    public String getTrans_AMOUNT() {
        return trans_AMOUNT;
    }

    public void setTrans_AMOUNT(String trans_AMOUNT) {
        this.trans_AMOUNT = trans_AMOUNT;
    }

    public String getTrans_DATE() {
        return trans_DATE;
    }

    public void setTrans_DATE(String trans_DATE) {
        this.trans_DATE = trans_DATE;
    }

    private  String trans_DESCRIPTION;


}
