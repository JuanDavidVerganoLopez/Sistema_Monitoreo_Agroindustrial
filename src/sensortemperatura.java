import java.util.Random;

public class sensortemperatura extends sensor{
    private double celsius;
    public sensortemperatura(String id, String ubicacion, boolean activo, double celsius){
        super(id, ubicacion, activo);
        this.celsius=celsius;
    }
    @Override
    public double tomarlectura(){
        if (!isActivo()){
            return 0.0;
        }
        Random random = new Random();
        this.celsius = 15.0 + (45.0 - 15.0) * random.nextDouble();
        return Math.round(this.celsius * 100.0) / 100.0;
    }
    public void setCelsius(double celsius){
        if(celsius >= -50 && celsius <= 150){
            this.celsius=celsius;
        }else{
            throw new IllegalArgumentException("Temperatura fuera de rango.");
        }
    }
}