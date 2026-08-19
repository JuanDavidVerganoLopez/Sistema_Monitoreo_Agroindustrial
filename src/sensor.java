public abstract class sensor{
    private String id;
    private String ubicacion;
    private boolean activo;

    public sensor(String id, String ubicacion, boolean activo){
        this.id=id;
        this.ubicacion=ubicacion;
        this.activo=activo;
    }
    public abstract double tomarlectura();
    public String evaluarestado(){
        if(activo){
            return "Sensor activo en ubicación: " + ubicacion;
        }else{
            return "Sensor inactivo o fuera de servicio.";
        }
    }
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id=id;
    }
    public String getUbicacion(){
        return ubicacion;
    }
    public void setUbicacion(String ubicacion){
        if(ubicacion != null && !ubicacion.trim().isEmpty()){
            this.ubicacion=ubicacion.trim();
        }else{
            throw new IllegalArgumentException("La ubicación no puede estar vacía o nula.");
        }
    }
    public boolean isActivo(){
        return activo;
    }
    public void setActivo(boolean activo){
        this.activo=activo;
    }
}