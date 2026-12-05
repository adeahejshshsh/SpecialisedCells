package com.adeahejshshsh.specialisedcells.items;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.util.ConfigInventory;
import com.adeahejshshsh.specialisedcells.SCTags;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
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
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@EventBusSubscriber(modid = SpecialisedCells.MODID)
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class ItemOreCell extends ItemTagBasedCell {
    private static final Cache<Item, ResourceLocation> PRIMARY_KEY_CACHE = CacheBuilder.newBuilder().build();
    private static volatile Map<Item, TagKey<Item>> tagKeyMap = Map.of();

    private static void initTag(TagKey<Item> parent) {
        ResourceLocation location = parent.location();
        initTag(ResourceLocation.fromNamespaceAndPath(location.getNamespace(), location.getPath() + "/"));
    }

    private static void initTag(ResourceLocation locationPrefix) {
        String subTagPrefix = locationPrefix.getPath();
        BuiltInRegistries.ITEM.getTagNames()
                .filter(tag -> tag.location().getNamespace().equals(locationPrefix.getNamespace())
                        && tag.location().getPath().startsWith(subTagPrefix))
                .forEach(subTag -> BuiltInRegistries.ITEM.getTag(subTag)
                        .ifPresent(contents -> contents
                                .forEach(holder -> {
                                    if (holder.isBound()) {
                                        tagKeyMap.put(holder.value(), subTag);
                                    }
                                })));
    }

    @SubscribeEvent
    public static void tagsUpdate(TagsUpdatedEvent event) {
        PRIMARY_KEY_CACHE.invalidateAll();
        Map<Item, TagKey<Item>> map = new HashMap<>();
        tagKeyMap = map;
        initTag(Tags.Items.ORES);
        initTag(Tags.Items.RAW_MATERIALS);
        initTag(Tags.Items.DUSTS);
        initTag(ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/raw_"));
        tagKeyMap = Map.copyOf(map);
    }

    @Nullable
    public static TagKey<Item> getTagKey(Item item) {
        return tagKeyMap.get(item);
    }

    public ItemOreCell(double idleDrain, int bytesPerType, int totalItemTypes, int totalKilobytes,
            TagKey<Item> allowedTag, ItemLike coreItem, ItemLike housingItem) {
        super(idleDrain, bytesPerType, totalItemTypes, totalKilobytes, allowedTag, coreItem, housingItem);
    }

    private static ResourceLocation getPrimaryKeyInner(Item item) {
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
