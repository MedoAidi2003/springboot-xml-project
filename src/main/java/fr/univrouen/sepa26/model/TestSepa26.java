package fr.univrouen.sepa26.model;

import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class TestSepa26 {

    public String loadFileXML() {

        // 1. Attribut resource de type Resource
        Resource resource;

        try {
            // 2. Initialisation avec DefaultResourceLoader
            resource = new DefaultResourceLoader()
                    .getResource("classpath:xml/testsepa.xml");

            // 3. Gestionnaire de flux en entrée (InputStreamReader) pour lire le fichier
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                    resource.getInputStream(),
                    StandardCharsets.UTF_8
                )
            );

            // 4. Retourner le contenu complet en String
            return reader.lines()
                         .collect(Collectors.joining("\n"));

        } catch (Exception e) {
            // 5. En cas d'erreur, retourner les infos de l'erreur
            return "Erreur : " + e.getClass().getName() + " - " + e.getMessage();
        }
    }
}