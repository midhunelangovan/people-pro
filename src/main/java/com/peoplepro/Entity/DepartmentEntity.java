package com.peoplepro.Entity;

import com.peoplepro.CustomAnnotation.Audiatable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.List;


@Entity
@Table(name = "department")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Audiatable
@EntityListeners(value = AuditingEntityListener.class)
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

    @ManyToOne(cascade = CascadeType.DETACH, fetch = FetchType.LAZY)
    @JoinColumn(name = "team_lead", referencedColumnName = "id")
    private EmployeeEntity teamLead;

    @OneToMany(mappedBy = "department")
    private List<EmployeeEntity> employees;

    private Long noOfTeamMembers;

}
