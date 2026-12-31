package elocindev.create_questing.neoforge.theme;

import dev.ftb.mods.ftblibrary.icon.Color4I;
import dev.ftb.mods.ftblibrary.icon.Icon;
import dev.ftb.mods.ftblibrary.icon.ImageIcon;
import dev.ftb.mods.ftblibrary.icon.PartIcon;
import dev.ftb.mods.ftblibrary.ui.WidgetType;
import dev.ftb.mods.ftbquests.client.gui.FTBQuestsTheme;
import elocindev.create_questing.neoforge.CreateQuesting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class CreateTheme extends FTBQuestsTheme {
    public static final ResourceLocation BLUEPRINT = ResourceLocation.fromNamespaceAndPath(CreateQuesting.MODID, "textures/gui/background_squares.png");
    public static ImageIcon BACKGROUND_SQUARES = new ImageIcon(BLUEPRINT);
    public static final CreateTheme WIDGETS = new CreateTheme();

    private static final Icon BUTTON = part("widget/button", 200, 20, 4);
    private static final Icon BUTTON_MOUSE_OVER = part("widget/button_highlighted", 200, 20, 4);
    private static final Icon BUTTON_DISABLED = part("widget/button_disabled", 200, 20, 4);
    private static final Icon WIDGET = part("container/beacon/button", 22, 22, 6);
    private static final Icon WIDGET_MOUSE_OVER = part("container/beacon/button_highlighted", 22, 22, 6);
    private static final Icon WIDGET_DISABLED = part("container/beacon/button_disabled", 22, 22, 6);
    private static final Icon SLOT = part("container/slot", 18, 18, 3);
    private static final Icon TEXT_BOX = part("container/enchanting_table/enchantment_slot", 108, 19, 6);

    private static Icon part(String sprite, int width, int height, int corner) {
        ImageIcon texture = new ImageIcon(ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/sprites/" + sprite + ".png"));
        return new PartIcon(texture, 0, 0, width, height, corner, width, height);
    }

    @Override
    public void drawButton(GuiGraphics graphics, int x, int y, int w, int h, WidgetType type) {
        if (type == WidgetType.DISABLED) {
            BUTTON_DISABLED.draw(graphics, x, y, w, h);
        } else if (type == WidgetType.MOUSE_OVER) {
            BUTTON_MOUSE_OVER.draw(graphics, x, y, w, h);
        } else {
            BUTTON.draw(graphics, x, y, w, h);
        }
    }

    @Override
    public void drawWidget(GuiGraphics graphics, int x, int y, int w, int h, WidgetType type) {
        if (type == WidgetType.DISABLED) {
            WIDGET_DISABLED.draw(graphics, x, y, w, h);
        } else if (type == WidgetType.MOUSE_OVER) {
            WIDGET_MOUSE_OVER.draw(graphics, x, y, w, h);
        } else {
            WIDGET.draw(graphics, x, y, w, h);
        }
    }

    @Override
    public void drawContainerSlot(GuiGraphics graphics, int x, int y, int w, int h) {
        SLOT.draw(graphics, x, y, w, h);
    }

    @Override
    public void drawScrollBarBackground(GuiGraphics graphics, int x, int y, int w, int h, WidgetType type) {
        SLOT.draw(graphics, x, y, w, h);
        if (type == WidgetType.DISABLED) {
            Color4I.BLACK.withAlpha(100).draw(graphics, x, y, w, h);
        }
    }

    @Override
    public void drawTextBox(GuiGraphics graphics, int x, int y, int w, int h) {
        TEXT_BOX.draw(graphics, x, y, w, h);
    }
}
