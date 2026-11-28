package com.inquisitivebuilder.Portfolio.technology;
import java.util.*; import org.springframework.data.jpa.repository.JpaRepository;
interface TechnologyRepository extends JpaRepository<Technology,UUID>{ List<Technology> findAllByOrderBySortOrderAscNameAsc(); }
