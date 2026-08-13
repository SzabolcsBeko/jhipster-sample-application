package com.aerometal.myapp.repository;

import com.aerometal.myapp.domain.WorkItem;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkItem entity.
 */
@SuppressWarnings("unused")
@Repository
public interface WorkItemRepository extends JpaRepository<WorkItem, Long> {}
