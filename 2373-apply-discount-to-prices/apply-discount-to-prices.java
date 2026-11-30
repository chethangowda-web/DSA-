class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] words = sentence.split(" ");
        StringBuilder sb = new StringBuilder();

        for(String word : words){
            if(word.startsWith("$") && word.length() > 1){
                String num = word.substring(1);
                boolean valid = true;

                for(char c : num.toCharArray()){
                    if(!Character.isDigit(c)){
                        valid = false;
                        break;
                    }
                }

                if(valid){
                    double price  = Double.parseDouble(num);

                    double newPrice = price * (100 - discount) / 100.0;

                    word = "$" + String.format("%.2f" , newPrice);
                }
            }
            sb.append(word).append(" ");
        }
        return sb.toString().trim();
    }
}