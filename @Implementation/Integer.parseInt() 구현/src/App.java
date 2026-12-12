public class App {
    public static int parseInt(String str){
        if(str == null || str.isEmpty()){
            throw new NumberFormatException();
        }

        int i=0;
        int sign=1;
        long result = 0;

        if(str.charAt(0)=='-'){
            sign = -1;
            i++;
        }else if(str.charAt(0)=='+'){
            sign = 1;
            i++;
        }

        // 입력으로 부호만 들어온 경우
        if(i == str.length()){
            throw new NumberFormatException();
        }

        while(i < str.length()){
            char c = str.charAt(i++);

            if(c<'0' || c>'9'){
                throw new NumberFormatException();
            }

            result = result*10 + (c-'0');
            long signed = result * sign;

            if(signed > Integer.MAX_VALUE || signed < Integer.MIN_VALUE){
                throw new NumberFormatException();
            }
        }
        
        return (int)(result * sign);
    }

    public static void main(String[] args) throws Exception {
        System.out.println(Integer.parseInt("-10")+"good");
    }
}
