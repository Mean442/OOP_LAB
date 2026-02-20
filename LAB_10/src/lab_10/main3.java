/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_10;

/**
 *
 * @author phichaiyut
 */
public class main3 {
    public static void main(String[] args) {
        
        // สร้างลูกค้า
        Customer2 cust = new Customer2("Somsri", "Boonjing");
        
        // สร้างบัญชี
        Account acct1 = new Account(5000, "Somsri01");
        Account acct2 = new Account(3000, "Somsri02");
        
        // เพิ่มบัญชีให้ลูกค้า
        cust.addAccount(acct1);
        cust.addAccount(acct2);
        
        // ทดลองถอนและฝากเงิน
        cust.getAccount(0).withdraw(3000);
        cust.getAccount(1).deposit(3000);
        
        // แสดงข้อมูลลูกค้า
        System.out.println(cust);
        
        // แสดงรายละเอียดบัญชีทั้งหมด
        System.out.println("==============================");
        for (int i = 0; i < cust.getNumOfAccount(); i++) {
            cust.getAccount(i).showAccount();
        }
    }
}  

