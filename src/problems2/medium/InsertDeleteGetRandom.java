package problems2.medium;

public class InsertDeleteGetRandom {

    //https://leetcode.com/problems/insert-delete-getrandom-o1/

    // key - value, val - index of
    java.util.Map<Integer, Integer> map;
    java.util.ArrayList<Integer> list;

    public InsertDeleteGetRandom() {
        this.map = new java.util.HashMap<>();
        this.list = new java.util.ArrayList<>();
    }

    public boolean insert(int val) {
        if(map.containsKey(val)){
            //map.put(val, list.size());
            //list.remove(map.get(val));
            //list.add(val);
            return false;
        }else{
            map.put(val, list.size());
            list.add(val);
            return true;
        }
    }

    public boolean remove(int val) {
        if(!map.containsKey(val)){
            return false;
        }

        //index of the element we want to remove
        int index = map.get(val);

        //put last element to the placeof the VAL both in Map and in the List
        int lastEl = list.get(list.size() -1);
        list.set(index, lastEl);
        map.put(lastEl, index);


        list.remove(list.size() -1);
        map.remove(val);
        return true;

    }

    public int getRandom() {

        int randomIndex = (int) (Math.random() * list.size());
        return list.get(randomIndex);
    }

}
