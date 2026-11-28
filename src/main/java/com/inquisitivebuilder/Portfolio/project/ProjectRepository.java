package com.inquisitivebuilder.Portfolio.project;
import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
interface ProjectRepository extends JpaRepository<Project, UUID> {
 Page<Project> findByStatus(ProjectStatus status, Pageable pageable);
 @Query(value="select distinct p from Project p left join p.technologies t where p.status = :status and (:category is null or lower(p.category) = lower(:category)) and (:technologyId is null or t.id = :technologyId)", countQuery="select count(distinct p) from Project p left join p.technologies t where p.status = :status and (:category is null or lower(p.category) = lower(:category)) and (:technologyId is null or t.id = :technologyId)") Page<Project> findPublishedFiltered(@Param("status") ProjectStatus status, @Param("category") String category, @Param("technologyId") UUID technologyId, Pageable pageable);
 @Query("select distinct p.category from Project p where p.status = :status and p.category is not null order by p.category") List<String> findDistinctCategoriesByStatus(@Param("status") ProjectStatus status);
 Optional<Project> findBySlugAndStatus(String slug, ProjectStatus status); boolean existsBySlug(String slug); boolean existsBySlugAndIdNot(String slug, UUID id);
}
