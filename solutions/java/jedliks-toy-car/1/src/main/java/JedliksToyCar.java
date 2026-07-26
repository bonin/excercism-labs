public class JedliksToyCar {
    private int distance = 0;
    private int batteryPower = 100;
    
    public static JedliksToyCar buy() {
        JedliksToyCar car = new JedliksToyCar();

        return car;
    }

    public String distanceDisplay() {
        String currentDistance = Integer.toString(distance);
        return "Driven " + currentDistance + " meters";
    }

    public String batteryDisplay() {
        String message = "";
        if(batteryPower == 0){
            message = "Battery empty";
        }else{
            String currentBattery = Integer.toString(batteryPower);
            message = "Battery at " + currentBattery + "%";
        }
        return message;
    }

    public void drive() {
        if(batteryPower == 0){
            return;                    
        }else{
            distance += 20;
            batteryPower--;
        }
    }
}
