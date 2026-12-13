/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import AddSavingsAccount;
/*    */ import Bank;
/*    */ import DisplayList;
/*    */ import FileIO;
/*    */ import GUIForm;
/*    */ import java.awt.Component;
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
/*    */ class null
/*    */   implements ActionListener
/*    */ {
/*    */   public void actionPerformed(ActionEvent e) {
/* 76 */     FileIO file = new FileIO();
/* 77 */     Bank bank = file.Read();
/* 78 */     String name = AddSavingsAccount.this.textField.getText();
/* 79 */     double bal = Double.parseDouble(AddSavingsAccount.this.textField_1.getText());
/* 80 */     double maxw = Double.parseDouble(AddSavingsAccount.this.textField_2.getText());
/* 81 */     if (name == null || bal <= 0.0D || maxw <= 0.0D) {
/*    */       
/* 83 */       JOptionPane.showMessageDialog(AddSavingsAccount.this.getComponent(0), "Typing Mismatch!! Try Again");
/* 84 */       AddSavingsAccount.this.textField.setText(null);
/* 85 */       AddSavingsAccount.this.textField_1.setText(null);
/* 86 */       AddSavingsAccount.this.textField_2.setText(null);
/*    */     }
/*    */     else {
/*    */       
/* 90 */       JOptionPane.showConfirmDialog(AddSavingsAccount.this.getComponent(0), "Confirm?");
/* 91 */       int index = bank.addAccount(name, bal, maxw);
/* 92 */       DisplayList.arr.addElement(bank.accounts[index].toString());
/* 93 */       file.Write(bank);
/*    */       
/* 95 */       JOptionPane.showMessageDialog((Component)GUIForm.addsavingsaccount, "Success");
/* 96 */       AddSavingsAccount.this.textField.setText(null);
/* 97 */       AddSavingsAccount.this.textField_1.setText(null);
/* 98 */       AddSavingsAccount.this.textField_2.setText(null);
/* 99 */       AddSavingsAccount.this.dispose();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\AddSavingsAccount$1.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */