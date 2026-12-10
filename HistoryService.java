import java.util.Arrays;
import java.util.List;

public class HistoryService {
	public List<String> getTransactions ( String accId ) {
		return Arrays.asList ( "Deposited : +$1000.00", "Transfer to ACC303: -$205" );
	}
}
