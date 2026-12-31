package elocindev.create_questing.neoforge.theme;

import dev.ftb.mods.ftblibrary.icon.Color4I;
import dev.ftb.mods.ftbquests.quest.Chapter;
import elocindev.create_questing.neoforge.CreateQuesting;
import elocindev.create_questing.neoforge.config.ConfigEntries;

public class ThemeSetup {
    public static void setup() {
        ConfigEntries cfg = CreateQuesting.Config;
        CreateTheme.BACKGROUND_SQUARES = CreateTheme.BACKGROUND_SQUARES.withColor(Color4I.rgba(
                channel(cfg.blueprint_background_overlay_red),
                channel(cfg.blueprint_background_overlay_green),
                channel(cfg.blueprint_background_overlay_blue),
                channel((int) (cfg.blueprint_background_opacity * 255.0F))));
    }

    public static boolean appliesTo(Chapter chapter) {
        ConfigEntries cfg = CreateQuesting.Config;
        if (cfg == null || chapter == null) return false;
        if (!cfg.enable_theme_only_in_create_chapters) return true;
        if (cfg.create_chapter_names == null) return false;

        String title = chapter.getTitle().getString().toLowerCase();
        for (String keyword : cfg.create_chapter_names) {
            if (keyword != null && title.contains(keyword.toLowerCase())) return true;
        }
        return false;
    }

    private static int channel(int value) {
        return Math.max(0, Math.min(255, value));
    }
}
