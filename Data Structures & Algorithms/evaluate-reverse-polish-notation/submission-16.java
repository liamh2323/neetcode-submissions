class Solution {

    public int evalRPN(String[] tokens) {
        ArrayDeque<String> stack = new ArrayDeque<>();
        for(String s : tokens){
            int num1;
            int num2;
            if(isNumeric(s)){
                stack.addLast(s);
            }
            else switch(s){

                case("*"):
                    num1 = Integer.parseInt(stack.removeLast());
                    num2 = Integer.parseInt(stack.removeLast());
                    stack.addLast(String.valueOf(num1 * num2));
                    break;

                case("/"):
                    num1 = Integer.parseInt(stack.removeLast());
                    num2 = Integer.parseInt(stack.removeLast());
                    stack.addLast(String.valueOf(num2/num1));
                    break;

                case("+"):
                    num1 = Integer.parseInt(stack.removeLast());
                    num2 = Integer.parseInt(stack.removeLast());
                    stack.addLast(String.valueOf(num1 + num2));
                    break;

                case("-"):
                    num1 = Integer.parseInt(stack.removeLast());
                    num2 = Integer.parseInt(stack.removeLast());
                    stack.addLast(String.valueOf(num2-num1));
                    break;
                
                default:
            }
        }
        return Integer.parseInt(stack.removeLast());
    }

    // Source - https://stackoverflow.com/a/1102916
// Posted by CraigTP, modified by community. See post 'Timeline' for change history
// Retrieved 2026-12-24, License - CC BY-SA 4.0

public static boolean isNumeric(String str) { 
  try {  
    Double.parseDouble(str);  
    return true;
  } catch(NumberFormatException e){  
    return false;  
  }  
}

}
