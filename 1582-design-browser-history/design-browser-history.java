class BrowserHistory {

    class Node {
        Node next;
        Node prev;
        String url;
        Node(){}
    }

    Node curr;

    public BrowserHistory(String homepage) {
        curr = new Node();
        curr.url = homepage;
    }
    
    public void visit(String url) {
        Node temp = new Node();
        temp.url = url;
        temp.prev = curr;
        curr.next = temp;
        curr = temp;
    }
    
    public String back(int steps) {
        while(curr.prev != null && steps > 0) {
            curr = curr.prev;
            steps--;
        }
        return curr.url;
    }
    
    public String forward(int steps) {
        while(curr.next != null && steps > 0) {
            curr = curr.next;
            steps--;
        }
        return curr.url;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */