package starter.util;

import io.cucumber.datatable.DataTable;
import starter.models.LoginModel;
import starter.models.TransactionModel;

import java.util.List;

public class GetInfoFromTable {


    public static LoginModel getLoginCredentials(DataTable userLogin){
// lista de listas para sacar las filas de los datos de los feature
        List<List<String>> rows = userLogin.asLists(String.class);
        String userName ="";
        String Password="";
        for(List<String> columns :rows){
            userName = columns.get(0);
            Password = columns.get(1);


        }


     LoginModel logito = new LoginModel();
        logito.setUsername(userName);

        logito.setPassword(Password);

        return  logito;
    }




    public static TransactionModel getTransactionDate(DataTable transactionInfo){

        // lista de listas para sacar las filas de los datos de los feature
        List<List<String>> rows = transactionInfo.asLists(String.class);

        String trans_DATE ="";
        String trans_AMOUNT="";
        String trans_DESCRIPTION="";

        for(List<String> columns :rows){
            trans_DATE = columns.get(0);
            trans_AMOUNT = columns.get(1);
            trans_DESCRIPTION= columns.get(2);

        }


        TransactionModel modelitoTrans = new TransactionModel();
        modelitoTrans.setTrans_DATE(trans_DATE);
        modelitoTrans.setTrans_AMOUNT(trans_AMOUNT);
        modelitoTrans.setTrans_DESCRIPTION(trans_DESCRIPTION);


        return  modelitoTrans;
    }


}
