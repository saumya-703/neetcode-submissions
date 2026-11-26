class MyHashSet {
    List<Integer> ll;
    public MyHashSet() {
        ll= new ArrayList<>();
    }
    
    public void add(int key) {
        boolean contain=false;
        for(Integer i:ll){
            if(i==key){
                contain=true;
            }
        }
        if(!contain){
        ll.add(key);
        }
    }
    
    public void remove(int key) {
        ll.remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        for(Integer i:ll){
            if(key==i) return true;
        }
        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */