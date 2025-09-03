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
import warehouse_model.MyLib;
public class tanvi extends JFrame 
{
    java.awt.Container Ct;
    java.awt.CardLayout CL;
    
    
    JMenuBar bar;
    JMenu f1,f2,f3,f21;
    JMenuItem f1m1,f1m2,f1m3,f1m4;
    JMenuItem f2m1,f2m2,f2m3,f2m4,f2m5;
    JMenuItem f3m1,f3m2,f3m3,f3m4,f3m5;
    JMenuItem f21m1n1,f21m1n2;
   
    
    Accountant ac;
    Admin_reg ar;
    Deposit d;
    EditItem ei;
    Edit_Accountant ea;
    IssueItem ii;
    Item it;
    ShowAccountant sac;
    ShowAdmin sa;
    ShowItems si;
   
    JPanel home;
    java.awt.CardLayout CL2;
    Welcome wel;
    Login lgn;
    
    public tanvi()
    {
        Ct=getContentPane();
        CL=new java.awt.CardLayout();
        Ct.setLayout(CL);
        
        bar=new JMenuBar();
        f1=new JMenu("Home");
        f2=new JMenu("Admin");
        f2m1=new JMenu("Add");
        f3=new JMenu("Item");
        
        f1m1=new JMenuItem("Welcome");
        f1m2=new JMenuItem("Login");
        f1m3=new JMenuItem("Exit");
        
        
        f2m2=new JMenuItem("Show Admin");
        f2m3=new JMenuItem("Show Accountant");
        f2m4=new JMenuItem("Manage Accountant");
        
        f3m1=new JMenuItem("Add");
        f3m2=new JMenuItem("Show");
        f3m3=new JMenuItem("Manage");
        f3m4=new JMenuItem("Issue");
        f3m5=new JMenuItem("Deposit");
        
        f21m1n1=new JMenuItem("Admin");
        f21m1n2=new JMenuItem("Accountant");
        
        setJMenuBar(bar);
        bar.add(f1);
        bar.add(f2);
        bar.add(f3);
        
        f1.add(f1m1);
        f1.add(f1m2);
        f1.add(f1m3);
        
        f2.add(f2m1);
        f2.add(f2m2);
        f2.add(f2m3);
        f2.add(f2m4);
        
        f3.add(f3m1);
        f3.add(f3m2);
        f3.add(f3m3);
        f3.add(f3m4);
        f3.add(f3m5);
        
        f2m1.add(f21m1n1);
        f2m1.add(f21m1n2);
        
        CL2=new java.awt.CardLayout();
        home=new JPanel();
        home.setLayout(CL2);
        wel=new Welcome();
        lgn=new Login();
        home.add(wel,"wel_card");
        home.add(lgn,"lgn_card");
        
        
        si=new ShowItems();
        sa=new ShowAdmin();
        sac=new ShowAccountant();
        
        it=new Item();
        ii=new IssueItem();
        ea=new Edit_Accountant();
        ei=new EditItem();
        d=new Deposit();
        ar=new Admin_reg();
        ac=new Accountant();
        
        
        Ct.add(home,"home");
       
        Ct.add(si,"si");
        Ct.add(sa,"sa");
        Ct.add(sac,"sac");
      
        Ct.add(it,"it");
        Ct.add(ii,"ii");
        Ct.add(ea,"ea");
        Ct.add(ei,"ei");
        Ct.add(d,"d");
        Ct.add(ar,"ar");
        Ct.add(ac,"ac");
        
        f1m1.addActionListener(new A());
        
        f1m2.addActionListener(new A());
        f1m3.addActionListener(new A());
        
        
        f2m1.addActionListener(new A());
        f2m2.addActionListener(new A());
        f2m3.addActionListener(new A());
        f2m4.addActionListener(new A());
        
        f3m1.addActionListener(new A());
        f3m2.addActionListener(new A());
        f3m3.addActionListener(new A());
        f3m4.addActionListener(new A());
        f3m5.addActionListener(new A());
        f21m1n1.addActionListener(new A());
        f21m1n2.addActionListener(new A());
        
        f2m1.addActionListener(new A());
        f2m1.addActionListener(new A());
        wel.jButton1.addActionListener(new B());
        wel.jButton2.addActionListener(new B());
        lgn.jButton1.addActionListener(new B());
        lgn.jButton2.addActionListener(new B());
        f2.setEnabled(false);
        f3.setEnabled(false);
    }
    class B implements java.awt.event.ActionListener
    {
        public void actionPerformed(java.awt.event.ActionEvent e)
        {
            JButton bt=(JButton)e.getSource();
            if(bt==wel.jButton1)
            {
                CL2.show(home,"lgn_card");
            }
            else if(bt==wel.jButton2)
            {
                System.exit(0);
            }
            else if(bt==lgn.jButton1)
            {
              String email=lgn.jTextField1.getText();
              String pass=lgn.jTextField2.getText();
              String ut=new MyLib().checkLogin(email, pass);
              if(ut.equalsIgnoreCase("admin"))
              {
                  f2.setEnabled(true);
                  
              }
              f3.setEnabled(true);
              lgn.jTextField1.setText("");
              lgn.jTextField2.setText("");
              CL2.show(home, "wel_card");
              wel.jButton1.setVisible(false);
              f1m2.setText("Logout");
            }
            else if(bt==lgn.jButton2)
            {
                 CL2.show(home,"wel_card");
            }
        }
    }
    class A implements java.awt.event.ActionListener
    {
        public void actionPerformed(java.awt.event.ActionEvent e)
        {
          JMenuItem mt=(JMenuItem) e.getSource();
          if(mt==f1m1)
          {
             CL.show(Ct,"home"); 
             CL2.show(home,"wel_card");
          }
          else if(mt==f1m2)
          {
              String str=f1m2.getText();
              if(str.equalsIgnoreCase("Login"))
              {
                CL.show(Ct,"home");
                CL2.show(home,"lgn_card");
              }
              else
              {
                f1m1.setText("Login"); 
                f2.setEnabled(false);
                f3.setEnabled(false);
                wel.jButton1.setVisible(true);
                CL.show(Ct,"home");
                CL2.show(home,"wel_card");
              }
          }
          else if(mt==f21m1n1)
          {
              CL.show(Ct,"ar" );
          }
          else if(mt==f21m1n2)
          {
              CL.show(Ct,"ac");
          }
           else if(mt==f2m2)
            {
                CL.show(Ct, "sa");
            }
            else if(mt==f2m3)
            {
                CL.show(Ct, "sac");
            }
            else if(mt==f2m4)
            {
                CL.show(Ct, "ea");
            }
             else if(mt==f3m1)
            {
                CL.show(Ct, "it");
            }
            else if(mt==f3m2)
            {
                CL.show(Ct, "si");
            }
            else if(mt==f3m3)
            {
                CL.show(Ct, "ei");
            }
            else if(mt==f3m4)
            {
                CL.show(Ct, "ii");
            }
            else if(mt==f3m5)
            {
                CL.show(Ct, "d");
            }
          else if(mt==f1m3)
          {
              System.exit(0);
          }
        }
     
    }
       public static void main(String args[])
        {
            tanvi obj=new tanvi();
            obj.setSize(700,700);
            obj.setVisible(true);
        }
    
    
}
