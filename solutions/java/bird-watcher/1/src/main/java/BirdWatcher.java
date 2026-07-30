
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int[] lame = {0,2,5,3,7,8,4};
        BirdWatcher birdsLastWeek = new BirdWatcher(lame);
        System.out.println(">>> " + birdsLastWeek);
         
        return birdsLastWeek.birdsPerDay;
    }

    public int getToday() {
        return this.birdsPerDay[this.birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        this.birdsPerDay[this.birdsPerDay.length - 1] += 1;
    }

    public boolean hasDayWithoutBirds() {     
        for( int num : this.birdsPerDay){
            if( num == 0 ){
                return true;
            }
        }
            
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int totalBirds = 0;
        int counter = numberOfDays;
        if( numberOfDays >= this.birdsPerDay.length ){
            counter = this.birdsPerDay.length;
        }
        for( int num = 0 ; num < counter ; num++ ){
            totalBirds += this.birdsPerDay[num];
        }
        return  totalBirds;
    }

    public int getBusyDays() {
        int busyDays = 0; 
 
        for( int num : this.birdsPerDay){
            if( num >= 5 ){
                busyDays++;
            }
        }
        return busyDays;
    }
}
