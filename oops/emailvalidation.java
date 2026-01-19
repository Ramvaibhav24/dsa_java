package oops;
class email{
    String emid;
    email(String emid){

        this.emid=emid;
    }
    public boolean validate(){
        int cat=0;
        int cdt=0;
        for(int i=0;i<emid.length();i++){
            char ch=emid.charAt(i);
            if(ch=='@'){
                cat=1;
            }
            if(ch=='.'){
                cdt=1;
            }
        }
        return cat==1&&cdt==1;
    }
}

public class emailvalidation {
    public static void main(String[] args) {
        email em=new email("chhabraramvaibhav@gmail.com");
        System.out.println(em.validate());
    }
    
}
