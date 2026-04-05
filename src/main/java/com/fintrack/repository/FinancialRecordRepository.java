package com.fintrack.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fintrack.entity.FinancialRecord;
import com.fintrack.entity.TransactionType;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> 
{
	List<FinancialRecord> findByType(TransactionType type);

	List<FinancialRecord> findByCategory(String category);

	List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);
	
	@Query("""
			SELECT r FROM FinancialRecord r
			WHERE (:type IS NULL OR r.type = :type)
			AND (:category IS NULL OR r.category = :category)
			AND (:startDate IS NULL OR r.date >= :startDate)
			AND (:endDate IS NULL OR r.date <= :endDate)
			""")
			List<FinancialRecord> filterRecords(
			        TransactionType type,
			        String category,
			        LocalDate startDate,
			        LocalDate endDate
			);
	
	@Query("SELECT COALESCE(SUM(r.amount), 0) FROM FinancialRecord r WHERE r.type = 'INCOME'")
	Double getTotalIncome();
	
	@Query("SELECT COALESCE(SUM(r.amount), 0) FROM FinancialRecord r WHERE r.type = 'EXPENSE'")
	Double getTotalExpense();
	
	@Query("""
			SELECT r.category, SUM(r.amount)
			FROM FinancialRecord r
			GROUP BY r.category
			""")
	List<Object[]> getCategorySummary();
	
	List<FinancialRecord> findTop5ByOrderByDateDesc();
	
	@Query("""
			SELECT FUNCTION('MONTH', r.date), 
			SUM(CASE WHEN r.type = 'INCOME' THEN r.amount ELSE 0 END),
			SUM(CASE WHEN r.type = 'EXPENSE' THEN r.amount ELSE 0 END)
			FROM FinancialRecord r
			GROUP BY FUNCTION('MONTH', r.date)
			""")
	List<Object[]> getMonthlySummary();
	
    Page<FinancialRecord> findByDeletedFalse(Pageable pageable);

    Optional<FinancialRecord> findByIdAndDeletedFalse(Long id);
    
    @Query("SELECT r FROM FinancialRecord r WHERE " +
    	       "(:type IS NULL OR r.type = :type) AND " +
    	       "(:category IS NULL OR r.category LIKE %:category%) AND " +
    	       "(:startDate IS NULL OR r.date >= :startDate) AND " +
    	       "(:endDate IS NULL OR r.date <= :endDate) AND " +
    	       "(:keyword IS NULL OR r.description LIKE %:keyword%)")
    	Page<FinancialRecord> searchRecords(
    	        @Param("type") TransactionType type,
    	        @Param("category") String category,
    	        @Param("startDate") LocalDate startDate,
    	        @Param("endDate") LocalDate endDate,
    	        @Param("keyword") String keyword,
    	        Pageable pageable);

}
