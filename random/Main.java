class Main{
    static String sortString(String stringWords){
        char[] charArr = stringWords.toCharArray();
        java.util.Arrays.sort(charArr);
        return new String(charArr);
    }

    public static void main(String[] args){
        String stringWords = "hebvieuoeh";
        String sortedStringWords = sortString(stringWords);

        System.out.println(sortedStringWords);    
    }
}