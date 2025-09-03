
package warehouse_panel;

import javax.swing.*;
import warehouse_model.MyLib;

public class Warehouse extends JFrame
{
    java.awt.Container CT;
    java.awt.CardLayout CL;
    
    JMenuBar bar;
    JMenu f1,f2,f3,f2m1;
    JMenuItem f1m1,f1m2,f1m3;
    JMenuItem f2m2,f2m3,f2m4;
    JMenuItem f2m1n1,f2m1n2;
    JMenuItem f3m1,f3m2,f3m3,f3m4,f3m5;
    
    //Panels
    Admin_reg ad;
    Accountant ac;
    Deposit d;
    EditItem ei;
    Edit_Accountant ec;
    IssueItem it;
    Item im;
    ShowAccountant sa;
    ShowItems si;
    ShowAdmin Sa;
    
    //Home panel
    JPanel home;
    java.awt.CardLayout CL2;
    Welcome wel;
    Login lgn;
    
    public Warehouse()
    {
        CT=getContentPane();
        CL=new java.awt.CardLayout();
        CT.setLayout(CL);
        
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
        
        f2m1n1=new JMenuItem("Admin");
        f2m1n2=new JMenuItem("Accountant");
        
        f3m1=new JMenuItem("Add");
        f3m2=new JMenuItem("Show");
        f3m3=new JMenuItem("Manage");
        f3m4=new JMenuItem("Issue");
        f3m5=new JMenuItem("Deposit");
        
        //add menu system to frame
        setJMenuBar(bar);
        bar.add(f1);
        bar.add(f2);
        bar.add(f3);
        
        f1.add(f1m1);
        f1.addSeparator();
        f1.add(f1m2);
        f1.addSeparator();
        f1.add(f1m3);
        
        f2.add(f2m1);
        f2.addSeparator();
        f2.add(f2m2);
        f2.addSeparator();
        f2.add(f2m3);
        f2.addSeparator();
        f2.add(f2m4);
       
        f3.add(f3m1);
        f3.addSeparator();
        f3.add(f3m2);
        f3.addSeparator();
        f3.add(f3m3);
        f3.addSeparator();
        f3.add(f3m4);
        f3.addSeparator();
        f3.add(f3m5);
        
        f2m1.add(f2m1n1);
        f2m1.add(f2m1n2);
        
        //Home Panel
        CL2=new java.awt.CardLayout();
        home=new JPanel();
        home.setLayout(CL2);
        wel=new Welcome();
        lgn=new Login();
        home.add(wel,"wel_card");
        home.add(lgn,"lgn_card");
        
        //Panels
        ad=new Admin_reg();
        ac=new Accountant();
        d=new Deposit();
        ei= new EditItem();
        ec=new Edit_Accountant();
        it=new IssueItem();
        im=new Item();
        sa=new ShowAccountant();
        si=new ShowItems();
        Sa=new ShowAdmin();
        
        //add panels to container
        CT.add(home,"home");
        
        CT.add(ad,"ad_card");
        CT.add(ac,"ac_card");
        CT.add(d,"d_card");
        CT.add(ei,"ei_card");
        CT.add(ec,"ec_card");
        CT.add(it,"it_card");
        CT.add(im,"im_card");
        CT.add(sa,"sa_card");
        CT.add(si,"si_card");
        CT.add(Sa,"Sa_card");
        
        
        //add listener to menu items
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
        
        f2m1n1.addActionListener(new A());
        f2m1n2.addActionListener(new A());
        
        //add listeners to buttons of welcome and login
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
                f3.setEnabled(true);
                lgn.jTextField1.setText("");
                lgn.jTextField2.setText("");
                CL2.show(home, "wel_card");
                wel.jButton1.setVisible(false);
                f1m2.setText("Logout");
                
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
            JMenuItem mt=(JMenuItem) e.getSource();
            if(mt==f1m1)
            {
                CL.show(CT, "home");
                CL2.show(home, "wel_card");
            }
            else if(mt==f1m2)
            {
                String str=f1m2.getText();
                if(str.equalsIgnoreCase("Login"))
                {
                    CL.show(CT, "home");
                    CL2.show(home, "lgn_card");
                }
                else
                {
                    f1m1.setText("Login");
                    f2.setEnabled(false);
                    f3.setEnabled(false);
                    wel.jButton1.setVisible(true);
                    CL.show(CT, "home");
                    CL2.show(home, "wel_card");
                }
            }
          else if(mt==f2m1n1)
            {
                CL.show(CT,"ad_card");
            }
            else if(mt==f2m1n2)
            {
                CL.show(CT, "ac_card");
            }
            else if(mt==f2m2)
            {
                CL.show(CT, "Sa_card");
            }
            else if(mt==f2m3)
            {
                CL.show(CT, "sa_card");
            }
            else if(mt==f2m4)
            {
                CL.show(CT, "ec_card");
            }
             else if(mt==f3m1)
            {
                CL.show(CT, "im_card");
            }
            else if(mt==f3m2)
            {
                CL.show(CT, "si_card");
            }
            else if(mt==f3m3)
            {
                CL.show(CT, "ei_card");
            }
            else if(mt==f3m4)
            {
                CL.show(CT, "it_card");
            }
            else if(mt==f3m5)
            {
                CL.show(CT, "d_card");
            }
            else if(mt==f1m3)
            {
                System.exit(0);
            }
        }
    }
    public static void main(String []args)
    {
        Warehouse obj=new Warehouse();
        obj.setSize(700,700);
        obj.setVisible(true);
    }
}
