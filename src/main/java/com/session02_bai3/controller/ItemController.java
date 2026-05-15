package com.session02_bai3.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.session02_bai3.model.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/items")
public class ItemController {

    private List<Item> items = new ArrayList<>();
    private AtomicLong nextId = new AtomicLong(1);

    // GET ALL — Lấy toàn bộ danh sách
    @GetMapping
    public ResponseEntity<List<Item>> getAllItems() {
        return new ResponseEntity<>(items, HttpStatus.OK); // 200
    }

    // GET BY ID — Lấy theo ID, trả 404 nếu không tồn tại
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Optional<Item> item = items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();

        if (item.isPresent()) {
            return new ResponseEntity<>(item.get(), HttpStatus.OK); // 200
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }

    // POST — Tạo mới, server tự cấp ID
    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        item.setId(nextId.getAndIncrement());
        items.add(item);
        return new ResponseEntity<>(item, HttpStatus.CREATED); // 201
    }

    // PUT — Cập nhật theo ID, trả 404 nếu không tồn tại
    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(
            @PathVariable Long id,
            @RequestBody Item itemData) {

        Optional<Item> existing = items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();

        if (existing.isPresent()) {
            Item i = existing.get();
            i.setName(itemData.getName());
            i.setQuantity(itemData.getQuantity());
            i.setPrice(itemData.getPrice());
            return new ResponseEntity<>(i, HttpStatus.OK); // 200
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }

    // DELETE — Xóa theo ID, trả 204 nếu thành công, 404 nếu không tồn tại
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        boolean removed = items.removeIf(i -> i.getId().equals(id));

        if (removed) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }
}