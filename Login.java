/*     */ package BankingSystem-master.src;
/*     */ 
/*     */ import java.awt.Font;
/*     */ import java.awt.LayoutManager;
/*     */ import java.awt.event.ActionListener;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JPasswordField;
/*     */ import javax.swing.JTextField;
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
/*     */ public class Login
/*     */ {
/*     */   JFrame frame;
/*     */   private JTextField textField;
/*     */   private JPasswordField textField_1;
/*     */   
/*     */   public Login() {
/*  40 */     initialize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initialize() {
/*  48 */     this.frame = new JFrame();
/*  49 */     this.frame.setBounds(100, 100, 450, 300);
/*  50 */     this.frame.setDefaultCloseOperation(3);
/*  51 */     this.frame.setTitle("Banking System");
/*  52 */     this.frame.getContentPane().setLayout((LayoutManager)null);
/*     */     
/*  54 */     JLabel label = new JLabel("Banking System");
/*  55 */     label.setFont(new Font("Tahoma", 1, 17));
/*  56 */     label.setBounds(147, 11, 151, 41);
/*  57 */     this.frame.getContentPane().add(label);
/*     */     
/*  59 */     JLabel lblLoginScreen = new JLabel("Login Screen");
/*  60 */     lblLoginScreen.setFont(new Font("Tahoma", 0, 13));
/*  61 */     lblLoginScreen.setBounds(170, 63, 101, 23);
/*  62 */     this.frame.getContentPane().add(lblLoginScreen);
/*     */     
/*  64 */     JLabel lblUsername = new JLabel("Username:");
/*  65 */     lblUsername.setFont(new Font("Tahoma", 0, 12));
/*  66 */     lblUsername.setBounds(55, 119, 64, 23);
/*  67 */     this.frame.getContentPane().add(lblUsername);
/*     */     
/*  69 */     JLabel lblPassword = new JLabel("Password:");
/*  70 */     lblPassword.setFont(new Font("Tahoma", 0, 12));
/*  71 */     lblPassword.setBounds(55, 159, 64, 23);
/*  72 */     this.frame.getContentPane().add(lblPassword);
/*     */     
/*  74 */     this.textField = new JTextField();
/*  75 */     this.textField.setBounds(130, 121, 86, 20);
/*  76 */     this.frame.getContentPane().add(this.textField);
/*  77 */     this.textField.setColumns(10);
/*  78 */     this.textField.setText("admin");
/*     */     
/*  80 */     this.textField_1 = new JPasswordField();
/*  81 */     this.textField_1.setBounds(130, 161, 86, 20);
/*  82 */     this.frame.getContentPane().add(this.textField_1);
/*  83 */     this.textField_1.setColumns(10);
/*     */     
/*  85 */     JButton btnLogin = new JButton("Login");
/*  86 */     btnLogin.addActionListener((ActionListener)new Object(this));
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
/* 108 */     btnLogin.setBounds(260, 138, 89, 23);
/* 109 */     this.frame.getContentPane().add(btnLogin);
/*     */   }
/*     */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\Login.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */