
public class FactorialNumber {

  //Iterative solution
  //Time complexity is BigO of n as loop traverse for n times
  //Auxilary space is theata 1
  static int facto(int n){
    int res = 1;
    for(int i=2; i<=n; i++){
      res = res * i;
    }
    return res;
  }

  //Recursive solution
  //Time complexity is BigO of n but taking theata of n auxilary space
  static int fact(int n){
    if(n == 0){
      return 1;
    }
    return n * fact(n - 1);
  }
  public static void main(String[] args) {

  }
}
