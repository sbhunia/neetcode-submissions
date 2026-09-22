class Twitter {
    
    Map<Integer,Set<Integer>> followingMap = new HashMap<>(); // user -> set of followed
    Map<Integer, List<Integer>> twitMap = new HashMap<>(); // user -> own twit list
    Map<Integer, Integer> twitTime = new HashMap<>(); // twitID -> time

    int time;

    public Twitter() {
        time=0;
    }

    void checkUser(int userId){
        if(!followingMap.containsKey(userId)){
            HashSet<Integer>following = new HashSet<>();
            following.add(userId);
            followingMap.put(userId,following);
            twitMap.put(userId, new ArrayList<>());
        }
    }
    
    public void postTweet(int userId, int tweetId) {
        checkUser(userId);
        List<Integer> twitList = twitMap.get(userId);
        twitList.add(tweetId);
        twitTime.put(tweetId, ++time);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        checkUser(userId);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            (a,b)-> Integer.compare(twitTime.get(b), twitTime.get(a))
        );

        for(int followeeId: followingMap.get(userId)){
            List<Integer> twitList = twitMap.get(followeeId);
            for(int twitID: twitList)
                maxHeap.offer(twitID);
        }
        List<Integer> twitList = new ArrayList<Integer>();
        for(int i=0; i<10 && (!maxHeap.isEmpty()); i++)
            twitList.add(maxHeap.poll());
        return twitList;
    }
    
    public void follow(int followerId, int followeeId) {
        checkUser(followerId);
        checkUser(followeeId);
    
        Set<Integer> following = followingMap.get(followerId);
        following.add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        checkUser(followerId);

        Set<Integer> following = followingMap.get(followerId);
        following.remove(followeeId);
    }
}
