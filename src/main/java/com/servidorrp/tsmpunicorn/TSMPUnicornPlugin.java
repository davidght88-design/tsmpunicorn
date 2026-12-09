package com.servidorrp.tsmpunicorn;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class TSMPUnicornPlugin extends JavaPlugin implements Listener {

    private final Random random = new Random();
    private NamespacedKey itemIdKey;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.itemIdKey = new NamespacedKey(this, "tsmp_item_id");
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("TSMPUnicorn activado.");
    }

    @EventHandler
    public void onHorseDeath(EntityDeathEvent event) {
        if (event.getEntityType() != EntityType.HORSE) return;
        if (!(event.getEntity() instanceof Horse)) return;

        FileConfiguration cfg = getConfig();
        boolean requirePlayerKill = cfg.getBoolean("require-player-kill", true);
        Player killer = event.getEntity().getKiller();
        if (requirePlayerKill && killer == null) return;

        double chance = cfg.getDouble("drop-chance", 0.10);
        double lootingBonus = cfg.getDouble("looting-bonus-per-level", 0.05);

        int lootingLevel = 0;
        if (killer != null && killer.getInventory().getItemInMainHand() != null) {
            lootingLevel = killer.getInventory().getItemInMainHand().getEnchantmentLevel(Enchantment.LOOTING);
        }
        double finalChance = Math.min(1.0, chance + (Math.max(0, lootingLevel) * lootingBonus));

        if (random.nextDouble() <= finalChance) {
            event.getDrops().add(createItem("horn"));
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 3 || !args[0].equalsIgnoreCase("give")) {
            sender.sendMessage("Uso: /tsmpunicorn give <jugador> <horn|sword|pickaxe|axe|shovel|hoe|helmet|chestplate|leggings|boots> [cantidad]");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null) {
            sender.sendMessage("Jugador no encontrado o no está conectado: " + args[1]);
            return true;
        }

        String key = args[2].toLowerCase(Locale.ROOT);
        int amount = 1;
        if (args.length >= 4) {
            try {
                amount = Math.max(1, Math.min(64, Integer.parseInt(args[3])));
            } catch (NumberFormatException ignored) {
                sender.sendMessage("Cantidad inválida: " + args[3]);
                return true;
            }
        }

        ItemStack item = createItem(key);
        if (item == null) {
            sender.sendMessage("Item desconocido: " + key);
            return true;
        }
        item.setAmount(amount);
        target.getInventory().addItem(item);
        sender.sendMessage("Entregado " + amount + "x " + key + " a " + target.getName());
        if (sender != target) {
            target.sendMessage("Recibiste " + amount + "x " + displayNameFor(key) + ".");
        }
        return true;
    }

    private ItemStack createItem(String key) {
        switch (key) {
            case "horn":
            case "cuerno":
            case "cuerno_unicornio":
                return build(Material.GOAT_HORN, 900100, "Cuerno de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP - Material mítico", "Úsalo para forjar equipo ancestral."), "unicorn_horn");
            case "sword":
            case "espada":
                return build(Material.NETHERITE_SWORD, 900001, "Espada de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Forjada con cuerno de unicornio."), "unicorn_sword");
            case "pickaxe":
            case "pico":
                return build(Material.NETHERITE_PICKAXE, 900002, "Pico de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Forjado con cuerno de unicornio."), "unicorn_pickaxe");
            case "axe":
            case "hacha":
                return build(Material.NETHERITE_AXE, 900003, "Hacha de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Forjada con cuerno de unicornio."), "unicorn_axe");
            case "shovel":
            case "pala":
                return build(Material.NETHERITE_SHOVEL, 900004, "Pala de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Forjada con cuerno de unicornio."), "unicorn_shovel");
            case "hoe":
            case "azada":
                return build(Material.NETHERITE_HOE, 900005, "Azada de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Forjada con cuerno de unicornio."), "unicorn_hoe");
            case "helmet":
            case "casco":
                return build(Material.NETHERITE_HELMET, 900011, "Casco de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Protección mítica y ligera."), "unicorn_helmet");
            case "chestplate":
            case "pechera":
                return build(Material.NETHERITE_CHESTPLATE, 900012, "Pechera de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Forjada con cuerno de unicornio."), "unicorn_chestplate");
            case "leggings":
            case "grebas":
                return build(Material.NETHERITE_LEGGINGS, 900013, "Grebas de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Forjadas con cuerno de unicornio."), "unicorn_leggings");
            case "boots":
            case "botas":
                return build(Material.NETHERITE_BOOTS, 900014, "Botas de Unicornio", NamedTextColor.LIGHT_PURPLE,
                        List.of("TSMP • Equipo ancestral", "Ligeras como un galope."), "unicorn_boots");
            default:
                return null;
        }
    }

    private ItemStack build(Material material, int cmd, String name, NamedTextColor color, List<String> loreLines, String id) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text(name, color).decoration(TextDecoration.ITALIC, false));
        List<Component> lore = new ArrayList<>();
        for (int i = 0; i < loreLines.size(); i++) {
            NamedTextColor lineColor = (i == 0) ? NamedTextColor.DARK_PURPLE : NamedTextColor.GRAY;
            lore.add(Component.text(loreLines.get(i), lineColor).decoration(TextDecoration.ITALIC, false));
        }
        meta.lore(lore);
        meta.setCustomModelData(cmd);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.getPersistentDataContainer().set(itemIdKey, PersistentDataType.STRING, id);
        item.setItemMeta(meta);
        return item;
    }

    private String displayNameFor(String key) {
        ItemStack item = createItem(key);
        if (item == null || item.getItemMeta() == null || item.getItemMeta().displayName() == null) return key;
        return "el ítem";
    }
}
