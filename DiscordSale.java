/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.economy.Economy
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.RegisteredServiceProvider
 *  org.bukkit.plugin.java.JavaPlugin
 */
package nyxx.discordSale;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.milkbowl.vault.economy.Economy;
import nyxx.discordSale.Database;
import nyxx.discordSale.DiscordListener;
import nyxx.discordSale.SiloCommand;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public final class DiscordSale
extends JavaPlugin {
    private JDA jda;
    private Economy econ;
    private Database database;

    public void onEnable() {
        this.saveDefaultConfig();
        if (!this.getDataFolder().exists()) {
            this.getDataFolder().mkdir();
        }
        this.database = new Database();
        try {
            this.database.connect();
        } catch (Exception e) {
            this.getLogger().severe("Veritaban\u0131 ba\u011flant\u0131s\u0131 ba\u015far\u0131s\u0131z!");
            this.getServer().getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        this.setupEconomy();
        try {
            String token = this.getConfig().getString("bot-token");
            this.jda = JDABuilder.createDefault(token).enableIntents(GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT).addEventListeners(new DiscordListener(this)).build();
            this.getLogger().info("Silo Sistemi Aktif: Discord Botu Ba\u011fland\u0131!");
        } catch (Exception e) {
            this.getLogger().severe("Bot ba\u015flat\u0131lamad\u0131! Tokeni kontrol et.");
        }
        this.getCommand("silo").setExecutor((CommandExecutor)new SiloCommand(this));
    }

    private void setupEconomy() {
        RegisteredServiceProvider rsp = this.getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp != null) {
            this.econ = (Economy)rsp.getProvider();
        }
    }

    public Database getDatabase() {
        return this.database;
    }

    public Economy getEconomy() {
        return this.econ;
    }

    public JDA getJda() {
        return this.jda;
    }

    public void onDisable() {
        if (this.jda != null) {
            this.jda.shutdownNow();
        }
    }
}

