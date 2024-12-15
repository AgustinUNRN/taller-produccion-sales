package com.taller.produccion2.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

public class ArchTest {
    static final ArchRule serviceAccessRule = classes()
            .that().resideInAPackage("..services..")
            .should().onlyBeAccessed().byClassesThat().resideInAnyPackage(
                    "..controllers..",
                    "..services..");
    static final ArchRule repositoryAccessRule = classes()
            .that().resideInAPackage("..repositories..")
            .should().onlyBeAccessed().byClassesThat().resideInAnyPackage(
                    "..services..");
    static final ArchRule entitiesAccessRule = classes()
            .that().resideInAPackage("..entities..")
            .should().onlyBeAccessed().byClassesThat().resideInAnyPackage(
                    "..services..",
                    "..utils..",
                    "..entities..",
                    "..repositories..");

    @Test
    public void serviceAccessRule() {
        JavaClasses importedClasses = new ClassFileImporter().importPackages("com.taller.produccion2");
        serviceAccessRule.check(importedClasses);
    }

    @Test
    public void repositoryAccessRule() {
        JavaClasses importedClasses = new ClassFileImporter().importPackages("com.taller.produccion2");
        repositoryAccessRule.check(importedClasses);
    }

    @Test
    public void entitiesAccessRule() {
        JavaClasses importedClasses = new ClassFileImporter().importPackages("com.taller.produccion2");
        entitiesAccessRule.check(importedClasses);
    }

}
