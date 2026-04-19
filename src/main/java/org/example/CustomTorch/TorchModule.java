package org.example.CustomTorch;

import net.minestom.server.MinecraftServer;
import net.minestom.server.event.player.PlayerBlockPlaceEvent;
import net.minestom.server.instance.block.Block;

public class TorchModule {

    public TorchModule(){
        MinecraftServer.getGlobalEventHandler().addListener(PlayerBlockPlaceEvent.class, event -> {
            Block block = event.getBlock();
            if (block.compare(Block.TORCH) || block.compare(Block.REDSTONE_TORCH) || block.compare(Block.SOUL_TORCH)){
                block = block.withHandler(new TorchHandler(block));
                event.getPlayer().sendMessage("Modified torch has been placed");
            }
            event.setBlock(block);
        });
    }

}
