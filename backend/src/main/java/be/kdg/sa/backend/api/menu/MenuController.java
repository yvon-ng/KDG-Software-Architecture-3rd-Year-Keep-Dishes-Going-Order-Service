package be.kdg.sa.backend.api.menu;

import be.kdg.sa.backend.application.MenuService;
import be.kdg.sa.backend.domain.menu.Dish;
import be.kdg.sa.backend.domain.menu.Menu;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/menus")
public class MenuController {
    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/restaurant/{id}")
    public ResponseEntity<Collection<Menu>> getMenus(@PathVariable UUID id){
        return ResponseEntity.ok(menuService.getMenusByRestaurantId(id));
    }

    @GetMapping("/restaurant/{id}/{name}")
    public ResponseEntity<Dish> getDishByRestaurantIdAndName(@PathVariable UUID id, @PathVariable String name){
        return ResponseEntity.ok(menuService.getDishByRestaurantIdAndName(id, name));
    }
}