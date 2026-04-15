package view;

import entity.Servicio;
import java.io.Serializable;
import java.util.List;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.faces.event.AjaxBehaviorEvent;
import javax.inject.Named;
import session.ServicioFacadeLocal;

@Named(value = "servicioManagedBean")
@SessionScoped
public class ServicioManagedBean implements Serializable {

    @EJB
    private ServicioFacadeLocal servicioFacade;

    private String filtroNombre = "";
    private List<Servicio> servicioList;

    public ServicioManagedBean() {}

    public String getFiltroNombre() { return filtroNombre; }
    public void setFiltroNombre(String filtroNombre) {
        this.filtroNombre = filtroNombre;
    }

    public List<Servicio> getServicioList() {
        if (servicioList == null) {
            servicioList = servicioFacade.findByNombre(filtroNombre);
        }
        return servicioList;
    }

    public void setServicioList(List<Servicio> servicioList) {
        this.servicioList = servicioList;
    }

    /** Se llama en cada pulsación de tecla mediante Ajax
     * @param event */
    public void filtroChangeListener(AjaxBehaviorEvent event) {
        servicioList = servicioFacade.findByNombre(filtroNombre);
    }

    /** Formato de precio en pesos colombianos
     * @param precio
     * @return  */
    public String formatPrecio(Double precio) {
        if (precio == null) return "$0";
        return String.format("$%,.0f", precio);
    }
}