package io.quarkus.data.hibernate.deployment.test.processor.orm;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Regression test for https://github.com/quarkusio/quarkus/issues/59535
 */
public class OrderByNestedRepoTest {

    @Test
    public void nestedRepoAcceptsStaticMetamodelOrderBy() throws Exception {
        Class<?> entityMetamodel = OrderByNestedRepoEntity_.class;
        Assertions.assertNotNull(entityMetamodel);
        Assertions.assertEquals("title", entityMetamodel.getField("TITLE").get(null));

        Method accessor = entityMetamodel.getDeclaredMethod("repo");
        Assertions.assertTrue(Modifier.isStatic(accessor.getModifiers()));
        Assertions.assertEquals(OrderByNestedRepoEntity.Repo.class, accessor.getReturnType());

        Class<?> repoImpl = Class.forName(
                "io.quarkus.data.hibernate.deployment.test.processor.orm._OrderByNestedRepoEntity._Repo");
        Assertions.assertFalse(Modifier.isAbstract(repoImpl.getModifiers()));
        Assertions.assertNotNull(repoImpl.getDeclaredMethod("allByTitle"));
    }
}