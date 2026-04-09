package com.iuh.food_service.config;

import com.iuh.food_service.entity.Food;
import com.iuh.food_service.repository.FoodRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FoodRepository foodRepository;

    public DataSeeder(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Chỉ seed dữ liệu nếu bảng foods đang trống
        if (foodRepository.count() == 0) {
            Food food1 = new Food(null, "Cơm Tấm Sườn Bì", "Cơm tấm truyền thống", 45000.0, "link_anh_1.jpg", true);
            Food food2 = new Food(null, "Phở Bò Kobe", "Phở bò tái lăn", 60000.0, "link_anh_2.jpg", true);
            Food food3 = new Food(null, "Trà Sữa Trân Châu", "Size L, 50% đường", 35000.0, "link_anh_3.jpg", true);

            foodRepository.saveAll(List.of(food1, food2, food3));
            System.out.println("Đã seed dữ liệu món ăn thành công!");
        }
    }
}