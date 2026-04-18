import java.util.Scanner;
import java.security.SecureRandom;

class DataBase{
    private String name;
    private String phoneNumber; 
    private String email;
    private int age;
    private String accountType;
    private String password;

    private String accountNumber;
    private String userId;
    private String transitionId;

    private double balance;
    private double deposit;
    private double withdraw;

    public void sendTheFinalData(JavaToSql jts){
        jts.saveToSqlUserInfo(this.userId,this.name,this.phoneNumber,this.email,this.age);
        jts.saveToSqlUserBankInfo(this.userId,this.accountNumber,this.accountType,this.balance,this.password);
    }

    public void setLoginData(String userId,String name,String phoneNumber,String email,int age){
        this.userId=userId;
        this.name=name;
        this.phoneNumber=phoneNumber;
        this.email=email;
        this.age=age;
    }
    public void setUserBankInfo(String accountType,double balance){
        this.accountType=accountType;
        this.balance=balance;
    }

    public void storeInputData(String name,String phoneNumber,String email,int age,String accountType,String password){
        this.name=name;
        this.phoneNumber=phoneNumber;
        this.email=email;
        this.age=age;
        this.accountType=accountType;
        this.password=password;
    }
    public void storeGenratedData(String accountNumber,String userId,String transitionId){
        this.accountNumber=accountNumber;
        this.userId=userId;
        // this.transitionId=transitionId;
    }
    public void storeProcessMoneyData(JavaToSql jts,double balance,double deposit,double withdraw,String transitionId,String code){
        this.balance=balance;
        this.deposit=deposit;
        this.withdraw=withdraw;
        this.transitionId=transitionId;
        if(code.equals("deposit")){
            jts.saveToSqlTransitionInfo(this.accountNumber,this.transitionId,this.deposit,code,this.balance);
        }
        else{
            jts.saveToSqlTransitionInfo(this.accountNumber,this.transitionId,this.withdraw,code,this.balance);
        }
        // print();
    }

    public String getAccountType(){
        return this.accountType;
    }
    public String getName(){
        return this.name;
    }
    public double getBalance(){
        return this.balance;
    }

    // public void print(){
    //     System.out.println(this.name);
    //     System.out.println(this.phoneNumber);
    //     System.out.println(this.email);
    //     System.out.println(this.age);
    //     System.out.println(this.accountType);
    //     System.out.println(this.password);
    //     System.out.println(this.accountNumber);
    //     System.out.println(this.userId);
    //     System.out.println(this.transitionId);
    //     System.out.println(this.balance);
    //     System.out.println(this.deposit);
    //     System.out.println(this.withdraw);
    // }
}


class Input{
    private String name;
    private String phoneNumber;
    private String email;
    private int age;
    private String accountType;
    private String password;

    public String getAccountType(){
        return this.accountType;
    }
    public String getName(){
        return this.name;
    }

    public boolean checkLoginSignin(Scanner sc,DataBase db,JavaToSql jts){
        while(true){
            System.out.print("Enter 1 for login 2 for signin: ");
            String value=sc.nextLine();
            if(value.equals("1")){
                System.out.print("Enter your account number: ");
                String accountNumber=sc.nextLine();
                System.out.print("Enter your password: ");
                String password=sc.nextLine();
                boolean check=jts.checkLogin(accountNumber,password,db);
                if(check==true){
                    // this.accountNumber=accountNumber;
                    this.password=password;
                    System.out.println("Data Fech Successfull");
                    return true;
                }
            }
            else if(value.equals("2")){
                userInput(sc,db);
                return false;
            }
            else{}
        }
    }

    public void userInput(Scanner sc,DataBase db){
        InputChecker ic=new InputChecker();
        while(true){
            System.out.print("Enter your name: ");
            this.name=sc.nextLine().trim();
            boolean value=ic.nameCheck(this.name);
            if(value==true){break;}
        }
        while(true){
            System.out.print("Enter your Phone Number: ");
            this.phoneNumber=sc.nextLine().trim();
            boolean value=ic.phoneNumberCheck(this.phoneNumber);
            if(value==true){break;}
        }
        while(true){
            System.out.print("Enter you Email: ");
            this.email=sc.nextLine().toLowerCase().trim();
            boolean value=ic.emailCheck(this.email);
            if(value==true){break;}
        }
        while(true){
            System.out.print("Enter your age: ");
            String age=sc.nextLine();
            boolean value=ic.ageCheck(age);
            if(value==true){
                this.age=Integer.parseInt(age);
                break;
            }
        }
        while(true){
            System.out.print("Enter 'C' if you want Current Account and Enter 'S' if you want Saving Account: ");
            this.accountType=sc.nextLine().toLowerCase().trim();
            boolean value=ic.accountTypeCheck(this.accountType);
            if(value==true){break;}
        } 
        while(true){
            System.out.print("Enter your Password: ");
            this.password=sc.nextLine().trim();
            boolean value=ic.passwordCheck(this.password);
            if(value==true){break;}
        }  
        db.storeInputData(this.name,this.phoneNumber,this.email,this.age,this.accountType,this.password);
    }
}


class InputChecker{
    public boolean nameCheck(String name){
        if(!name.isEmpty() && name.matches("[a-zA-Z\\s]+")){
            return true;
        }
        else{
            System.out.println("Enter A Proper Name");
            return false;
        }
    }
    public boolean phoneNumberCheck(String number){
        if(number.matches("\\d{10}")){
            return true;
        }
        else{
            System.out.println("Enter A Proper Phone Number");
            return false;
        }
    }
    public boolean emailCheck(String email){
        if(!email.isEmpty() && email.endsWith("@gmail.com")){
            return true;
        }
        else{
            System.out.println("Enter A Proper Email");
            return false;
        }
    }
    public boolean ageCheck(String age){
        try{
            if(!age.isEmpty() && Integer.parseInt(age)>=18){
                return true;
            }
            else{
                System.out.println("Your Age Must Be Above 18");
                return false;
            }
        }
        catch(Exception e){
            System.out.println("Enter A Proper Age");
            return false;
        }
    }
    public boolean accountTypeCheck(String accountType){
        if(accountType.equals("s") || accountType.equals("c")){
            return true;
        }
        else{
            System.out.println("Enter Correct Account Type");
            return false;
        }
    }
    PasswordChecker pc=new PasswordChecker();
    public boolean passwordCheck(String password){
        int rank=pc.passCheck(password);
        if(rank==5){
            return true;
        }
        else{
            return false;
        }
    }
}


class Genrater{
    private String accountNumber;
    private String userId;
    private String transitionId;

    public void callFunction(DataBase db,SecureRandom sr,Input in){
        accountNumberGenrater();
        userIdGenrater(sr,in);
        transitionIdGenrater(sr);
        System.out.println("Congratulations Your Account Is Now Ready");
        db.storeGenratedData(this.accountNumber,this.userId,this.transitionId);
    }

    public void accountNumberGenrater(){
        this.accountNumber=String.valueOf((long)(Math.random()*1_000_000_000));
        System.out.println("Your Account Number: "+this.accountNumber);
    }
    public void userIdGenrater(SecureRandom sr,Input in){
        String[] name=in.getName().split(" ");
        this.userId=name[0]+String.valueOf(sr.nextInt(100,1000))+"@TheLostTeam";
        System.out.println("Your UserId: "+this.userId);
    }
    public String transitionIdGenrater(SecureRandom sr){
        this.transitionId=String.valueOf(sr.nextLong(100_000_000_000L,1_000_000_000_000L));
        System.out.println("Your TransitionId: "+this.transitionId);
        return this.transitionId;
    }
}


class ProcessMoney{
    private double balance;
    private double deposit;
    private double withdraw;

    public void chosseFunction(Input in,DataBase db,Genrater ang,JavaToSql jts,SecureRandom sr){
        this.balance=db.getBalance();        

        Scanner sc=new Scanner(System.in);
        printInstructions();

        String value=db.getAccountType();
        if(value.equals("c")){
            currentAccountLogic(sc,db,ang,jts,sr);
        }
        else{
            savingAccountLogic(sc,db,ang,jts,sr);
        }
        // db.storeProcessMoneyData(this.balance,this.deposit,this.withdraw);
    }

    public void printInstructions(){
        System.out.println("Enter 1 to see current balance");
        System.out.println("Enter 2 to deposit");
        System.out.println("Enter 3 to withdraw");
        System.out.println("Enter 4 to Exit");
    }

