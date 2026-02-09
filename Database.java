/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 */
package nyxx.discordSale;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public class Database {
    private Connection connection;

    public void connect() throws SQLException {
        this.connection = DriverManager.getConnection("jdbc:sqlite:plugins/DiscordSale/data.db");
        try (Statement s = this.connection.createStatement();){
            s.execute("CREATE TABLE IF NOT EXISTS silos (uuid TEXT PRIMARY KEY, world TEXT, x INT, y INT, z INT, discord_id TEXT)");
        }
    }

    public UUID getUUIDByDiscordId(String discordId) throws SQLException {
        try (PreparedStatement ps = this.connection.prepareStatement("SELECT uuid FROM silos WHERE discord_id = ?");){
            ps.setString(1, discordId);
            ResultSet rs = ps.executeQuery();
            UUID uUID = rs.next() ? UUID.fromString(rs.getString("uuid")) : null;
            return uUID;
        }
    }

    public Location getSiloLocation(UUID uuid) throws SQLException {
        try (PreparedStatement ps = this.connection.prepareStatement("SELECT * FROM silos WHERE uuid = ?");){
            ps.setString(1, uuid.toString());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Location location = new Location(Bukkit.getWorld((String)rs.getString("world")), (double)rs.getInt("x"), (double)rs.getInt("y"), (double)rs.getInt("z"));
                return location;
            }
        }
        return null;
    }

    public void saveSilo(UUID uuid, String discordId, Location loc) throws SQLException {
        String sql = "REPLACE INTO silos (uuid, world, x, y, z, discord_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = this.connection.prepareStatement(sql);){
            ps.setString(1, uuid.toString());
            ps.setString(2, loc.getWorld().getName());
            ps.setInt(3, loc.getBlockX());
            ps.setInt(4, loc.getBlockY());
            ps.setInt(5, loc.getBlockZ());
            ps.setString(6, discordId);
            ps.executeUpdate();
        }
    }
}

