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
/*    */ public class Menu
/*    */   extends JFrame
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private JPanel contentPane;
/*    */   
/*    */   public Menu() {
/* 23 */     setTitle("Banking System");
/* 24 */     setDefaultCloseOperation(3);
/* 25 */     setBounds(100, 100, 450, 300);
/* 26 */     this.contentPane = new JPanel();
/* 27 */     this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
/* 28 */     setContentPane(this.contentPane);
/* 29 */     this.contentPane.setLayout((LayoutManager)null);
/*    */     
/* 31 */     JLabel lblBankingSystem = new JLabel("Banking System");
/* 32 */     lblBankingSystem.setHorizontalAlignment(0);
/* 33 */     lblBankingSystem.setFont(new Font("Tahoma", 1, 24));
/* 34 */     lblBankingSystem.setBounds(10, 11, 414, 59);
/* 35 */     this.contentPane.add(lblBankingSystem);
/*    */     
/* 37 */     JButton btnAddAccount = new JButton("Add Account");
/* 38 */     btnAddAccount.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 45 */     btnAddAccount.setBounds(122, 81, 177, 23);
/* 46 */     this.contentPane.add(btnAddAccount);
/*    */     
/* 48 */     JButton btnDepositToAccount = new JButton("Deposit To Account");
/* 49 */     btnDepositToAccount.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 55 */     btnDepositToAccount.setBounds(122, 115, 177, 23);
/* 56 */     this.contentPane.add(btnDepositToAccount);
/*    */     
/* 58 */     JButton btnWithdrawFromAccount = new JButton("Withdraw From Account");
/* 59 */     btnWithdrawFromAccount.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 67 */     btnWithdrawFromAccount.setBounds(122, 149, 177, 23);
/* 68 */     this.contentPane.add(btnWithdrawFromAccount);
/*    */     
/* 70 */     JButton btnDisplayAccountList = new JButton("Display Account List");
/* 71 */     btnDisplayAccountList.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 78 */     btnDisplayAccountList.setBounds(122, 183, 177, 23);
/* 79 */     this.contentPane.add(btnDisplayAccountList);
/*    */     
/* 81 */     JButton btnExit = new JButton("Exit");
/* 82 */     btnExit.addActionListener((ActionListener)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 88 */     btnExit.setBounds(122, 217, 177, 23);
/* 89 */     this.contentPane.add(btnExit);
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\Menu.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */