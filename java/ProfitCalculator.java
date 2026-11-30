import java.io.*;
import java.math.*;
public class ProfitCalculator {
 public static void main(String[] args) throws IOException {
  BigDecimal revenue=BigDecimal.ZERO,cost=BigDecimal.ZERO;
  try(var reader=new BufferedReader(new InputStreamReader(System.in))){String line;while((line=reader.readLine())!=null){String[] p=line.split("\t");revenue=revenue.add(new BigDecimal(p[0]));cost=cost.add(new BigDecimal(p[1]));}}
  BigDecimal profit=revenue.subtract(cost),margin=revenue.signum()==0?BigDecimal.ZERO:profit.multiply(BigDecimal.valueOf(100)).divide(revenue,2,RoundingMode.HALF_UP);
  System.out.printf("{\"revenue\":%s,\"cost\":%s,\"profit\":%s,\"margin\":%s}%n",revenue.toPlainString(),cost.toPlainString(),profit.toPlainString(),margin.toPlainString());
 }
}
