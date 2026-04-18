import java.sql.*;

public class JavaToSql{

    private String url="jdbc:mysql://localhost:3306/banksdatabase?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private String sqlUserName="root";
    private String sqlPassword="12345670";

    public boolean checkLogin(String accountNumber,String password,DataBase db){

        try{
            Connection con=DriverManager.getConnection(this.url,this.sqlUserName,this.sqlPassword);
            String query="SELECT * FROM user_bank_info WHERE account_number= ? AND password= ?";

            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,accountNumber);
            ps.setString(2,password);

            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                System.out.println("LOGIN SUCCESSFULL");
                con.close();
                setSqlUserInfo(accountNumber,db,rs.getString("user_id"));
                return true;
            }
            else{
                System.out.println("LOGIN FAILED");
                return false;
            }
        }
        catch(Exception e){
            System.out.println(e);
            return false;
        }
    }


    public void setSqlUserInfo(String accountNumber,DataBase db,String userId){

        try{
            Connection con=DriverManager.getConnection(this.url,this.sqlUserName,this.sqlPassword);
            String query="SELECT * FROM user_info WHERE user_id=?";

            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,userId);

            String name=null;
            String phoneNumber=null;
            String email=null;
            int age=0;

            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                name=rs.getString("name");
                phoneNumber=rs.getString("phone_number");
                email=rs.getString("email");
                age=rs.getInt("age");

                db.setLoginData(userId,name,phoneNumber,email,age);
                userBankInfo(accountNumber,db);
            }
            else{
                System.out.println("No Data Found");
            }

            rs.close();
            ps.close();
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }  
    }


    public void userBankInfo(String accountNumber,DataBase db){

        try{
            Connection con=DriverManager.getConnection(url,sqlUserName,sqlPassword);
            String query="SELECT * FROM user_bank_info WHERE account_number=?";

            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,accountNumber);

            String accountType=null;
            double balance=0.0;

            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                accountType=rs.getString("account_type");
                balance=rs.getDouble("balance");

                db.setUserBankInfo(accountType,balance);
            }
            else{
                System.out.println("No data Found");
            }

            rs.close();
            ps.close();
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }


    public boolean saveToSqlUserInfo(String userId,String name,String phoneNumber,String email,int age){
        try{
            Connection con=DriverManager.getConnection(this.url,this.sqlUserName,this.sqlPassword);

            String query="INSERT INTO user_info(user_id,name,phone_number,email,age) VALUES(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);

            ps.setString(1,userId);
            ps.setString(2,name);
            ps.setString(3,phoneNumber);
            ps.setString(4,email);
            ps.setInt(5,age);
            ps.executeUpdate();

            ps.close();
            con.close();
            return true;
        }
        catch(Exception e){
            System.out.println(e);
            return false;
        }
    }
    
    public boolean saveToSqlUserBankInfo(String userId,String accountNumber,String accountType,double balance,String password){
        try{
            Connection con=DriverManager.getConnection(this.url,this.sqlUserName,this.sqlPassword);

            String query="INSERT INTO user_bank_info(user_id,account_number,account_type,balance,password) VALUES(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);

            ps.setString(1,userId);
            ps.setString(2,accountNumber);
            ps.setString(3,accountType);
            ps.setDouble(4,balance);
            ps.setString(5,password);
            ps.executeUpdate();

            ps.close();
            con.close();
            return true;
        }
        catch(Exception e){
            System.out.println(e);
            return false;
        }
    }

    public void saveToSqlTransitionInfo(String accountNumber,String transitionId,double amount,String transitionType,double balance){
        Connection con=null;
        try{
            con=DriverManager.getConnection(this.url,this.sqlUserName,this.sqlPassword);
            con.setAutoCommit(false);

            String query1="INSERT INTO transition_info(account_number,transition_id,amount,transition_type) VALUES(?,?,?,?)";
            PreparedStatement ps1=con.prepareStatement(query1);
            ps1.setString(1,accountNumber);
            ps1.setString(2,transitionId);
            ps1.setDouble(3,amount);
            ps1.setString(4,transitionType);
            ps1.executeUpdate();

            String query2="UPDATE user_bank_info SET balance=? WHERE account_number=?";
            PreparedStatement ps2=con.prepareStatement(query2);
            ps2.setDouble(1,balance);
            ps2.setString(2,accountNumber);
            ps2.executeUpdate();

            con.commit();
            ps1.close();
            ps2.close();
            con.close();
        }
        catch(Exception e){
            try{
                if(con!=null){
                    con.rollback();
                }
            }
            catch(Exception ex){
                System.out.println(ex);
            }
            System.out.println("Failed To Save Data Try Again");
        }
    }
}