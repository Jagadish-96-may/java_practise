import java.io.* ; 
class BankSystem{
public void  readCustomerData(String path) 
throws FileNotFoundException{
File file = new File(path) ; 
if (!file.exists()) { 
throw new FileNotFoundException("customer data file not found" ) ;} 
System.out.println("REading customer data... " ) ; }} 

public class ThrowsEx{ 
public static void main( String[] args) { 
BankSystem bank = new BankSystem() ; 
try { 
bank.readCustomerData("customer.txt");}
catch(FileNotFoundException e) { 
System.out.print("Error : " + e.getMessage()); }}}
