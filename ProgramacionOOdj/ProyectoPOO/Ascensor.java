package ProgramacionOOdj.ProyectoPOO;

public class Ascensor {
    private int pisoActual;
    private int PisoMaximo;

    private String direccionActual;
    private String estadoActual;

    private Puerta puerta;

    private BotonAscensor[] botonesAscensor;
    private int cantidadBotones;

    private String direccion[] = {"SUBIR", "BAJAR", "DETENIDO"};
    private String estadoAsensor[] = {"EN_MOVIMIENTO", "DETENIDO", "PUERTAS_ABIERTAS", "EN_FALLA"};

    public Ascensor(int pisoActual, int PisoMaximo) {
        this.pisoActual = pisoActual;
        this.PisoMaximo = PisoMaximo;
        this.direccionActual = this.direccion[2]; // DETENIDO
        this.estadoActual = this.estadoAsensor[1]; // DETENIDO
        this.puerta = new Puerta();
        this.botonesAscensor = new BotonAscensor[PisoMaximo];
        this.cantidadBotones = 0;

        for (int i = 0; i < PisoMaximo; i++) {
            agregarBotonAscensor(new BotonAscensor(i + 1));
        }
    }

    public void agregarBotonAscensor(BotonAscensor boton) {
        if (cantidadBotones < PisoMaximo) {
            botonesAscensor[cantidadBotones] = boton;
            cantidadBotones++;
        } else {
            System.out.println("No se pueden agregar más botones al ascensor.");
        }
    }

    public void seleccionarDestino(int pisoDestino) {
        if (pisoDestino < 1 || pisoDestino > PisoMaximo) {
            System.out.println("Piso destino inválido.");
            return;
        }
        for (int i = 0; i < cantidadBotones; i++) {
            if (botonesAscensor[i].getPisoDestino() == pisoDestino) {
                botonesAscensor[i].presionar();
                break;
            }
        }
    }

    public boolean moverAscensor(int pisoDestino) {
        if (pisoDestino < 1 || pisoDestino > PisoMaximo) {
            System.out.println("Piso destino inválido.");
            return false;
        }

        if (pisoDestino == pisoActual) {
            System.out.println("El ascensor ya está en el piso " + pisoActual + ".");
            return false;
        }

        if (pisoDestino > pisoActual) {
            direccionActual = direccion[0]; // SUBIR
        } else {
            direccionActual = direccion[1]; // BAJAR
        }

        estadoActual = estadoAsensor[0]; // EN_MOVIMIENTO
        System.out.println("El ascensor se está moviendo hacia el piso " + pisoDestino + ".");

        // Simulación del movimiento del ascensor
        while (pisoActual != pisoDestino) {
            if (direccionActual.equals(direccion[0])) {
                pisoActual++;
            } else {
                pisoActual--;
            }
            System.out.println("Ascensor en el piso " + pisoActual + ".");
        }

        estadoActual = estadoAsensor[1]; // DETENIDO
        System.out.println("El ascensor ha llegado al piso " + pisoActual + ".");
        abrirPuerta();
        return true;
    }

    public void  cambiarDireccion(String nuevaDireccion) {
        if (nuevaDireccion.equals(direccion[0]) || nuevaDireccion.equals(direccion[1]) || nuevaDireccion.equals(direccion[2])) {
            direccionActual = nuevaDireccion;
            System.out.println("La dirección del ascensor ha sido cambiada a: " + direccionActual);
        } else {
            System.out.println("Dirección inválida. La dirección actual sigue siendo: " + direccionActual);
        }
    }

    public void detener() {
        estadoActual = estadoAsensor[1]; // DETENIDO
        direccionActual = direccion[2]; // DETENIDO
    }

    public void abrirPuerta() {
        if (estadoActual.equals(estadoAsensor[1])) { // DETENIDO
            puerta.abrir();
            estadoActual = estadoAsensor[2]; // PUERTAS_ABIERTAS
        } else {
            System.out.println("No se puede abrir la puerta mientras el ascensor está en movimiento.");
        }
    }

    public void cerrarPuerta() {
        if (estadoActual.equals(estadoAsensor[2])) { // PUERTAS_ABIERTAS
            if (puerta.cerrar()) {
                estadoActual = estadoAsensor[1]; // DETENIDO
            }
        } else {
            System.out.println("La puerta ya está cerrada o el ascensor no está detenido.");
        }
    }

    public void activarMantenimiento() {
        estadoActual = estadoAsensor[3]; // EN_FALLA
        System.out.println("El ascensor está en mantenimiento.");
    }

    public void finalizarMantenimiento() {
        estadoActual = estadoAsensor[1]; // DETENIDO
        System.out.println("El ascensor ha finalizado el mantenimiento y está listo para operar.");
    }

    public int getPisoActual() {
        return pisoActual;
    }

    public String getDireccionActual() {
        return direccionActual;
    }

    public String getEstadoActual() {
        return estadoActual;
    }

    public Puerta getPuerta() {
        return puerta;
    }
    
}
