package ProgramacionOOdj.ProyectoPOO;

public class Puerta {
    private boolean abierta;
    private boolean sensorObstaculos;

    public Puerta() {
        this.abierta = false;
        this.sensorObstaculos = false;
    }

    public void abrir() {
        if (!abierta) {
            abierta = true;
            System.out.println("La puerta se ha abierto.");
        } else {
            System.out.println("La puerta ya está abierta.");
        }
    }

    public boolean cerrar() {
        if(hayObstaculo()) {
            System.out.println("No se puede cerrar la puerta debido a un obstáculo.");
            mantenerAbierta();
            return false;
        }
        abierta = false;
        System.out.println("La puerta se ha cerrado.");
        return true;
    }

    public void mantenerAbierta() {
        abierta = true;
    }

    public boolean hayObstaculo() {
        return sensorObstaculos;
    }

    public boolean getAbierta() {
        return abierta;
    }

    public void setSensorObstaculos(boolean sensorObstaculos) {
        this.sensorObstaculos = sensorObstaculos;
    }
}
