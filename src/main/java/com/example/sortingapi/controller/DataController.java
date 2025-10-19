package com.example.sortingapi.controller;

import com.example.sortingapi.model.DataItem;
import com.example.sortingapi.Service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data")
public class DataController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<DataItem> getDataList() {
        return dataService.getDataList();
    }

    @GetMapping("/sort")
    public List<DataItem> sortData(@RequestParam String method) {
        switch (method.toLowerCase()) {
            case "bubble":
                return dataService.bubbleSort();    // Ascending by value
            case "selection":
                return dataService.selectionSort(); // Descending by value
            case "quick":
                return dataService.quickSort();     // Ascending by id
            default:
                return dataService.getDataList();    // fallback
        }
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

    @PostMapping
    public DataItem addDataItem(@RequestParam int value) {
        return dataService.addData(value);
    }

    @PutMapping("/{id}")
    public String updateDataItem(@PathVariable int id, @RequestParam int value) {
        boolean updated = dataService.updateData(id, value);
        return updated ? "Data Updated" : "Data Not Updated";
    }

    @DeleteMapping("/{id}")
    public String deleteDataItem(@PathVariable int id) {
        boolean deleted = dataService.deleteData(id);
        return deleted ? "Data Deleted" : "Data Not Deleted";
    }
}
