package com.github.maazapan.katsuavatars.avatar.manager;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.avatar.size.AvatarSize;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.function.Consumer;

public class AvatarCreator {

    public static String[] STEVE_COLORS = {
            "#2F200D", "#2B1E0D", "#2B1E0D", "#AA7D66", "#B4846D", "#9C6346", "#905E43", "#6F452C",
            "#2B1E0D", "#2B1E0D", "#B6896C", "#B4846D", "#FFFFFF", "#B37B62", "#965F40", "#6D432A",
            "#2F1F0F", "#2B1E0D", "#BD8E72", "#AA7D66", "#523D89", "#B78272", "#41210C", "#41210C",
            "#281C0B", "#332411", "#C69680", "#AD806D", "#B57B67", "#6A4030", "#8A4C3D", "#421D0A",
            "#241808", "#422A12", "#BD8B72", "#9C725C", "#BB8972", "#6A4030", "#8A4C3D", "#45220E",
            "#261A0A", "#3F2A15", "#BD8E74", "#BB8972", "#523D89", "#BE886C", "#45220E", "#45220E",
            "#2B1E0D", "#2C1E0E", "#AC765A", "#9C694C", "#FFFFFF", "#A26A47", "#8F5E3E", "#83553B",
            "#2A1D0D", "#281C0B", "#342512", "#9C694C", "#AA7D66", "#805334", "#815339", "#7A4E33"
    };

    /**
     * Get the head colors of a player as a String array.
     *
     * @param name     Player name.
     * @param callback Callback to return the colors.
     */
    public void fetchHeadsColors(String name, Consumer<String[]> callback) {
        Bukkit.getScheduler().runTaskAsynchronously(KatsuAvatars.getInstance(), () -> {
            String[] colors = Arrays.copyOf(STEVE_COLORS, STEVE_COLORS.length);

            try {
                URL url = new URL("https://mc-heads.net/avatar/" + name + "/8");

                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestProperty("User-Agent", "Mozilla/5.0");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);

                BufferedImage image = ImageIO.read(connection.getInputStream());

                for (int x = 0; x < 8; x++) {
                    for (int y = 0; y < 8; y++) {
                       colors[x * 8 + y] = String.format("#%06X", (0xFFFFFF & image.getRGB(x, y)));
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
            // Call the callback on the main thread.
            Bukkit.getScheduler().runTask(KatsuAvatars.getInstance(), () -> callback.accept(colors));
        });
    }

    /**
     * Get the head of a player as a BaseComponent array.
     *
     * @param colors The colors of the head.
     * @param size   The size of the head.
     * @return BaseComponent array of the player head.
     */
    public BaseComponent[] getHead(String[] colors, AvatarSize size) {
        ComponentBuilder builder = new ComponentBuilder();

        int a = 0;

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                TextComponent component = new TextComponent();

                char unicodeChar = (char) (size.getUnicodeChar() + y);

                component.setText(Character.toString(unicodeChar));
                component.setColor(ChatColor.of(colors[a]));

                builder.append(component);
                a++;
            }
        }

        // Reset color at the end
        TextComponent component = new TextComponent();
        component.setColor(ChatColor.RESET);

        builder.append(component);

        return builder.create();
    }
}
