//Same from both sides
//78987 like this
public class PalindromeNumber {

  //Time complexity of the Algo
  //Theata(d) as we traverse through the digits
  static boolean reverese(int n){
    int temp = n;
    int rev = 0;
    while(temp != 0){
      int lastDigit = temp % 10;
      rev = rev * 10 + lastDigit;
      temp = temp/10;
    }
    if(rev == n){
      return true;
    }
    return false;
  }
  public static void main(String[] args) {
    if(reverese(45454)){
      System.out.println("Number is palindrome");
    }else{
      System.out.println("Not palindrome");
    }
  }
}
