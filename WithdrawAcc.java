/*     */ package BankingSystem-master.src;
/*     */ 
/*     */ import java.awt.Font;
/*     */ import java.awt.LayoutManager;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.io.Serializable;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.border.EmptyBorder;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WithdrawAcc
/*     */   extends JFrame
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private JPanel contentPane;
/*     */   private JTextField textField;
/*     */   private JTextField textField_1;
/*     */   
/*     */   public WithdrawAcc() {
/*  29 */     setTitle("Withdraw From Account");
/*  30 */     setDefaultCloseOperation(2);
/*  31 */     setBounds(100, 100, 450, 300);
/*  32 */     this.contentPane = new JPanel();
/*  33 */     this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
/*  34 */     setContentPane(this.contentPane);
/*  35 */     this.contentPane.setLayout((LayoutManager)null);
/*     */     
/*  37 */     JLabel lblDepositToAccount = new JLabel("Withdraw From Account");
/*  38 */     lblDepositToAccount.setFont(new Font("Tahoma", 1, 16));
/*  39 */     lblDepositToAccount.setHorizontalAlignment(0);
/*  40 */     lblDepositToAccount.setBounds(10, 11, 414, 36);
/*  41 */     this.contentPane.add(lblDepositToAccount);
/*     */     
/*  43 */     JLabel lblName = new JLabel("Account Number:");
/*  44 */     lblName.setHorizontalAlignment(4);
/*  45 */     lblName.setBounds(0, 86, 106, 14);
/*  46 */     this.contentPane.add(lblName);
/*     */     
/*  48 */     this.textField = new JTextField();
/*  49 */     this.textField.setBounds(116, 83, 216, 20);
/*  50 */     this.contentPane.add(this.textField);
/*  51 */     this.textField.setColumns(10);
/*     */     
/*  53 */     this.textField_1 = new JTextField();
/*  54 */     this.textField_1.setColumns(10);
/*  55 */     this.textField_1.setBounds(116, 147, 216, 20);
/*  56 */     this.contentPane.add(this.textField_1);
/*     */     
/*  58 */     JLabel lblAmount = new JLabel("Amount:");
/*  59 */     lblAmount.setHorizontalAlignment(4);
/*  60 */     lblAmount.setBounds(10, 150, 96, 14);
/*  61 */     this.contentPane.add(lblAmount);
/*     */     
/*  63 */     JButton btnDeposit = new JButton("Withdraw");
/*  64 */     btnDeposit.addActionListener((ActionListener)new Object(this));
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
/* 114 */     btnDeposit.setBounds(73, 212, 89, 23);
/* 115 */     this.contentPane.add(btnDeposit);
/*     */     
/* 117 */     JButton btnReset = new JButton("Reset");
/* 118 */     btnReset.setBounds(243, 212, 89, 23);
/* 119 */     this.contentPane.add(btnReset);
/* 120 */     btnReset.addActionListener((ActionListener)new Object(this));
/*     */   }
/*     */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\WithdrawAcc.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */