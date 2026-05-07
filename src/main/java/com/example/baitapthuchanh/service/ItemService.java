package com.example.baitapthuchanh.service;

import com.example.baitapthuchanh.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {
    private static List<Item> items = new ArrayList<>();

    static {
        items.add(new Item(
                1,
                "Màn hình Dell 24 inch",
                "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf",
                10,
                "EQUIPMENT"
        ));

        items.add(new Item(
                2,
                "Cáp chuyển HDMI to VGA",
                "https://images.unsplash.com/photo-1587829741301-dc798b83add3",
                20,
                "EQUIPMENT"
        ));

        items.add(new Item(
                3,
                "Phòng Lab A1.101",
                "https://images.unsplash.com/photo-1516321318423-f06f85e504b3",
                1,
                "LAB"
        ));

        items.add(new Item(
                4,
                "Board mạch Arduino Uno",
                "https://images.unsplash.com/photo-1553406830-ef2513450d76",
                15,
                "EQUIPMENT"
        ));
    }

    public List<Item> getAll() {
        return items;
    }

    public Item getById(int id) {
        return items.stream().filter(i -> i.getId() == id).findFirst().orElse(null);
    }
}
