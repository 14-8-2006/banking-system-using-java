/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import AddCurrentAccount;
/*    */ import Bank;
/*    */ import FileIO;
/*    */ import GUIForm;
/*    */ import java.awt.event.ActionEvent;
/*    */ import java.awt.event.ActionListener;
/*    */ import javax.swing.JOptionPane;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ActionListener
/*    */ {
/*    */   public void actionPerformed(ActionEvent e) {
/* 75 */     FileIO file = new FileIO();
/* 76 */     Bank bank = file.Read();
/* 77 */     String name = AddCurrentAccount.this.textField.getText();
/* 78 */     double bal = Double.parseDouble(AddCurrentAccount.this.textField_1.getText());
/* 79 */     String trlic = AddCurrentAccount.this.textField_2.getText();
/* 80 */     if (name == null || bal <= 0.0D || trlic == null) {
/*    */       
/* 82 */       JOptionPane.showMessageDialog(AddCurrentAccount.this.getComponent(0), "Typing Mismatch!! Try Again");
/* 83 */       AddCurrentAccount.this.textField.setText(null);
/* 84 */       AddCurrentAccount.this.textField_1.setText(null);
/* 85 */       AddCurrentAccount.this.textField_2.setText(null);
/*    */     }
/*    */     else {
/*    */       
/* 89 */       bank.addAccount(name, bal, trlic);
/* 90 */       file.Write(bank);
/* 91 */       GUIForm.UpdateDisplay();
/* 92 */       JOptionPane.showConfirmDialog(AddCurrentAccount.this.getComponent(0), "Confirm?");
/* 93 */       JOptionPane.showMessageDialog(AddCurrentAccount.this.getComponent(0), "Success");
/* 94 */       AddCurrentAccount.this.textField.setText(null);
/* 95 */       AddCurrentAccount.this.textField_1.setText(null);
/* 96 */       AddCurrentAccount.this.textField_2.setText(null);
/* 97 */       AddCurrentAccount.this.dispose();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\AddCurrentAccount$1.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */