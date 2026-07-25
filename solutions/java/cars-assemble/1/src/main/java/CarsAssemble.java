public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double successRate = 0.00;
        if(speed < 5){
            successRate = 1.00;
        } else if( speed > 4 && speed < 9){
            successRate = 0.90;
        }else if( speed == 9){
            successRate = 0.80;
        }else if( speed == 10){
            successRate = 0.77;
        }else{
            successRate = 0.00;
        }

        return (double) speed * successRate *221;
    }

    public int workingItemsPerMinute(int speed) {
        double carsPerHour = productionRatePerHour(speed);

        return (int) carsPerHour/60;
    }
}
