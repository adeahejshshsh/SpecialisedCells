package com.adeahejshshsh.specialisedcells.items;

import appeng.api.stacks.AEItemKey;
import com.adeahejshshsh.specialisedcells.SCItems;
import com.adeahejshshsh.specialisedcells.SCLang;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ItemTagWrapper extends Item {
    private static final String TAG_NAME_KEY = "tag_name";

    public ItemTagWrapper(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public Component getName(ItemStack stack) {
        String tagName = getTagString(stack);
        if (!tagName.isBlank()) {
            return Component.translatable("item.specialised_cells.tag_wrapper", tagName);
        }
        return SCLang.InvalidTag.component();
    }

    @Nullable
    public static TagKey<Item> unwrap(@Nullable AEItemKey key) {
        if (key == null) {
            return null;
        }
        CustomData data = key.get(DataComponents.CUSTOM_DATA);
        return data == null ? null : unwrap(data.copyTag());
    }

    @Nullable
    public static TagKey<Item> unwrap(@Nullable CompoundTag compoundTag) {
        if (compoundTag == null) {
            return null;
        }
        String tagStr = compoundTag.getStringOr(TAG_NAME_KEY, "");
        try {
            return tagStr.isBlank() ? null : TagKey.create(Registries.ITEM, Identifier.parse(tagStr));
        } catch (RuntimeException e) {
            return null;
        }
    }

    @NotNull
    private static String getTagString(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? "" : data.copyTag().getStringOr(TAG_NAME_KEY, "");
    }

    public static ItemStack wrapping(TagKey<Item> tagKey) {
        ItemStack stack = new ItemStack(SCItems.TAG_WRAPPER.get());
        CustomData.update(DataComponents.CUSTOM_DATA, stack,
                tag -> tag.putString(TAG_NAME_KEY, tagKey.location().toString()));
        return stack;
    }
}
