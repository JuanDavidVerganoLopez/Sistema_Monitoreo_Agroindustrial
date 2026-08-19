import java.util.ArrayList;
import java.util.List;

public class estacionmonitoreo{
    private List<sensor> sensores;
    public estacionmonitoreo(){
        this.sensores=new ArrayList<>();
    }
    public void agregarSensor(sensor Sensor){
        if(Sensor != null){
            sensores.add(Sensor);
        }
    }
    public void procesarLecturas(){
        System.out.println("||--- Iniciando proceso de lectura ___||");
        for(sensor s : sensores){
            double lectura = s.tomarlectura();
            System.out.println("Sensor ID: " + s.getId() + " | Lectura: " + lectura);
        }
    }
    public void mostrarsensorescriticos(){
        System.out.println("\n||--- Reporte de sensores críticos ---||");
        for(sensor s : sensores){
            if(s.isActivo()){
                double lectura = s.tomarlectura();
                if(s instanceof sensorhumedadsuelo && lectura < 20.0){
                    System.out.println("ALERTA: Sensor de humedad crítico: " + s.getId() + "):" + lectura + "%");
                }else if (s instanceof sensortemperatura && lectura > 38.0){
                    System.out.println("ALERTA: Sensor de temperatura crítico (" + s.getId() + "):" + lectura + " Celsius");
                }
            }
        }
    }
}