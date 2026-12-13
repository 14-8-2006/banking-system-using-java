/*     */ package BankingSystem-master.src;
/*     */ 
/*     */ import java.awt.Font;
/*     */ import java.awt.LayoutManager;
/*     */ import java.awt.event.ActionListener;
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
/*     */ public class AddStudentAccount
/*     */   extends JFrame
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private JPanel contentPane;
/*     */   private JTextField textField;
/*     */   private JTextField textField_1;
/*     */   private JTextField textField_2;
/*     */   
/*     */   public AddStudentAccount() {
/*  28 */     setTitle("Add Student Account");
/*  29 */     setDefaultCloseOperation(2);
/*  30 */     setBounds(100, 100, 450, 300);
/*  31 */     this.contentPane = new JPanel();
/*  32 */     this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
/*  33 */     setContentPane(this.contentPane);
/*  34 */     this.contentPane.setLayout((LayoutManager)null);
/*     */     
/*  36 */     JLabel lblAddCurrentAccount = new JLabel("Add Student Account ");
/*  37 */     lblAddCurrentAccount.setFont(new Font("Tahoma", 1, 16));
/*  38 */     lblAddCurrentAccount.setHorizontalAlignment(0);
/*  39 */     lblAddCurrentAccount.setBounds(10, 11, 414, 34);
/*  40 */     this.contentPane.add(lblAddCurrentAccount);
/*     */     
/*  42 */     JLabel lblName = new JLabel("Name:");
/*  43 */     lblName.setFont(new Font("Tahoma", 0, 11));
/*  44 */     lblName.setBounds(10, 72, 124, 14);
/*  45 */     this.contentPane.add(lblName);
/*     */     
/*  47 */     this.textField = new JTextField();
/*  48 */     this.textField.setBounds(144, 69, 254, 20);
/*  49 */     this.contentPane.add(this.textField);
/*  50 */     this.textField.setColumns(10);
/*     */     
/*  52 */     JLabel lblBalance = new JLabel("Balance:");
/*  53 */     lblBalance.setFont(new Font("Tahoma", 0, 11));
/*  54 */     lblBalance.setBounds(10, 118, 124, 14);
/*  55 */     this.contentPane.add(lblBalance);
/*     */     
/*  57 */     this.textField_1 = new JTextField();
/*  58 */     this.textField_1.setColumns(10);
/*  59 */     this.textField_1.setBounds(144, 115, 254, 20);
/*  60 */     this.contentPane.add(this.textField_1);
/*     */     
/*  62 */     JLabel lblMaximumWithdrawLimit = new JLabel("Institution Name:");
/*  63 */     lblMaximumWithdrawLimit.setFont(new Font("Tahoma", 0, 11));
/*  64 */     lblMaximumWithdrawLimit.setBounds(10, 163, 135, 14);
/*  65 */     this.contentPane.add(lblMaximumWithdrawLimit);
/*     */     
/*  67 */     this.textField_2 = new JTextField();
/*  68 */     this.textField_2.setColumns(10);
/*  69 */     this.textField_2.setBounds(144, 160, 254, 20);
/*  70 */     this.contentPane.add(this.textField_2);
/*     */     
/*  72 */     JButton btnAdd = new JButton("Add");
/*  73 */     btnAdd.addActionListener((ActionListener)new Object(this));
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
/* 105 */     btnAdd.setBounds(86, 209, 89, 23);
/* 106 */     this.contentPane.add(btnAdd);
/*     */     
/* 108 */     JButton btnReset = new JButton("Reset");
/* 109 */     btnReset.addActionListener((ActionListener)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     btnReset.setBounds(309, 209, 89, 23);
/* 118 */     this.contentPane.add(btnReset);
/*     */   }
/*     */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\AddStudentAccount.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */