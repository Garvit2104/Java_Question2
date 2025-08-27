public class ClockAngle {
    public static int getAngle(int hh, int mm){
        if(hh >= 12){
            hh = hh-12;
        }
        double hAngleIn1Min = 0.5;   
        double mAngleIn1Min = 6;
        double hAngleIn1Hour = 30; 
        
        hh = (int)(hAngleIn1Min*mm) + (int)(hh*hAngleIn1Hour);  // 180
        mm = (int)mAngleIn1Min*mm;  //  0 
        int angle = Math.max(hh-mm, mm-hh);
        if(angle>180)
            return 360-angle;
        return angle;
        
    }

    public static void main(String[] args) {
        int hour = 2;
        int minute = 50;

        System.out.println(getAngle(hour, minute));
        
    }
}
