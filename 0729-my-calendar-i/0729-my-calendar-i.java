class MyCalendar {

    /**
             7-9 4-5 1-3

              h-[1,3]-[4,5]-[7,9]-t

             1 2 3 4 5 6 7 8 9
                         -----
                   ---
             -----

             TreeSet
             higher, lower, ceil, floor
     */
    private class Event {
        int s;
        int e;
        Event(int s, int e) {
            this.s = s;
            this.e = e;
        }
    }
    TreeSet<Event> sorted = new TreeSet<>((a, b) -> a.s - b.s);
    public MyCalendar() {
        
    }
    
    public boolean book(int startTime, int endTime) {
        Event event = new Event(startTime, endTime);
        Event floor = sorted.floor(event);
        if (floor != null && floor.e > event.s) return false;
        Event ceil = sorted.ceiling(event);
        if (ceil != null && ceil.s < event.e) return false;
        sorted.add(event);
        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */