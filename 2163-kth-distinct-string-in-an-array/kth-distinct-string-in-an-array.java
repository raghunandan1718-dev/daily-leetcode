class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String,Integer> hmap = new HashMap<>();

        for(String n : arr){
            hmap.put(n,hmap.getOrDefault(n,0)+1);
        }
        int dist_count = 0;

        for(String n : arr){
           if(hmap.get(n) == 1){
            dist_count ++;
           

           if(dist_count == k){
            return n;
           }
        }

        }
        return "";
    }
}