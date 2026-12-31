package com.github.yukkuritaku.modernwarpmenu.state;

import net.fabricmc.loader.api.FabricLoader;

public class EnvironmentDetails {

    public static boolean isDevelopmentEnvironment(){
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }
}
