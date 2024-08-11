package com.deutsche.deutsche.repositories;

import com.deutsche.deutsche.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long>{

//    @Query

}
