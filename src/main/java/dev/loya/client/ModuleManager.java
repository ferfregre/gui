package dev.loya.client;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    public enum Category {
        COMBAT("Combat"), MOVEMENT("Movement"), RENDER("Render"),
        PLAYER("Player"), MISC("Misc");

        public final String title;
        Category(String title) { this.title = title; }
    }

    public static final class Module {
        public final String name;
        public final Category category;
        public boolean enabled;

        public Module(String name, Category category) {
            this.name = name;
            this.category = category;
        }
    }

    private static final List<Module> MODULES = new ArrayList<>();

    static {
        add("Aim Assist", Category.COMBAT);
        add("Velocity", Category.COMBAT);
        add("Target HUD", Category.COMBAT);
        add("Sprint", Category.MOVEMENT);
        add("Step", Category.MOVEMENT);
        add("No Slow", Category.MOVEMENT);
        add("Fullbright", Category.RENDER);
        add("ESP", Category.RENDER);
        add("Name Tags", Category.RENDER);
        add("Inventory Move", Category.PLAYER);
        add("Auto Respawn", Category.PLAYER);
        add("Notifications", Category.MISC);
        add("Staff Alerts", Category.MISC);
    }

    private static void add(String name, Category category) {
        MODULES.add(new Module(name, category));
    }

    public static List<Module> all() {
        return List.copyOf(MODULES);
    }

    public static List<Module> in(Category category) {
        return MODULES.stream().filter(module -> module.category == category).toList();
    }

    public static int enabledCount() {
        return (int) MODULES.stream().filter(module -> module.enabled).count();
    }

    private ModuleManager() {}
}
