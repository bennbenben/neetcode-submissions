class Solution {
  public int ladderLength(String beginWord, String endWord, List<String> wordList) {
    if (!wordList.contains(endWord)) {
      return 0;
    }
    
    // initialize the queue
    Queue<String> queue = new LinkedList<String>();
    queue.offer(beginWord);
    int levelLength;
    
    Set<String> visited = new HashSet<String>();
    visited.add(beginWord);
    Set<String> unvisited = new HashSet<String>(wordList);
    int level = 0;
    
    while (!queue.isEmpty()) {
      levelLength = queue.size();
      level += 1;
      for (int i=0; i<levelLength; i++) {
        unvisited.removeAll(visited);
        String word = queue.poll();
        List<String> neighbourWords = this.find1CharDiffWords(word, unvisited);     
        for (String neighbourWord : neighbourWords) {
          if (endWord.equals(neighbourWord)) {
            return level+1; // exit when a valid path exists
          }
          queue.offer(neighbourWord);
          visited.add(neighbourWord);
        }
      }
    }
    
    return 0;
  }

  private List<String> find1CharDiffWords(String word, Set<String> unvisited) {
    List<String> neighbouringWordsList = new ArrayList<String>();
    for (String unvisitedWord : unvisited) {
      if (this.oneCharDiffWord(word, unvisitedWord)) {
        neighbouringWordsList.add(unvisitedWord);
      }
    }
    return neighbouringWordsList;
  }
  
  private boolean oneCharDiffWord(String wordA, String wordB) {
    int charDiff = 0;
    
    for (int i=0; i<wordA.length(); i++) {
      if (wordA.charAt(i) != wordB.charAt(i)) {
        charDiff += 1;
      }
    }
    
    if (charDiff==1) {
      return true;
    } else {
      return false;
    }
  }
}