    public void currentAccountLogic(Scanner sc,DataBase db,Genrater ang,JavaToSql jts,SecureRandom sr){
        while(true){
            String request=requestLogic(sc);
            if(request.equals("1")){balanceLogic();}
            else if(request.equals("2")){depositLogic(sc,db,ang,jts,sr);}
            else if(request.equals("3")){
                double withdraw=withdrawLogic(sc);
                if(this.balance-withdraw<(-10000)){
                    System.out.println("Sorry you can not withdraw "+withdraw+" Ruppes");
                    System.out.println("As your Total balance is: "+this.balance);
                }
                else{
                    this.withdraw=withdraw;
                    this.balance=this.balance-withdraw;
                    db.storeProcessMoneyData(jts,this.balance,this.deposit,this.withdraw,ang.transitionIdGenrater(sr),"withdraw");
                    System.out.println("Withdraw Successfull "+this.withdraw+"Ruppes has been Withdrawed");
                    System.out.println("Total Balance: "+this.balance);
                }
            }
            else{
                exitLogic();
                break;
            }
        }
    }

    public void savingAccountLogic(Scanner sc,DataBase db,Genrater ang,JavaToSql jts,SecureRandom sr){
        while(true){
            String request=requestLogic(sc);
            if(request.equals("1")){balanceLogic();}
            else if(request.equals("2")){depositLogic(sc,db,ang,jts,sr);}
            else if(request.equals("3")){
                double withdraw=withdrawLogic(sc);
                if(withdraw>(0.8*this.balance)){
                    System.out.println("Sorry you can not withdraw "+withdraw+" Ruppes");
                    System.out.println("As your Total balance is: "+this.balance);
                }
                else{
                    this.withdraw=withdraw;
                    this.balance=this.balance-withdraw;
                    db.storeProcessMoneyData(jts,this.balance,this.deposit,this.withdraw,ang.transitionIdGenrater(sr),"withdraw");
                    System.out.println("Withdraw Successfull "+this.withdraw+"Ruppes Withdrawed");
                    System.out.println("Total Balance: "+this.balance);
                }
            }
            else{
                exitLogic();
                break;
            }
        }
    }

    public String requestLogic(Scanner sc){
        while(true){
            System.out.print("Enter your request: ");
            String request=sc.nextLine();
            if(request.matches("[1-4]{1}")){
                return request;
            }
            else{
                System.out.println("Enter a valid request");
            }
        }
    }


    public void balanceLogic(){
        System.out.println("Your Current Balance is: "+this.balance);
    }
    public void depositLogic(Scanner sc,DataBase db,Genrater ang,JavaToSql jts,SecureRandom sr){
        while(true){
            System.out.print("Enter the Ammount that you want to Deposit: ");
            try{
                this.deposit=Math.abs(Double.parseDouble(sc.nextLine()));
                break;
            }
            catch(Exception e){
                System.out.println("Enter a number");
            }
        }
        this.balance=this.balance+this.deposit;
        db.storeProcessMoneyData(jts,this.balance,this.deposit,this.withdraw,ang.transitionIdGenrater(sr),"deposit");
        System.out.println("Deposit Successfull "+this.deposit+" Ruppes deposited");
        System.out.println("Total Balance: "+this.balance);
    }
    public double withdrawLogic(Scanner sc){
        while(true){
            System.out.print("Enter the Ammount that you want to Withdraw: ");
            try{
                double withdraw=Math.abs(Double.parseDouble(sc.nextLine()));
                return withdraw;
            }
            catch(Exception e){
                System.out.println("Enter a number");
            }
        }
    }      


    public void exitLogic(){
        System.out.println("You have exited Successfully");
    }
}


class Main{
    public static void main(String[] args){
        System.out.println("Welcome to your Bank");
        Scanner sc=new Scanner(System.in);
        SecureRandom sr=new SecureRandom();

        DataBase db=new DataBase();

        JavaToSql jts=new JavaToSql();

        Input in=new Input();
        boolean value=in.checkLoginSignin(sc,db,jts);

        Genrater ang=new Genrater();
        if(value==false){
            ang.callFunction(db,sr,in);
            db.sendTheFinalData(jts);
        }

        ProcessMoney pm=new ProcessMoney();
        pm.chosseFunction(in,db,ang,jts,sr);
    }
}