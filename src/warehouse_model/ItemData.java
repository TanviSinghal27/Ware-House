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
public class ItemData {
    String name,desc,type,quantity;

    public ItemData() {
    }

    public ItemData(String name, String desc, String type, String quantity) {
        this.name = name;
        this.desc = desc;
        this.type = type;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    
    public String itemdata()
    {
        String msg="";
        try
        {
            MyLib obj=new MyLib();
            Connection cn=obj.create_connection();
            String sql="insert into item_data values(?,?,?,?)";
            PreparedStatement p1=cn.prepareStatement(sql);
            p1.setString(1,getName() );
            p1.setString(2,getDesc() );
            p1.setString(3,getType() );
            p1.setString(4,getQuantity());
            System.out.println(""+quantity);
            int a=p1.executeUpdate();
            if(a==1)
            {
                msg="Data saved";
            }
            else
            {
                msg="Unable to save data";
            }
            
            
        }
        catch(Exception e)
        {
            msg="Error:Unable to take data"+e.getMessage();
        }
        return msg;
    }
    
}
