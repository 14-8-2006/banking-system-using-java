/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import java.awt.Font;
/*    */ import java.awt.LayoutManager;
/*    */ import java.awt.event.ActionListener;
/*    */ import javax.swing.JButton;
/*    */ import javax.swing.JFrame;
/*    */ import javax.swing.JLabel;
/*    */ import javax.swing.JPanel;
/*    */ import javax.swing.border.EmptyBorder;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AddAccount
/*    */   extends JFrame
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private JPanel contentPane;
/*    */   
/*    */   public AddAccount() {
/* 23 */     setTitle("Add Account");
/* 24 */     setDefaultCloseOperation(2);
/* 25 */     setBounds(100, 100, 450, 300);
/* 26 */     this.contentPane = new JPanel();
/* 27 */     this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
/* 28 */     setContentPane(this.contentPane);
/* 29 */     this.contentPane.setLayout((LayoutManager)null);
/*    */     
/* 31 */     JButton btnAddCurrentAccount = new JButton("Add Saving Account");
/* 32 */     btnAddCurrentAccount.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 39 */     btnAddCurrentAccount.setBounds(118, 56, 193, 38);
/* 40 */     this.contentPane.add(btnAddCurrentAccount);
/*    */     
/* 42 */     JButton button = new JButton("Add Current Account");
/* 43 */     button.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 50 */     button.setBounds(118, 124, 193, 38);
/* 51 */     this.contentPane.add(button);
/*    */     
/* 53 */     JButton btnAddStudentAccount = new JButton("Add Student Account");
/* 54 */     btnAddStudentAccount.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 63 */     btnAddStudentAccount.setBounds(118, 190, 193, 38);
/* 64 */     this.contentPane.add(btnAddStudentAccount);
/*    */     
/* 66 */     JLabel lblAddAccount = new JLabel("Add Account");
/* 67 */     lblAddAccount.setFont(new Font("Tahoma", 1, 16));
/* 68 */     lblAddAccount.setHorizontalAlignment(0);
/* 69 */     lblAddAccount.setBounds(108, 11, 210, 34);
/* 70 */     this.contentPane.add(lblAddAccount);
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\AddAccount.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */