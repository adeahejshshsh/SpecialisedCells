package com.adeahejshshsh.specialisedcells.datagen;

import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = SpecialisedCells.MODID)
public class SCDataGenerator {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        BlockTagsProvider blockTagsProvider = gen.addProvider(event.includeServer(),
                new SCBlockTagsProvider(output, event.getLookupProvider(), event.getExistingFileHelper()));
        gen.addProvider(event.includeServer(), new SCItemTagsGenerator(output, event.getLookupProvider(),
                blockTagsProvider.contentsGetter(), event.getExistingFileHelper()));
        gen.addProvider(event.includeClient(), new SCLangProvider(output));
        gen.addProvider(event.includeClient(), new SCLangProviderZh(output));
        gen.addProvider(event.includeServer(), new SCRecipeProvider(output, event.getLookupProvider()));
    }

}
