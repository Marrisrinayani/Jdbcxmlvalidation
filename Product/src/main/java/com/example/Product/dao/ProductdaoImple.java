package com.example.Product.dao;

import com.example.Product.connection.DatabaseConnection;
import com.example.Product.entity.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductdaoImple implements Productdao{
    @Override
    public List<Product> findAll(){
        List<Product>plist=new ArrayList<>();
        String sql="Select * from Product";
        try(Connection con= DatabaseConnection.getConnection();){
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Product p=mapToProduct(rs);
                plist.add(p);
            }
        } catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    private Product mapToProduct(ResultSet rs) throws SQLException {
        Product p=new Product();
        p.setPid(rs.getInt("Pid"));
        p.setPname(rs.getString("Pname"));
        return p;

    }
    @Override
    public Product findById(int pid) {
        String sql = "SELECT * FROM Product WHERE Pid = ?";
        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, pid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Product p = new Product();
                p.setPid(rs.getInt("Pid"));
                p.setPname(rs.getString("Pname"));
                return p;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null; // if not found
    }


    @Override
    public void addProduct(Product p) {
        try (Connection con = DatabaseConnection.getConnection();) {
            String sql = "insert into Product(Pid,Pname)values (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, p.getPid());
            ps.setString(2, p.getPname());
            int rowsAffected = ps.executeUpdate();
            System.out.println(rowsAffected + " row(s) affected");
        }
        catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void update(Product p) {
        try(Connection con=DatabaseConnection.getConnection();){
            String sql="update Product set Pname=? where Pid=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,p.getPname());
            ps.setInt(2,p.getPid());
            int rowsAffected=ps.executeUpdate();
            System.out.println(rowsAffected+" row(s) affected");
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int Pid) {
        try(Connection con=DatabaseConnection.getConnection();){
            String sql="delete from Product where Pid=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,Pid);
            int rowsAffected=ps.executeUpdate();
            System.out.println(rowsAffected+" row(s) deleted");
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean sortByName()
    {
        try(Connection con=DatabaseConnection.getConnection();){
            String sql="Select * from Product order by Pname asc";
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Product p=mapToProduct(rs);
                System.out.println(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public boolean productExists(int Pid) {
        try(Connection con=DatabaseConnection.getConnection();){
            String sql="Select * from Product where Pid=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,Pid);
            ResultSet rs=ps.executeQuery();
            if(rs.next())
            {
                return true;
            }
        } catch(SQLException e)
        {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public boolean ContainsLike(char c) {
        try(Connection con=DatabaseConnection.getConnection();){
            String sql="SELECT * FROM Product WHERE Pname LIKE  ?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,"%"+c);
            ResultSet rs=ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}