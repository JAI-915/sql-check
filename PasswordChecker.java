public class PasswordChecker{
    
    private String password;

    public int passCheck(String password){
        this.password=password;
        boolean len=false;
        boolean upper=false;
        boolean lower=false;
        boolean num=false;
        boolean specialChar=false;

        System.out.println("");
        
        if((this.password).length()>=8){
            len=true;
        }
        for(int i=0;i<(this.password).length();i++){
            if(Character.isUpperCase((this.password).charAt(i))){
                upper=true;
            }
            if(Character.isLowerCase((this.password).charAt(i))){
                lower=true;
            }
            if(Character.isDigit((this.password).charAt(i))){
                num=true;
            }
            if(!(Character.isLetterOrDigit((this.password).charAt(i)))){
                specialChar=true;
            }
        }
        boolean array[]={len,upper,lower,num,specialChar};
        int rank=5;
        for(int i=0;i<5;i++){
            if(array[i]==false){
                rank=(rank-1);
            }
        }
        System.out.println("The rank of your password is: "+rank+"/5");
        System.out.println("");

        if(rank==5){
            System.out.println("Greate your password is pretty strong");
            System.out.println("");
        }
        else{
            System.out.println("Your pasword is not that much strong");
            System.out.println("Follow these steps to make your password strong");
            System.out.println("");
            if(array[0]==false){
                System.out.println("Your password is less then 8 characters .So add more characters");
            }
            if(array[1]==false){
                System.out.println("Your password has no uppercase letter .So add at least one uppercase letter");
            }
            if(array[2]==false){
                System.out.println("Your password has no lowercase letter .So add at least one lowercase letter");
            }
            if(array[3]==false){
                System.out.println("Your password has no number .So add at least one number");
            }
            if(array[4]==false){
                System.out.println("Your password has no special character .So add at least one special character");
            }
            System.out.println("");
        }
        
        return rank;

    }
}