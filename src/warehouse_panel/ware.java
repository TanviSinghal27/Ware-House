/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package warehouse_panel;

/**
 *
 * @author V
 */
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import warehouse_model.MyLib;

public class ware extends JFrame
{
 Container ct;
 CardLayout CL;
 JMenuBar bar;
 JMenuItem f1,f12,f2,f21,f211;
 
 //Home Panel
 JPanel home;
 CardLayout CL2;
 Welcome wel;
 Login lgn;
 //Panel
 Admin_reg ar;

 public ware()
 {
     ct=getContentPane();
     CL=new CardLayout();
     ct.setLayout(CL);
     bar=new JMenuBar();
     f1=new JMenu("Home");
     f2=new JMenu("Admin");
     f12=new JMenuItem("Login");
     f21=new JMenu("Add");
     f211=new JMenuItem("Reg");
      
     //add menu system to frame
       setJMenuBar(bar);
        bar.add(f1);
        bar.add(f2);
        f1.add(f12);
        f2.add(f21);
        f21.add(f211);
       
       //home Panel
        CL2=new CardLayout();
        home=new JPanel();
        home.setLayout(CL2);
        wel=new Welcome();
        lgn=new Login();
       
        
        //Panel
        ar=new Admin_reg();
        home.add(wel,"wel_card");
        home.add(lgn,"lgn_card");
        ct.add(home,"home");
        ct.add(ar,"ar_card");
        
        f1.addActionListener(new A());
        f12.addActionListener(new A());
        f2.addActionListener(new A());
        f21.addActionListener(new A());
        f211.addActionListener(new A());
        
        wel.jButton1.addActionListener(new B());
        wel.jButton2.addActionListener(new B());
        lgn.jButton1.addActionListener(new B());
        lgn.jButton2.addActionListener(new B());
        
        f2.setEnabled(false);
        
 }
   class B implements java.awt.event.ActionListener
  {
     public void actionPerformed(java.awt.event.ActionEvent e)
     {
         JButton bt=(JButton)e.getSource();
            if(bt==wel.jButton1) //enter button
            {
                CL2.show(home, "lgn_card");
            }
            else if(bt==wel.jButton2) //exit button
            {
                System.exit(0);
            }
            else if(bt==lgn.jButton1) //login button
            {
                String email=lgn.jTextField1.getText();
                String password=lgn.jTextField2.getText();
                String ut=new MyLib().checkLogin(email, password);
                
                if(ut.equalsIgnoreCase("admin"))
                {
                    f2.setEnabled(true);
                }
                
                lgn.jTextField1.setText("");
                lgn.jTextField2.setText("");
                CL2.show(home, "wel_card");
                wel.jButton1.setVisible(false);
                f12.setText("Logout");
                
            }
            else if(bt==lgn.jButton2) //back button
            {
                CL2.show(home, "wel_card");
            }
        }
     }
    class A implements java.awt.event.ActionListener
    {
        public void actionPerformed(java.awt.event.ActionEvent e)
        {
            JMenuItem mt=(JMenuItem)e.getSource();
            if(mt==f12)
            {
                String str=f12.getText();
                if(str.equalsIgnoreCase("Login"))
                {
                    CL.show(ct, "home");
                    CL2.show(home, "lgn_card");
                }
                else
                {
                    f12.setText("Login");
                    f2.setEnabled(false);
                    wel.jButton1.setVisible(true);
                    CL.show(ct, "home");
                    CL2.show(home, "wel_card");
                }
            }
          else if(mt==f211)
            {
                CL.show(ct,"ar_card");
            }
         
        }
        }
    public static void main(String[] args)
    {
        ware obj=new ware();
        obj.setSize(900,700);
        obj.setVisible(true);
    }
    
 }
 
 

