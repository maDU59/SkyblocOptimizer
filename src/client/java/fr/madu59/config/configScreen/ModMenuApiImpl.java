package fr.madu59.config.configScreen;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class ModMenuApiImpl implements ModMenuApi {
    @Override
    public ConfigScreenFactory<SkyblockOptimizerConfigScreen> getModConfigScreenFactory() {
        return SkyblockOptimizerConfigScreen::new;
    }
}
