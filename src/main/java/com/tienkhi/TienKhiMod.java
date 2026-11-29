package com.tienkhi;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class TienKhiMod implements ModInitializer {
    public static final String MOD_ID = "tienkhi";

    // ---- Linh Thach: vat pham roi ra khi giet Warden (xem data/minecraft/loot_table/entities/warden.json) ----
    public static final Identifier LINH_THACH_ID = Identifier.of(MOD_ID, "linh_thach");

    public static final Item LINH_THACH = Registry.register(Registries.ITEM, LINH_THACH_ID,
            new Item(new Item.Settings()
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, LINH_THACH_ID))));

    // ---- Cuoc Bang Tien Khi ----
    // Netherite: do ben 2031, toc do 9.0, sat thuong cong them 4.0, enchant 15
    // Cuoc bang : do ben x1.18 = 2397, toc do x1.15 = 10.35, sat thuong cong them 4.0 + 15 = 19.0
    public static final ToolMaterial BANG_TIEN_KHI = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            2397,
            10.35f,
            19.0f,
            15,
            TagKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "ice_pickaxe_repair")));

    public static final Identifier PICKAXE_ID = Identifier.of(MOD_ID, "ice_cloud_pickaxe");

    public static final Item ICE_CLOUD_PICKAXE = Registry.register(Registries.ITEM, PICKAXE_ID,
            new Item(new Item.Settings()
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, PICKAXE_ID))
                    .pickaxe(BANG_TIEN_KHI, 1.0f, -2.8f)));

    // ---- Riu Chien Bang Linh Hon ----
    // Netherite: do ben 2031, toc do 9.0 ; riu netherite: sat thuong cong them 5.0 (co ban) + 4.0 (vat lieu)
    // Riu bang : do ben x1.18 = 2397, toc do x1.15 = 10.35, sat thuong +5 so voi riu netherite -> vat lieu 4.0 + 5 = 9.0
    public static final ToolMaterial BANG_LINH_HON = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            2397,
            10.35f,
            9.0f,
            15,
            TagKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "ice_pickaxe_repair")));

    public static final Identifier AXE_ID = Identifier.of(MOD_ID, "ice_soul_axe");

    public static final Item ICE_SOUL_AXE = Registry.register(Registries.ITEM, AXE_ID,
            new Item(new Item.Settings()
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, AXE_ID))
                    .axe(BANG_LINH_HON, 5.0f, -3.0f)));

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> entries.add(LINH_THACH));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(ICE_CLOUD_PICKAXE);
            entries.add(ICE_SOUL_AXE);
        });
    }
}
