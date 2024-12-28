// class Solution {
//     public int evalRPN(String[] tokens) {
//         Stack<Integer> st = new Stack<>();

//         for (String t: tokens){
//             if(t.equals("+") || t.equals("-") || t.equals("*")|| t.equals("/")){
//                 int b = st.pop();
//                 int a = st.pop();

//                 if(t.equals("+")){
//                     st.push(a+b);
//                 }
//                 if(t.equals("-")){
//                     st.push(a-b);
//                 }
//                 if(t.equals("*")){
//                     st.push(a*b);
//                 }
//                 if(t.equals("/")){
//                     st.push(a/b);
//                 }
//             }
//             else{
//                 st.push(Integer.parseInt(t));
//             }
//         }

//         return st.pop();
//     }
// }

class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for (String t: tokens){
            int a;
            int b;
            switch(t) {
                case "+":
                b = st.pop();
                a = st.pop();
                st.push(a+b);
                break;
                
                case "*":
                b = st.pop();
                a = st.pop();
                st.push(a*b);
                break;

                case "-":
                b = st.pop();
                a = st.pop();
                st.push(a-b);
                break;

                case "/":
                b = st.pop();
                a = st.pop();
                st.push(a/b);
                break;

                default:
                st.push(Integer.parseInt(t));

            }
        }  
        return st.pop();  
    }
}