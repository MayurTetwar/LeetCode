class Twitter {
    Queue<int[]>[] tweets;
    List<Integer>[] friends;
    int Id;
    public Twitter() {
        tweets=new LinkedList[501];
        friends=new ArrayList[501];
        for(int i = 0; i < 501; i++){
            tweets[i]=new LinkedList<>();
            friends[i]=new ArrayList<>();
            friends[i].add(i);
        }
        Id = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        Id++;
        Queue<int[]> currTweet=tweets[userId];
        if(currTweet.size()==10)currTweet.poll();
        currTweet.add(new int[]{Id,tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> friend=friends[userId];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        for(int fri:friend){
            for(int[] tweet:tweets[fri]){
                pq.add(tweet);
                if(pq.size()==11)pq.poll();
            }
        }
        // System.out.println(pq);
        List<Integer> ans=new ArrayList<>();
        while(!pq.isEmpty()){
            ans.add(pq.poll()[1]);
        }
        Collections.reverse(ans);
        return ans;
    }
    
    public void follow(int followerId, int followeeId) {
        if(friends[followerId].contains(followeeId))return;
        friends[followerId].add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Integer followeeIdInt=followeeId;
        friends[followerId].remove(followeeIdInt);
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */