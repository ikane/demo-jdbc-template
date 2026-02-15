package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/demandes")
public class DemandeController {

    private final DemandeTraitementDao dao;

    public DemandeController(DemandeTraitementDao dao) {
        this.dao = dao;
    }

    @PostMapping
    public String create(@RequestParam String correlationId,
                         @RequestParam String statut) {
        Long id = dao.nextId();
        dao.insert(id, correlationId, statut);
        return "Created with id=" + id;
    }

    @PostMapping("/v2")
    public String createV2(@RequestParam String correlationId,
                         @RequestParam String statut) {
        //Long id = dao.nextId();
        dao.insert2(correlationId, statut);
        return "Created with correlationId=" + correlationId;
    }

    @GetMapping
    public List<Map<String, Object>> list() {
        return dao.findAll();
    }
}
