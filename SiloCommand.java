/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package nyxx.discordSale;

import nyxx.discordSale.DiscordSale;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SiloCommand
implements CommandExecutor {
    private final DiscordSale plugin;

    public SiloCommand(DiscordSale plugin) {
        this.plugin = plugin;
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args2) {
        if (!(sender instanceof Player)) {
            return true;
        }
        Player player = (Player)sender;
        if (args2.length != 2 || !args2[0].equalsIgnoreCase("bagla")) {
            player.sendMessage("\u00a7cKullan\u0131m: /silo bagla <DiscordID>");
            return true;
        }
        Block block = player.getTargetBlockExact(5);
        if (block == null || block.getType() != Material.CHEST) {
            player.sendMessage("\u00a7cBir sand\u0131\u011fa bak\u0131yor olmal\u0131s\u0131n!");
            return true;
        }
        try {
            this.plugin.getDatabase().saveSilo(player.getUniqueId(), args2[1], block.getLocation());
            player.sendMessage("\u00a7a\u00a7lBA\u015eARILI! \u00a77Bu sand\u0131k art\u0131k Discord hesab\u0131nla (" + args2[1] + ") e\u015flendi.");
        } catch (Exception e) {
            player.sendMessage("\u00a7cVeritaban\u0131 kaydedilirken bir hata olu\u015ftu!");
            e.printStackTrace();
        }
        return true;
    }
}

