package com.example.zpi.repository;

import com.example.zpi.entity.MaterialType;
import com.example.zpi.entity.Project;
import com.example.zpi.entity.ProjectCardStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("select d.date from ZpiDay d where d.id = :id")
    Optional<LocalDate> findEditionDate(@Param("id") Long id);

    List<Project> findByZpiDay_IdOrderByTeam_NameAsc(Long zpiDayId);

    @Query("""
            select p.id as projectId, p.topic as topic, t.name as team,
                   person.academicTitle as title, person.firstName as firstName, person.lastName as lastName,
                   card.status as cardStatus
            from Project p
            join p.team t
            join p.supervisor s
            join s.person person
            left join p.materials m on m.type = :card
            left join m.card card
            where p.zpiDay.id = :id
            order by t.name
            """)
    List<Row> findForEdition(@Param("id") Long id, @Param("card") MaterialType card);

    interface Row {
        Long getProjectId();

        String getTopic();

        String getTeam();

        String getTitle();

        String getFirstName();

        String getLastName();

        ProjectCardStatus getCardStatus();
    }
}
