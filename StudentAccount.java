/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import SavingsAccount;
/*    */ 
/*    */ public class StudentAccount extends SavingsAccount {
/*    */   private static final long serialVersionUID = 1L;
/*    */   String institutionName;
/*    */   
/*    */   public StudentAccount(String name, double balance, String institutionName) {
/* 10 */     super(name, balance, 20000.0D);
/* 11 */     this.min_balance = 100.0D;
/* 12 */     this.institutionName = institutionName;
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\StudentAccount.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */