/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import AddStudentAccount;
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
/*    */ 
/*    */ class null
/*    */   implements ActionListener
/*    */ {
/*    */   public void actionPerformed(ActionEvent e) {
/* 76 */     FileIO file = new FileIO();
/* 77 */     Bank bank = file.Read();
/* 78 */     String name = AddStudentAccount.this.textField.getText();
/* 79 */     double bal = Double.parseDouble(AddStudentAccount.this.textField_1.getText());
/* 80 */     String insname = AddStudentAccount.this.textField_2.getText();
/* 81 */     if (name == null || bal <= 0.0D || insname == null) {
/*    */       
/* 83 */       JOptionPane.showMessageDialog(AddStudentAccount.this.getComponent(0), "Typing Mismatch!! Try Again");
/* 84 */       AddStudentAccount.this.textField.setText(null);
/* 85 */       AddStudentAccount.this.textField_1.setText(null);
/* 86 */       AddStudentAccount.this.textField_2.setText(null);
/*    */     }
/*    */     else {
/*    */       
/* 90 */       bank.addAccount(name, bal, insname);
/* 91 */       JOptionPane.showConfirmDialog(AddStudentAccount.this.getComponent(0), "Confirm?");
/* 92 */       file.Write(bank);
/* 93 */       GUIForm.UpdateDisplay();
/* 94 */       JOptionPane.showMessageDialog(AddStudentAccount.this.getComponent(0), "Success");
/* 95 */       AddStudentAccount.this.textField.setText(null);
/* 96 */       AddStudentAccount.this.textField_1.setText(null);
/* 97 */       AddStudentAccount.this.textField_2.setText(null);
/* 98 */       AddStudentAccount.this.dispose();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\AddStudentAccount$1.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */