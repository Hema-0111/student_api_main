package com.poc.sync;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class RamlSync {

    public static String downloadRaml() {

        try {

            String sourceUrl =
                    "https://raw.githubusercontent.com/Hema-0111/Automatic_studio_update/refs/heads/main/student_data.raml";

            Files.copy(
                    new java.net.URL(sourceUrl).openStream(),
                    Paths.get("C:\\Users\\ThondavadaHemaPriya\\Documents\\GitHub\\student_api_main\\src\\main\\resources\\api\\student_data.raml"),
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("RAML downloaded successfully");

            return "SUCCESS";

        } catch (Exception e) {
            e.printStackTrace();
            return "FAILED : " + e.getMessage();
        }
    }
}