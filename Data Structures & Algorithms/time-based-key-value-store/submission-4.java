class TimeMap {
    class Entry{
        int timestamp;
        String value;
        Entry(int timestamp, String value){
            this.timestamp=timestamp;
            this.value=value;
        }
    }

    Map<String, List<Entry>> map;
    public TimeMap() {
        map = new HashMap<>();
        
    }
    
    public void set(String key, String value, int timestamp) {
        Entry e = new Entry(timestamp, value);
        if(map.containsKey(key)){
            map.get(key).add(e);
        } else{
            List<Entry> tList = new ArrayList<>();
            tList.add(e);
            map.put(key,tList);
        }
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))
            return "";
        List<Entry> tList = map.get(key);
        String result = "";

        int l=0, r=tList.size()-1;
        while(l<=r){
            int m = (l+r)/2;
            if(tList.get(m).timestamp <= timestamp){
                result= tList.get(m).value;
                l=m+1;
            }
            else
                r=m-1;
        }
        return result;
    }
}
