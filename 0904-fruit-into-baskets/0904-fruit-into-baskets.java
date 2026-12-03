class Solution {
    public int totalFruit(int[] fruits) {
         Map<Integer, Integer> map = new HashMap<>();
        int left = 0, maxFruit = 0;
        for (int i = 0; i < fruits.length; i++) {
            map.merge(fruits[i], 1, Integer::sum);
            while (map.size() > 2) {
                map.put(fruits[left], map.get(fruits[left]) - 1);
                IO.println(map.get(left));
                if (map.get(fruits[left]) == 0) {
                    map.remove(fruits[left]);
                }
                left++;
            }
            maxFruit = Math.max(maxFruit, i-left+1);
        }
        IO.println("map " + map);
        return maxFruit;
    }
}