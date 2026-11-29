package com.enderdevelopment.plugin;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    @EventHandler
    public void onPlayerBedEnter(PlayerBedEnterEvent event) {
        if (event.getBedEnterResult() == PlayerBedEnterEvent.BedEnterResult.OK) {
            Player player = event.getPlayer();
            giveOPItems(player);
        }
    }

    private void giveOPItems(Player player) {
        // Netherite Enchanted Chestplate
        ItemStack netheriteChestplate = new ItemStack(Material.NETHERITE_CHESTPLATE);
        ItemMeta chestplateMeta = netheriteChestplate.getItemMeta();
        if (chestplateMeta != null) {
            chestplateMeta.addEnchant(Enchantment.PROTECTION, 4, true);
            netheriteChestplate.setItemMeta(chestplateMeta);
        }
        player.getInventory().addItem(netheriteChestplate);

        // Netherite Enchanted Leggings
        ItemStack netheriteLeggings = new ItemStack(Material.NETHERITE_LEGGINGS);
        ItemMeta leggingsMeta = netheriteLeggings.getItemMeta();
        if (leggingsMeta != null) {
            leggingsMeta.addEnchant(Enchantment.PROTECTION, 4, true);
            netheriteLeggings.setItemMeta(leggingsMeta);
        }
        player.getInventory().addItem(netheriteLeggings);

        // Netherite Enchanted Boots
        ItemStack netheriteBoots = new ItemStack(Material.NETHERITE_BOOTS);
        ItemMeta bootsMeta = netheriteBoots.getItemMeta();
        if (bootsMeta != null) {
            bootsMeta.addEnchant(Enchantment.PROTECTION, 4, true);
            netheriteBoots.setItemMeta(bootsMeta);
        }
        player.getInventory().addItem(netheriteBoots);

        // Enchanted Golden Apple
        ItemStack enchantedGoldenApple = new ItemStack(Material.ENCHANTED_GOLDEN_APPLE);
        player.getInventory().addItem(enchantedGoldenApple);

        // Totem of Undying
        ItemStack totem = new ItemStack(Material.TOTEM_OF_UNDYING);
        player.getInventory().addItem(totem);

        // Golden Apple
        ItemStack goldenApple = new ItemStack(Material.GOLDEN_APPLE);
        player.getInventory().addItem(goldenApple);

        // Enchanted Book with Sharpness V
        ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
        EnchantmentStorageMeta bookMeta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
        if (bookMeta != null) {
            bookMeta.addStoredEnchant(Enchantment.SHARPNESS, 5, true);
            enchantedBook.setItemMeta(bookMeta);
        }
        player.getInventory().addItem(enchantedBook);

        // Obsidian
        ItemStack obsidian = new ItemStack(Material.OBSIDIAN, 64);
        player.getInventory().addItem(obsidian);
    }
}