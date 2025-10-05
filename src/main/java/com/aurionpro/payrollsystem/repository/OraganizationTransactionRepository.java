package com.aurionpro.payrollsystem.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.aurionpro.payrollsystem.entity.transaction.Transaction;



public interface OraganizationTransactionRepository extends JpaRepository<Transaction, String> {

    @Query("SELECT t FROM Transaction t ORDER BY t.createdAt DESC")
    Page<Transaction> findAllTransactions(Pageable pageable);
    
    
    @Query("SELECT t FROM Transaction t " +
    	       "WHERE (:organizationName IS NULL OR LOWER(t.organizationId.organizationName) LIKE LOWER(CONCAT('%', :organizationName, '%'))) " +
    	       "AND (:dateFrom IS NULL OR t.createdAt >= :dateFrom) " +
    	       "AND (:dateTo IS NULL OR t.createdAt <= :dateTo) " +
    	       "ORDER BY t.createdAt DESC")
    	Page<Transaction> findTransactionsByFilters(@Param("organizationName") String organizationName,
    	                                            @Param("dateFrom") LocalDateTime dateFrom,
    	                                            @Param("dateTo") LocalDateTime dateTo,
    	                                            Pageable pageable);

}

    
