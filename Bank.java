/*     */ package BankingSystem-master.src;
/*     */ import AccNotFound;
/*     */ import BankAccount;
/*     */ import CurrentAccount;
/*     */ import InvalidAmount;
/*     */ import StudentAccount;
/*     */ import javax.swing.DefaultListModel;
/*     */ 
/*     */ public class Bank implements Serializable {
/*  10 */   BankAccount[] accounts = new BankAccount[100]; private static final long serialVersionUID = 1L;
/*  11 */   public String filepath = "C:\\Temp\\Bank.txt";
/*     */   
/*     */   public int addAccount(BankAccount acc) {
/*  14 */     int i = 0;
/*  15 */     for (i = 0; i < 100; i++) {
/*     */       
/*  17 */       if (this.accounts[i] == null) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/*  22 */     this.accounts[i] = acc;
/*  23 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public int addAccount(String name, double balance, double maxWithLimit) {
/*  28 */     SavingsAccount acc = new SavingsAccount(name, balance, maxWithLimit);
/*  29 */     return addAccount((BankAccount)acc);
/*     */   }
/*     */ 
/*     */   
/*     */   public int addAccount(String name, double balance, String tradeLicense) {
/*  34 */     CurrentAccount acc = new CurrentAccount(name, balance, tradeLicense);
/*  35 */     return addAccount((BankAccount)acc);
/*     */   }
/*     */ 
/*     */   
/*     */   public int addAccount(String name, String institutionName, double balance, double min_balance) {
/*  40 */     StudentAccount acc = new StudentAccount(name, balance, institutionName);
/*  41 */     return addAccount((BankAccount)acc);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccount findAccount(String aacountNum) {
/*  47 */     for (int i = 0; i < 100; i++) {
/*     */       
/*  49 */       if (this.accounts[i] == null) {
/*     */         break;
/*     */       }
/*     */       
/*  53 */       if ((this.accounts[i]).acc_num.equals(aacountNum))
/*     */       {
/*  55 */         return this.accounts[i];
/*     */       }
/*     */     } 
/*     */     
/*  59 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void deposit(String aacountNum, double amt) throws InvalidAmount, AccNotFound {
/*  65 */     if (amt < 0.0D)
/*     */     {
/*  67 */       throw new InvalidAmount("Invalid Deposit amount");
/*     */     }
/*  69 */     BankAccount temp = findAccount(aacountNum);
/*  70 */     if (temp == null)
/*     */     {
/*  72 */       throw new AccNotFound("Account Not Found");
/*     */     }
/*  74 */     if (temp != null)
/*     */     {
/*  76 */       temp.deposit(amt);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void withdraw(String aacountNum, double amt) throws MaxBalance, AccNotFound, MaxWithdraw, InvalidAmount {
/*  85 */     BankAccount temp = findAccount(aacountNum);
/*     */     
/*  87 */     if (temp == null)
/*     */     {
/*  89 */       throw new AccNotFound("Account Not Found");
/*     */     }
/*     */     
/*  92 */     if (amt <= 0.0D)
/*     */     {
/*  94 */       throw new InvalidAmount("Invalid Amount");
/*     */     }
/*     */     
/*  97 */     if (amt > temp.getbalance())
/*     */     {
/*  99 */       throw new MaxBalance("Insufficient Balance");
/*     */     }
/* 101 */     if (temp != null)
/*     */     {
/* 103 */       temp.withdraw(amt);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public DefaultListModel<String> display() {
/* 109 */     DefaultListModel<String> list = new DefaultListModel<>();
/*     */ 
/*     */     
/* 112 */     for (int i = 0; i < 100; i++) {
/*     */       
/* 114 */       if (this.accounts[i] == null) {
/*     */         break;
/*     */       }
/*     */       
/* 118 */       list.addElement(this.accounts[i].toString());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 123 */     return list;
/*     */   }
/*     */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\Bank.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */