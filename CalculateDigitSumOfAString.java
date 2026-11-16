class Solution {
    public String digitSum(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        while(sb.length() > k){
            StringBuilder subsb = new StringBuilder();
            int sum = 0, flag = 0;
            for(int i = 0 ; i < sb.length() ; i++){
                flag = 1;
                sum += sb.charAt(i) - '0';
                if((i+1) % k == 0){
                    subsb.append(sum);
                    sum = 0;
                    flag = 0;
                }
            }
            if(flag != 0){
                subsb.append(sum);
                sum = 0;
            }
            sb = subsb;
            System.out.println(sb);
        }
        return String.valueOf(sb);
    }
}
