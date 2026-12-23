package com.edutech.progressive.repository;
import com.edutech.progressive.entity.Accounts;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface AccountRepository extends JpaRepository<Accounts, Integer> {
    List<Accounts> findByCustomerId(int customerId);
    Accounts findByAccountId(int accountId);
    void deleteByCustomerId(int customerId);
}
 
