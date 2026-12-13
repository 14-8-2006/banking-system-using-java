/*    */ package BankingSystem-master.src;
/*    */ import Bank;
/*    */ import java.io.FileInputStream;
/*    */ import java.io.FileOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.ObjectInputStream;
/*    */ import java.io.ObjectOutputStream;
/*    */ 
/*    */ public class FileIO {
/*    */   public Bank Read() {
/* 11 */     Bank bank = null;
/* 12 */     FileInputStream fis = null;
/* 13 */     ObjectInputStream oin = null;
/*    */     try {
/* 15 */       fis = new FileInputStream("data.bin");
/* 16 */       oin = new ObjectInputStream(fis);
/* 17 */       bank = (Bank)oin.readObject();
/*    */     
/*    */     }
/* 20 */     catch (Exception en) {
/* 21 */       bank = new Bank();
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 27 */         if (oin != null) oin.close(); 
/* 28 */         if (fis != null) fis.close();
/*    */       
/* 30 */       } catch (IOException iOException) {}
/*    */     } 
/*    */ 
/*    */     
/* 34 */     return bank;
/*    */   }
/*    */ 
/*    */   
/*    */   public void Write(Bank bank) {
/*    */     try {
/* 40 */       FileOutputStream fout = new FileOutputStream("data.bin");
/* 41 */       ObjectOutputStream out = new ObjectOutputStream(fout);
/* 42 */       out.writeObject(bank);
/* 43 */       out.flush();
/* 44 */       fout.close();
/*    */     }
/* 46 */     catch (Exception exception) {}
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\FileIO.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */