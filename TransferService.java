public class TransferService {
public String transferFunds(String fromAcc, String toAcc, double amount) {
if (amount<=0) {
return "Invalid transfer amount";

}
return "Transferred $ "+ amount + " from "+ fromAcc+ " To " + toAcc;
}
}
