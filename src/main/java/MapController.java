package com.RRM;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MapController {

    //Mapbox API Token used to access the map
    private final String mapboxToken;

    //Contructer that pulls the mapbox token from the saved values collected when docker builds the program
    public MapController(@Value("${mapbox.token:}") String mapboxToken) {
        this.mapboxToken = mapboxToken;
    }

    //GetMapping - annotation used by spring boot leading to this method
    //Returns the mapbox token for use in the html
    @GetMapping("/config")
    public Map<String, String> config() {
        return Map.of("mapboxToken", mapboxToken);
    }

    

    //Exception handling method in the case of an illegal request
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> bad(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
}