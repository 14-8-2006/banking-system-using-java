/*    */ package BankingSystem-master.src;
/*    */ import DisplayList;
/*    */ 
/*    */ public class GUIForm {
/*  5 */   public static Login login = new Login();
/*  6 */   public static Menu menu = new Menu();
/*  7 */   public static AddAccount addaccount = new AddAccount();
/*  8 */   public static AddCurrentAccount addcurrentacc = new AddCurrentAccount();
/*  9 */   public static AddSavingsAccount addsavingsaccount = new AddSavingsAccount();
/* 10 */   public static AddStudentAccount addstudentaccount = new AddStudentAccount();
/* 11 */   public static DisplayList displaylist = new DisplayList();
/* 12 */   public static DepositAcc depositacc = new DepositAcc();
/* 13 */   public static WithdrawAcc withdraw = new WithdrawAcc();
/*    */ 
/*    */ 
/*    */   
/*    */   public static void UpdateDisplay() {
/* 18 */     if (displaylist.isVisible()) {
/*    */       
/* 20 */       Point O = displaylist.getLocation();
/* 21 */       displaylist.dispose();
/* 22 */       displaylist = new DisplayList();
/* 23 */       displaylist.setVisible(true);
/* 24 */       displaylist.setLocation(O);
/*    */     }
/*    */     else {
/*    */       
/* 28 */       displaylist = new DisplayList();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\GUIForm.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */