package org.sid.addressservice.repositoru;

import org.sid.addressservice.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AddresseRepo extends JpaRepository<Address,Integer> {


    @Query(
            value = "SELECT ea.id, ea.lane1, ea.lane2, ea.state, ea.zip\n" +
                    "FROM `louai-db`.address ea\n" +
                    "JOIN `louai-db`.employee e\n" +
                    "    ON e.id = ea.employee_id\n" +
                    "WHERE ea.employee_id =:employeeId",
            nativeQuery = true
    )
    Address findAddressByEmployeeId(@Param("employeeId") int employeeId);

}
