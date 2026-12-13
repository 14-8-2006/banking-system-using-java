/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import MaxBalance;
/*    */ import MaxWithdraw;
/*    */ import java.io.Serializable;
/*    */ 
/*    */ public class BankAccount
/*    */   implements Serializable {
/*    */   private static final long serialVersionUID = 1L;
/*    */   String name;
/*    */   private double balance;
/*    */   double min_balance;
/*    */   String acc_num;
/*    */   
/*    */   public BankAccount(String name, double balance, double min_balance) {
/* 16 */     this.name = name;
/* 17 */     this.balance = balance;
/* 18 */     this.min_balance = min_balance;
/* 19 */     this.acc_num = (new StringBuilder(String.valueOf(10000 + (int)(Math.random() * 89999.0D)))).toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public void deposit(double amount) {
/* 24 */     this.balance += amount;
/*    */   }
/*    */ 
/*    */   
/*    */   public void withdraw(double amount) throws MaxWithdraw, MaxBalance {
/* 29 */     if (this.balance - amount >= this.min_balance && amount < this.balance) {
/*    */       
/* 31 */       this.balance -= amount;
/*    */     
/*    */     }
/*    */     else {
/*    */ 
/*    */       
/* 37 */       throw new MaxBalance("Insufficient Balance");
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public double getbalance() {
/* 43 */     return this.balance;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 48 */     return "Name: " + this.name + ", Id: " + this.acc_num + ", Balance: " + this.balance;
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\BankAccount.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */