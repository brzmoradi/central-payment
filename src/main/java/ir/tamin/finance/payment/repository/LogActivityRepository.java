package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.LogActivityEntity;
import ir.tamin.finance.payment.enums.ExecutionStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LogActivityRepository extends JpaRepository<LogActivityEntity, Long> {

    @Modifying
    @Query("""
        update LogActivityEntity l
           set l.executionStatus = :executionStatus
         where l.id = :id
    """)
    int updateExecutionStatus(
            @Param("id") Long id,
            @Param("executionStatus") ExecutionStatusEnum executionStatus
    );


    @Modifying
    @Query("""
                update LogActivityEntity l
                   set l.executionStatus = ExecutionStatusEnum.FAILED , 
                       l.errorMessage = :errorMessage
                 where l.id = :id
            """)
    int updateExecutionStatusAsFailed(
            @Param("id") Long id,
            @Param("errorMessage") String errorMessage
    );
}
