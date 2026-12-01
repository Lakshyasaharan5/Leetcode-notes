class Solution {
    /**
        10,ny   20,se   80,ny

        alice, alice
        20,     50
        800,    100
        mtv,    beijing
    
     */
    public List<String> invalidTransactions(String[] transactions) {
        int n = transactions.length;
        String[] names = new String[n];
        int[] time = new int[n];
        int[] amount = new int[n];
        String[] city = new String[n];
        
        for (int i = 0; i < n; i++) {            
            String[] transArr = transactions[i].split(",");
            names[i] = transArr[0];
            time[i] = Integer.parseInt(transArr[1]);
            amount[i] = Integer.parseInt(transArr[2]);
            city[i] = transArr[3];            
        }

        boolean[] invalid = new boolean[n];
        for (int i = 0; i < n; i++) {         
            if (amount[i] > 1000) {
                invalid[i] = true;
            }    
            for (int j = i + 1; j < n; j++) {
                if (!names[i].equals(names[j])) {
                    continue;
                }
                if (!city[i].equals(city[j]) && Math.abs(time[j] - time[i]) <= 60) {
                    invalid[i] = true;
                    invalid[j] = true;
                }
            }
        }

        List<String> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (invalid[i]) {
                res.add(transactions[i]);
            }
        }
        return res;
    }
}