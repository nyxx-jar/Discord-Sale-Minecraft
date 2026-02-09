/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.BlockState
 *  org.bukkit.block.Chest
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package nyxx.discordSale;

import java.util.UUID;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.components.buttons.Button;
import net.dv8tion.jda.api.requests.restaction.MessageCreateAction;
import nyxx.discordSale.DiscordSale;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockState;
import org.bukkit.block.Chest;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class DiscordListener
extends ListenerAdapter {
    private final DiscordSale plugin;

    public DiscordListener(DiscordSale plugin) {
        this.plugin = plugin;
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) {
            return;
        }
        String hedefKanalId = this.plugin.getConfig().getString("market-kanal-id");
        if (hedefKanalId == null || !event.getChannel().getId().equals(hedefKanalId)) {
            return;
        }
        if (event.getMessage().getContentRaw().equalsIgnoreCase(".kontrol")) {
            ((MessageCreateAction)event.getChannel().sendMessage("\ud83d\udce6 **" + event.getAuthor().getName() + " Ambar Paneli**\nSand\u0131\u011f\u0131ndaki t\u00fcm farm \u00fcr\u00fcnlerini satmak i\u00e7in butona bas.").addActionRow(Button.success("silo_sat_all", "\ud83d\udcb0 Ambar\u0131 Bo\u015falt ve Sat"))).queue();
        }
    }

    @Override
    public void onButtonInteraction(ButtonInteractionEvent event) {
        if (!event.getComponentId().equals("silo_sat_all")) {
            return;
        }
        String discordId = event.getUser().getId();
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> {
            try {
                BlockState patt0$temp;
                UUID playerUUID = this.plugin.getDatabase().getUUIDByDiscordId(discordId);
                if (playerUUID == null) {
                    event.reply("\u274c Bu Discord hesab\u0131 ile e\u015fle\u015fmi\u015f bir Minecraft hesab\u0131 yok!").setEphemeral(true).queue();
                    return;
                }
                Location loc = this.plugin.getDatabase().getSiloLocation(playerUUID);
                if (loc == null || !((patt0$temp = loc.getBlock().getState()) instanceof Chest)) {
                    event.reply("\u274c Kay\u0131tl\u0131 sand\u0131\u011f\u0131n bulunamad\u0131 veya k\u0131r\u0131lm\u0131\u015f!").setEphemeral(true).queue();
                    return;
                }
                Chest chest = (Chest)patt0$temp;
                Inventory inv = chest.getInventory();
                double toplamKazanc = 0.0;
                int adet = 0;
                for (int i = 0; i < inv.getSize(); ++i) {
                    double fiyat;
                    ItemStack item = inv.getItem(i);
                    if (item == null || item.getType() == Material.AIR || !((fiyat = this.getPrice(item.getType())) > 0.0)) continue;
                    toplamKazanc += fiyat * (double)item.getAmount();
                    adet += item.getAmount();
                    inv.setItem(i, null);
                }
                if (adet > 0) {
                    if (this.plugin.getEconomy() != null) {
                        this.plugin.getEconomy().depositPlayer(Bukkit.getOfflinePlayer((UUID)playerUUID), toplamKazanc);
                        event.reply("\u2705 **Sat\u0131\u015f Ba\u015far\u0131l\u0131!**\n\ud83d\udce6 `" + adet + "` par\u00e7a \u00fcr\u00fcn sat\u0131ld\u0131.\n\ud83d\udcb0 Kazan\u00e7: `" + toplamKazanc + " TL`").queue();
                    } else {
                        event.reply("\u26a0\ufe0f Sunucuda ekonomi sistemi (Vault/Essentials) aktif de\u011fil!").setEphemeral(true).queue();
                    }
                } else {
                    event.reply("\ud83d\udced Sand\u0131\u011f\u0131nda sat\u0131labilir farm \u00fcr\u00fcn\u00fc bulunamad\u0131!").setEphemeral(true).queue();
                }
            } catch (Exception e) {
                event.reply("\u26a0\ufe0f Teknik bir hata olu\u015ftu.").setEphemeral(true).queue();
                e.printStackTrace();
            }
        });
    }

    private double getPrice(Material type) {
        return switch (type) {
            case Material.WHEAT -> 5.0;
            case Material.CARROT -> 3.0;
            case Material.POTATO -> 3.5;
            case Material.BEETROOT -> 4.0;
            case Material.SUGAR_CANE -> 2.5;
            case Material.CACTUS -> 1.5;
            case Material.PUMPKIN -> 4.5;
            case Material.MELON_SLICE -> 1.0;
            case Material.BAMBOO -> 0.5;
            case Material.KELP -> 0.8;
            case Material.COCOA_BEANS -> 3.0;
            case Material.NETHER_WART -> 6.0;
            case Material.GUNPOWDER -> 15.0;
            case Material.ROTTEN_FLESH -> 2.0;
            case Material.BONE -> 5.0;
            case Material.STRING -> 4.0;
            case Material.SLIME_BALL -> 25.0;
            case Material.ENDER_PEARL -> 10.0;
            case Material.GOLD_NUGGET -> 8.0;
            case Material.INK_SAC -> 12.0;
            case Material.GLOW_INK_SAC -> 20.0;
            case Material.BLAZE_ROD -> 25.0;
            case Material.IRON_INGOT -> 50.0;
            case Material.GOLD_INGOT -> 72.0;
            case Material.LEATHER -> 12.0;
            case Material.EGG -> 0.5;
            case Material.FEATHER -> 1.0;
            default -> 0.0;
        };
    }
}

