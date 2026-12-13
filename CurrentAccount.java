/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import BankAccount;
/*    */ 
/*    */ public class CurrentAccount
/*    */   extends BankAccount {
/*    */   private static final long serialVersionUID = 1L;
/*    */   String tradeLicenseNumber;
/*    */   
/*    */   public CurrentAccount(String name, double balance, String tradeLicenseNumber) {
/* 11 */     super(name, balance, 5000.0D);
/* 12 */     this.tradeLicenseNumber = tradeLicenseNumber;
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\CurrentAccount.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */