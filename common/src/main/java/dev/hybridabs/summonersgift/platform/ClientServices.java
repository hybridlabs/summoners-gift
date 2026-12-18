package dev.hybridabs.summonersgift.platform;


import dev.hybridabs.summonersgift.platform.services.ClientPlatformHelper;

import static dev.hybridabs.summonersgift.platform.Services.load;

public class ClientServices {
    public static final ClientPlatformHelper PLATFORM = load(ClientPlatformHelper.class);
}
