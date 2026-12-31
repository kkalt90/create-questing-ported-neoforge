package elocindev.create_questing.neoforge.mixin;

import dev.ftb.mods.ftblibrary.ui.Theme;
import dev.ftb.mods.ftbquests.client.gui.quests.QuestScreen;
import dev.ftb.mods.ftbquests.quest.Chapter;
import elocindev.create_questing.neoforge.CreateQuesting;
import elocindev.create_questing.neoforge.theme.CreateTheme;
import elocindev.create_questing.neoforge.theme.ThemeSetup;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = QuestScreen.class, remap = false)
public class QuestScreenMixin {
    @Shadow
    Chapter selectedChapter;

    @Inject(
            method = "drawBackground",
            at = @At(
                    value = "INVOKE",
                    target = "Ldev/ftb/mods/ftblibrary/ui/BaseScreen;drawBackground(Lnet/minecraft/client/gui/GuiGraphics;Ldev/ftb/mods/ftblibrary/ui/Theme;IIII)V",
                    shift = At.Shift.AFTER))
    private void createQuesting$drawBlueprint(GuiGraphics graphics, Theme theme, int x, int y, int w, int h, CallbackInfo info) {
        if (!ThemeSetup.appliesTo(selectedChapter)) return;

        int scale = Math.max(1, (int) (CreateQuesting.Config.blueprint_background_scale * 256));
        int columns = (int) Math.ceil((double) w / scale);
        int rows = (int) Math.ceil((double) h / scale);

        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                CreateTheme.BACKGROUND_SQUARES.draw(graphics, x + i * scale, y + j * scale, scale, scale);
            }
        }
    }

    @Inject(method = "getTheme", at = @At("HEAD"), cancellable = true)
    private void createQuesting$widgetTheme(CallbackInfoReturnable<Theme> info) {
        if (CreateQuesting.Config != null && CreateQuesting.Config.enable_create_widgets && ThemeSetup.appliesTo(selectedChapter)) {
            info.setReturnValue(CreateTheme.WIDGETS);
        }
    }
}
