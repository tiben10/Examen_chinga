package dao;

import dto.UsuarioTest;
import java.io.Serializable;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Persistence;
import util.CifradoCesar;


public class Testeo  {
    public static void main(String[] args) {
        EntityManagerFactory emf= 
                Persistence.createEntityManagerFactory("Cripto001PU");
        
        UsuarioTestJpaController jpa= new UsuarioTestJpaController(emf);
        String usuario="juan";
        String clave="1234";
        String claveCifrada=CifradoCesar.cifrar(clave);
        UsuarioTest u =jpa.validar("juan", claveCifrada);
        if(u==null)
            System.out.println("El usuario o la clave es invalida");
        else
            System.out.println("Ingresas al sistema");
    }
 
    
}
