package com.item_service.item_service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final List<Map<String, Object>> items = new ArrayList<>(List.of(
            Map.of("id", 1, "name", "Book"),
            Map.of("id", 2, "name", "Laptop"),
            Map.of("id", 3, "name", "Phone")
    ));
    private int idCounter = 4;

    @GetMapping
    public List<Map<String, Object>> getItems() {
        return items;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> addItem(@RequestBody Map<String, Object> body) {
        Object name = body.get("name");
        if (name == null || name.toString().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Map<String, Object> item = new HashMap<>();
        item.put("id", idCounter++);
        item.put("name", name.toString());
        items.add(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getItem(@PathVariable int id) {
        return items.stream()
                .filter(i -> Objects.equals(i.get("id"), id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}