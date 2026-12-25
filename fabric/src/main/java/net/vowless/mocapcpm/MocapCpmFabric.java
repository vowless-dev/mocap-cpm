package net.vowless.mocapcpm;

import net.fabricmc.api.ModInitializer;

public class MocapCpmFabric implements ModInitializer
{
	@Override public void onInitialize()
	{
		MocapCpm.init();
	}
}
