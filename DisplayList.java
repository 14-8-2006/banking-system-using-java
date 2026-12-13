/*    */ package BankingSystem-master.src;
/*    */ 
/*    */ import Bank;
/*    */ import FileIO;
/*    */ import java.awt.Font;
/*    */ import java.awt.LayoutManager;
/*    */ import javax.swing.DefaultListModel;
/*    */ import javax.swing.JFrame;
/*    */ import javax.swing.JLabel;
/*    */ import javax.swing.JList;
/*    */ import javax.swing.JPanel;
/*    */ import javax.swing.JScrollPane;
/*    */ import javax.swing.border.EmptyBorder;
/*    */ 
/*    */ public class DisplayList
/*    */   extends JFrame {
/*    */   private static final long serialVersionUID = 1L;
/* 18 */   static DefaultListModel<String> arr = new DefaultListModel<>();
/*    */ 
/*    */ 
/*    */   
/*    */   private JPanel contentPane;
/*    */ 
/*    */ 
/*    */   
/*    */   public DisplayList() {
/* 27 */     setDefaultCloseOperation(2);
/* 28 */     setBounds(100, 100, 450, 300);
/* 29 */     this.contentPane = new JPanel();
/* 30 */     this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
/* 31 */     setContentPane(this.contentPane);
/* 32 */     this.contentPane.setLayout((LayoutManager)null);
/*    */     
/* 34 */     JLabel lblAccountList = new JLabel("Account List");
/* 35 */     lblAccountList.setFont(new Font("Tahoma", 1, 16));
/* 36 */     lblAccountList.setHorizontalAlignment(0);
/* 37 */     lblAccountList.setBounds(0, 11, 434, 31);
/* 38 */     this.contentPane.add(lblAccountList);
/*    */     
/* 40 */     JScrollPane scrollPane = new JScrollPane();
/* 41 */     scrollPane.setVerticalScrollBarPolicy(22);
/* 42 */     scrollPane.setHorizontalScrollBarPolicy(32);
/* 43 */     scrollPane.setBounds(10, 66, 414, 184);
/* 44 */     this.contentPane.add(scrollPane);
/*    */     
/* 46 */     FileIO file = new FileIO();
/* 47 */     Bank bank = file.Read();
/*    */     
/* 49 */     arr = bank.display();
/* 50 */     JList<String> list = new JList<>(arr);
/* 51 */     scrollPane.setViewportView(list);
/*    */   }
/*    */ }


/* Location:              C:\Users\chand\Downloads\BankingSystem-master.zip!\BankingSystem-master\src\DisplayList.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */