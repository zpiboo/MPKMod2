package io.github.kurrycat.mpkmod.compatibility.fabric_1_15_2;

import io.github.kurrycat.mpkmod.Main;
import io.github.prospector.modmenu.api.ConfigScreenFactory;
import io.github.prospector.modmenu.api.ModMenuApi;

public class MPKModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new MPKGuiScreen(Main.mainGUI);
    }

}
