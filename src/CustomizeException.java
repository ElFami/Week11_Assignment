import javax.naming.AuthenticationException;

public class CustomizeException {
    public static void main(String[] args) {
        try{
            int[] arr = new int[4];
            int i = arr[4];
        }
        catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
