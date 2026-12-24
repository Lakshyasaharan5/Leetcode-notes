class BusBooking {
    /**
        0 0 0 0 0
        0 0 0 0 1
        0 0 0 0 2
        0 0 0 0 3
        0 0 0 0 4
        0 0 0 0 5 
        0 0 0 0 6
        0 0 0 1 7

        total = 1
        seats = 1

     */
    int[][] seatMap;
    int totalTime = 0;
    int booked = 0;
    public BusBooking(int n) {
        seatMap = new int[n + 1][4];
    }
    
    public void toggle(String seat) {
        int i = Integer.parseInt(seat.substring(1));
        int j = seat.charAt(0) - 'A';
        if (seatMap[i][j] > 0) {
            totalTime -= seatMap[i][j];
            booked--;
            seatMap[i][j] = 0;
        } else {
            if (j == 0) {
                seatMap[i][j] = (seatMap[i][j + 1] > 0 ? 3 : 1);
            } else if (j == 3) {
                seatMap[i][j] = (seatMap[i][j - 1] > 0 ? 3 : 1);
            } else {
                seatMap[i][j] = 1;
            }
            totalTime += seatMap[i][j];
            booked++;
        }
    }
    
    public int getTotalTime() {
        return totalTime;
    }
    
    public int getMinTime() {
        return booked;
    }
}

/**
 * Your BusBooking object will be instantiated and called as such:
 * BusBooking obj = new BusBooking(n);
 * obj.toggle(seat);
 * int param_2 = obj.getTotalTime();
 * int param_3 = obj.getMinTime();
 */