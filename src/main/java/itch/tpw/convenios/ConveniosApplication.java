package itch.tpw.convenios;

import java.io.File;
import java.nio.file.Paths;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ConveniosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConveniosApplication.class, args);
	}

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Bean
    CommandLineRunner init() {
        return args -> {
            String rutaAbsoluta = Paths.get(uploadDir).toAbsolutePath().toString();
            
            File directorio = new File(rutaAbsoluta);
            if (!directorio.exists()) {
                if (directorio.mkdirs()) {
                    System.out.println(">>> Carpeta creada exitosamente en: " + rutaAbsoluta);
                } else {
                    System.out.println(">>> No se pudo crear la carpeta" + rutaAbsoluta);
                }
            } else {
                System.out.println(">>> La carpeta ya existe en: " + rutaAbsoluta);
            }
        };
    }
}



