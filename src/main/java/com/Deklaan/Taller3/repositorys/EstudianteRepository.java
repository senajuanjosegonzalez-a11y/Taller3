package com.Deklaan.Taller3.repositorys;
//en el extendes tenia error porque no habia importado la clase estudiante y jparepository
import org.springframework.data.jpa.repository.JpaRepository;
import com.Deklaan.Taller3.entities.Estudiante;


//utilizando polimorfismo, el repositorio de estudiante extiende de jparepository, lo que le 
// permite heredar los metodos para realizar operaciones CRUD (crear, leer, actualizar, eliminar) 
// en la base de datos sin necesidad de escribir codigo adicional.
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
 
}
