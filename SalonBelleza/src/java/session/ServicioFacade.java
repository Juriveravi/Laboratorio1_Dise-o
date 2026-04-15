package session;

import entity.Servicio;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.*;
import javax.persistence.criteria.*;

@Stateless
public class ServicioFacade extends AbstractFacade<Servicio>
        implements ServicioFacadeLocal {

    @PersistenceContext(unitName = "SalonBellezaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ServicioFacade() {
        super(Servicio.class);
    }

    @Override
    public List<Servicio> findByNombre(String nombre) {
        // Convertimos el filtro a mayúsculas para búsqueda insensible a mayúsculas
        String filtro = "%" + nombre.toUpperCase().replaceAll(" ", "%") + "%";

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Servicio> cq = cb.createQuery(Servicio.class);
        Root<Servicio> servicio = cq.from(Servicio.class);

        cq.select(servicio);

        // FIX: cb.upper() en la columna para que coincida con el filtro en mayúsculas
        cq.where(cb.like(
                cb.upper(servicio.get("nombre").as(String.class)), filtro));

        return em.createQuery(cq).getResultList();
    }
}