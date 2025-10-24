//Count digits in the number and tell the complexity of the algorithim
public class CountDigits {

  //Time complexity of this algorithim is theta of d
  //Coz loop runs = number of digits
  static int countDigits(int n){
    int res = 0;
    while(n > 0){
      n = n/10;
      res++;
    }
    return res;
  }
  public static void main(String[] args) {
    int digits = countDigits(299);
    System.out.println(digits);
  }
}
