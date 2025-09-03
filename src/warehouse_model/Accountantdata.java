/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package warehouse_model;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author V
 */
public class Accountantdata {
    String name,address,contact,emp,des,email,pass,cpass;

    public Accountantdata() {
    }

    public Accountantdata(String name, String address, String contact, String emp, String des, String email, String pass) {
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.emp = emp;
        this.des = des;
        this.email = email;
        this.pass = pass;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmp() {
        return emp;
    }

    public void setEmp(String emp) {
        this.emp = emp;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getCpass() {
        return cpass;
    }

    public void setCpass(String cpass) {
        this.cpass = cpass;
    }
    public String savedata()
    {
        String msg="";
        try {
            MyLib obj=new MyLib();
            Connection cn=obj.create_connection();

            String s1=("insert into accountant values(?,?,?,?,?,?)");
            String s2=("insert into logindata values(?,?,?)");
            //create Statements
            PreparedStatement p1=cn.prepareStatement(s1);
            PreparedStatement p2=cn.prepareStatement(s2);
            //Replace ? with data
            p1.setString(1, getName());
            System.out.println(""+name);
            p1.setString(2, getAddress());
            System.out.println(""+address);
            p1.setString(3, getContact());
            System.out.println(""+contact);
            p1.setString(4,getEmp());
            p1.setString(5,getDes());
            p1.setString(6, getEmail());
            System.out.println(""+email);
            
            p2.setString(1, getEmail() );
            System.out.println(""+email);
            p2.setString(2, getPass());
            System.out.println(""+pass);
            p2.setString(3,"Accountant");

            int a=p1.executeUpdate();
            System.out.println("A"+a);
            
            
            int b=p2.executeUpdate();
            System.out.println("B"+b);
            
            if(a==1 &&b==1)
            {
                msg="Data saved and login successfully";
            }
            else if(a==1)
            {

                msg="Data Saved";
            }
            else if(b==2)
            {

                msg="Login successfully";
            }
            else
            {
                msg="Neither data saved nor login succesfully happened";
            }

            
        }
        catch (Exception e) {
            msg="Error: Problem in Admin "+e.getMessage();
        }
        return msg;
    }
    
}
