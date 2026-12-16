public class GiaDien {
    public int GiaDien(int kwh ){
        if(kwh<0){
            throw new IllegalArgumentException("số kwh phải lớn hơn 0");
        }
        if (kwh >=0 && kwh<=50 ){
            return 1800;
        }
        else if(kwh >=51&& kwh<=100 ){
            return 2000;
        }
        else{
            return 2500;
        }
    }
}
