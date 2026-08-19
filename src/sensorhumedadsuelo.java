import java.util.Random;

public class sensorhumedadsuelo extends sensor{
    private double humedadPtc;
    public sensorhumedadsuelo(String id, String ubicacion, boolean activo, double humedadPtc) {
        super(id, ubicacion, activo);
        setHumedadPtc(humedadPtc);
    }
    @Override
    public double tomarlectura(){
        if (!isActivo()){
            return 0.0;
        }
        Random random = new Random();
        this.humedadPtc = 0.0 + (100.0 - 0.0) * random.nextDouble();
        return Math.round(this.humedadPtc * 100.0)/100.0;
    }
    public void setHumedadPtc(double humedadPtc){
        if(humedadPtc >= 0 && humedadPtc <=100){
            this.humedadPtc=humedadPtc;
        }else{
            throw new IllegalArgumentException("La humedad debe estar entre 0 y 100.");
        }
    }
}