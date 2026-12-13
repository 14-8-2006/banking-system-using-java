/*     */ package BankingSystem-master.src;
/*     */ 
/*     */ import GUIForm;
/*     */ import Login;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import javax.swing.JOptionPane;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements ActionListener
/*     */ {
/*     */   public void actionPerformed(ActionEvent e) {
/*  90 */     Login.this.textField.setText("admin");
/*  91 */     String user = "admin";
/*     */     
/*  93 */     String pass = Login.this.textField_1.getText();
/*  94 */     if (user.equals("admin") && pass.equals("admin")) {
/*     */       
/*  96 */       JOptionPane.showMessageDialog(Login.this.frame.getComponent(0), "Login Successfully");
/*  97 */       Login.this.frame.setVisible(false);
/*     */       
/*  99 */       GUIForm.menu.setVisible(true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 104 */       JOptionPane.showMessageDialog(Login.this.frame.getComponent(0), "Login Failed");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\Login$1.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */