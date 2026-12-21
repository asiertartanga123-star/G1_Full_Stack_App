package Dao;

import java.util.ArrayList;
import java.util.List;
import modelo.Dueño;
import modelo.Mascota;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


/**
 * @author eneko
 */
public class MascotaDao {

    public List<Mascota> buscarMascota(String filtro) {
        try (SessionFactory sf = new Configuration().configure().buildSessionFactory();
             Session session = sf.openSession()) {

            if (filtro == null || filtro.trim().isEmpty()) {
                return session.createQuery("FROM Mascota", Mascota.class).list();
            }

            String hql = "FROM Mascota m "
                    + "WHERE m.chip LIKE :filtro "
                    + "OR m.dueno.dni LIKE :filtro";

            return session.createQuery(hql, Mascota.class)
                    .setParameter("filtro", "%" + filtro.trim() + "%")
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    public Dueño buscarDueñoPorDni(String dni){
        try (SessionFactory sf = new Configuration().configure().buildSessionFactory();
             Session session = sf.openSession()){
            return session.createQuery(
                    "FROM Dueño d "
                  + "WHERE d.dni = :dni", Dueño.class)
                    .setParameter("dni", dni.trim())
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public boolean guardarMascota(Mascota mascota){
        try (SessionFactory sf = new Configuration().configure().buildSessionFactory();
             Session session = sf.openSession()){
            
             session.beginTransaction();
             session.persist(mascota);
             session.getTransaction().commit();
             return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    public boolean eliminarMascota(Mascota mascota) {
        try (SessionFactory sf = new Configuration().configure().buildSessionFactory();
             Session session = sf.openSession()){
            
            session.beginTransaction();
            session.remove(mascota);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}