package com.adeahejshshsh.specialisedcells.datagen;

import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/**
 * 26.1 数据生成：{@link GatherDataEvent.Client} + {@code DataGenerator#getVanillaPack(boolean)}，
 * provider 通过 {@code pack.addProvider(output -> ...)} 注册。
 */
@EventBusSubscriber(modid = SpecialisedCells.MODID)
public class SCDataGenerator {

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event) {
        var generator = event.getGenerator();
        var registries = event.getLookupProvider();
        var pack = generator.getVanillaPack(true);

        pack.addProvider(output -> new SCBlockTagsProvider(output, registries));
        pack.addProvider(output -> new SCItemTagsGenerator(output, registries));
        pack.addProvider(SCLangProvider::new);
        pack.addProvider(SCLangProviderZh::new);
        pack.addProvider(output -> new SCRecipeProvider.Runner(output, registries));
    }
}
