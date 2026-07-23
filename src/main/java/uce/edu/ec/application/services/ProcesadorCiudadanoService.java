package uce.edu.ec.application.services;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.domain.model.Ciudadano;


@ApplicationScoped
public class ProcesadorCiudadanoService {

    @Inject
    private CiudadanoService ciudadanoService;

    public void procesar(String ruta) throws Exception {
        Path path = Paths.get(ruta);
        List <String> lineas = Files.readAllLines(path);
        
        List<Ciudadano> lista = new ArrayList<>();

        for (String l : lineas) {
            String[] col = l.split(",");
            Ciudadano c = new Ciudadano();
            c.setCedula(col[0].trim());
            c.setNombre(col[1].trim());
            c.setApellido(col[2].trim());
            c.setGenero(col[3].trim());
            lista.add(c);
        }

        int mitad = lista.size() / 2;
        List<Ciudadano> parte1 = lista.subList(0, mitad);
        List<Ciudadano> parte2 = lista.subList(mitad, lista.size());

        CompletableFuture<Void> hilo1 = CompletableFuture.runAsync(() -> ciudadanoService.guardar(parte1));
        CompletableFuture<Void> hilo2 = CompletableFuture.runAsync(() -> ciudadanoService.guardar(parte2));

        CompletableFuture.allOf(hilo1, hilo2).join();
    }
}
