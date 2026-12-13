/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import BankAccount;
/*    */ import MaxBalance;
/*    */ import MaxWithdraw;
/*    */ 
/*    */ public class SavingsAccount extends BankAccount {
/*  8 */   float rate = 0.05F; private static final long serialVersionUID = 1L;
/*    */   double maxWithLimit;
/*    */   
/*    */   public SavingsAccount(String name, double balance, double maxWithLimit) {
/* 12 */     super(name, balance, 2000.0D);
/* 13 */     this.maxWithLimit = maxWithLimit;
/*    */   }
/*    */ 
/*    */   
/*    */   public double getNetBalance() {
/* 18 */     double NetBalance = getbalance() + getbalance() * this.rate;
/* 19 */     return NetBalance;
/*    */   }
/*    */ 
/*    */   
/*    */   public void withdraw(double amount) throws MaxWithdraw, MaxBalance {
/* 24 */     if (amount < this.maxWithLimit) {
/*    */       
/* 26 */       super.withdraw(amount);
/*    */     
/*    */     }
/*    */     else {
/*    */       
/* 31 */       throw new MaxWithdraw("Maximum Withdraw Limit Exceed");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\SavingsAccount.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */