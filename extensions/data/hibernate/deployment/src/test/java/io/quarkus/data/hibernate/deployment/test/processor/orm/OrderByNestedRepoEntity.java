package io.quarkus.data.hibernate.deployment.test.processor.orm;

import java.util.List;

import jakarta.data.repository.Find;
import jakarta.data.repository.OrderBy;
import jakarta.data.repository.Repository;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class OrderByNestedRepoEntity {
    @Id
    public Long id;
    public String title;

    @Repository
    public interface Repo {
        @Find
        @OrderBy(OrderByNestedRepoEntity_.TITLE)
        List<OrderByNestedRepoEntity> allByTitle();
    }
}