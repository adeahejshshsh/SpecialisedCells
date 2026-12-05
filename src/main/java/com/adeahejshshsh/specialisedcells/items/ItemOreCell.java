package com.adeahejshshsh.specialisedcells.items;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.util.ConfigInventory;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@EventBusSubscriber(modid = SpecialisedCells.MODID)
@ParametersAreNonnullByDefault
public class ItemOreCell extends ItemTagBasedCell {
    private static final Cache<Item, Identifier> PRIMARY_KEY_CACHE = CacheBuilder.newBuilder().build();
    private static volatile Map<Item, TagKey<Item>> tagKeyMap = Map.of();

    public ItemOreCell(Properties properties, double idleDrain, int bytesPerType, int totalItemTypes,
            int totalKilobytes, TagKey<Item> allowedTag, ItemLike coreItem, ItemLike housingItem) {
        super(properties, idleDrain, bytesPerType, totalItemTypes, totalKilobytes, allowedTag, coreItem, housingItem);
    }

    /**
     * 26.1 的 {@code Registry} 用 {@code listTagIds()} 列出标签（原 {@code getTagNames()}），
     * 这里改用 "标签×物品" 的成员判断（{@code Holder#is(TagKey)}）来建索引，避免依赖标签内容查询 API。
     */
    @SubscribeEvent
    public static void tagsUpdate(TagsUpdatedEvent event) {
        PRIMARY_KEY_CACHE.invalidateAll();

        List<String[]> prefixes = new ArrayList<>();
        prefixes.add(new String[] { Tags.Items.ORES.location().getNamespace(), Tags.Items.ORES.location().getPath() + "/" });
        prefixes.add(new String[] { Tags.Items.RAW_MATERIALS.location().getNamespace(), Tags.Items.RAW_MATERIALS.location().getPath() + "/" });
        prefixes.add(new String[] { Tags.Items.DUSTS.location().getNamespace(), Tags.Items.DUSTS.location().getPath() + "/" });
        prefixes.add(new String[] { "c", "storage_blocks/raw_" });

        List<TagKey<Item>> candidates = new ArrayList<>();
        BuiltInRegistries.ITEM.listTagIds().forEach(tag -> {
            @SuppressWarnings("unchecked")
            TagKey<Item> itemTag = (TagKey<Item>) tag;
            Identifier id = itemTag.location();
            for (String[] prefix : prefixes) {
                if (id.getNamespace().equals(prefix[0]) && id.getPath().startsWith(prefix[1])) {
                    candidates.add(itemTag);
                    return;
                }
            }
        });

        Map<Item, TagKey<Item>> map = new HashMap<>();
        for (TagKey<Item> tag : candidates) {
            for (Item item : BuiltInRegistries.ITEM) {
                if (item.builtInRegistryHolder().is(tag)) {
                    map.put(item, tag);
                }
            }
        }
        tagKeyMap = Map.copyOf(map);
    }

    @Nullable
    public static TagKey<Item> getTagKey(Item item) {
        return tagKeyMap.get(item);
    }

    private static Identifier getPrimaryKeyInner(Item item) {
        TagKey<Item> tagKey = getTagKey(item);
        return tagKey != null ? tagKey.location() : BuiltInRegistries.ITEM.getKey(item);
    }

    @Override
    public Object getPrimaryKey(AEItemKey what) {
        Item item = what.getItem();
        try {
            return PRIMARY_KEY_CACHE.get(item, () -> getPrimaryKeyInner(item));
        } catch (ExecutionException e) {
            return getPrimaryKeyInner(item);
        }
    }

    @Override
    public ConfigInventory getConfigInventory(ItemStack is) {
        return createTagConfigInventory(
                (slot, what) -> AEKeyType.items().filter().matches(what) && this.isAllowed((AEItemKey) what), is,
                ItemOreCell::getTagKey);
    }
}
