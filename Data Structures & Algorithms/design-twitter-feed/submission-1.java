class Twitter {

    private static int timestamp=0;
    private static class Tweet{
        int id;
        int time;
        Tweet next;

        Tweet(int id, int time){
            this.id=id;
            this.time=time;
        }

    }
    private final Map<Integer, Set<Integer>> followMap;
    private final Map<Integer, Tweet> tweetMap;

    public Twitter() {
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet newTweet = new Tweet(tweetId, timestamp++);
        newTweet.next = tweetMap.get(userId);
        tweetMap.put(userId,newTweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>();
        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>((a,b) -> b.time-a.time);

        if(tweetMap.containsKey(userId)){
            maxHeap.offer(tweetMap.get(userId));
        }
        Set<Integer> followees = followMap.getOrDefault(userId, Collections.emptySet());
        for(int followeeid : followees){
            if(followeeid != userId && tweetMap.containsKey(followeeid)){
                maxHeap.offer(tweetMap.get(followeeid));
            }
        }
        while(!maxHeap.isEmpty() && feed.size()<10){
            Tweet latest = maxHeap.poll();
            feed.add(latest.id);
            if (latest.next != null) {
                maxHeap.offer(latest.next);
            }
        }
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId == followeeId) return;
        followMap.computeIfAbsent(followerId, k->new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = followMap.get(followerId);
        if(followees != null){
            followees.remove(followeeId);
        }
    }
}
