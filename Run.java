/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import java.awt.Color;
/*    */ import java.awt.EventQueue;
/*    */ import java.awt.event.ActionListener;
/*    */ import javax.swing.JButton;
/*    */ import javax.swing.JFrame;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Run
/*    */ {
/*    */   private JFrame frmBankingSystem;
/*    */   
/*    */   public static void main(String[] args) {
/* 19 */     EventQueue.invokeLater((Runnable)new Object());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Run() {
/* 35 */     initialize();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void initialize() {
/* 42 */     this.frmBankingSystem = new JFrame();
/* 43 */     this.frmBankingSystem.setBackground(Color.LIGHT_GRAY);
/* 44 */     this.frmBankingSystem.setTitle("Banking System");
/* 45 */     this.frmBankingSystem.setBounds(100, 100, 450, 300);
/* 46 */     this.frmBankingSystem.setDefaultCloseOperation(3);
/*    */     
/* 48 */     JButton btnNewButton = new JButton("New button");
/* 49 */     btnNewButton.setVerticalAlignment(3);
/* 50 */     btnNewButton.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */     
/* 54 */     this.frmBankingSystem.getContentPane().add(btnNewButton, "North");
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\Run.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */