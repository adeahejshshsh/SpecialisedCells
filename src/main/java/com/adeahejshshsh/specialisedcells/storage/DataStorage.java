package com.adeahejshshsh.specialisedcells.storage;

import appeng.api.stacks.GenericStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * 单个存储单元的真实内容。26.1 起存档数据用 codec 序列化，因此这里直接保存 {@link GenericStack} 列表
 * （键 + 数量），比旧的 "tags + 并行 long[]" 更不容易出现长度不一致。
 */
public class DataStorage {

    public static final Codec<DataStorage> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            GenericStack.CODEC.listOf().fieldOf("stacks").forGetter(DataStorage::getStacks),
            Codec.LONG.optionalFieldOf("count", 0L).forGetter(DataStorage::getItemCount))
            .apply(builder, DataStorage::new));

    public static final DataStorage EMPTY = new DataStorage();

    private List<GenericStack> stacks;
    private long itemCount;

    public DataStorage() {
        this.stacks = new ArrayList<>();
        this.itemCount = 0;
    }

    public DataStorage(List<GenericStack> stacks, long itemCount) {
        this.stacks = new ArrayList<>(stacks);
        this.itemCount = itemCount;
    }

    public List<GenericStack> getStacks() {
        return stacks;
    }

    public void setStacks(List<GenericStack> stacks) {
        this.stacks = new ArrayList<>(stacks);
    }

    public long getItemCount() {
        return itemCount;
    }

    public void setItemCount(long itemCount) {
        this.itemCount = itemCount;
    }
}
