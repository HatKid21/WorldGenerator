package org.example;


import net.kyori.adventure.text.Component;
import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.GameMode;
import net.minestom.server.entity.Player;
import net.minestom.server.entity.attribute.Attribute;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.LightingChunk;
import org.example.CustomTorch.TorchModule;

public class Main {
    public static void main(String[] args) {

        System.setProperty("minestom.chunk-view-distance", "24");

        MinecraftServer minecraftServer = MinecraftServer.init();


        InstanceContainer instanceContainer = WorldGenerator.generate();
        instanceContainer.setChunkSupplier(LightingChunk::new);

        MinecraftServer.getCommandManager().register(new Test());
        MinecraftServer.getCommandManager().register(new InvertedBlock());
        MinecraftServer.getCommandManager().register(new Shulker());


        new TorchModule();

        GlobalEventHandler handler = MinecraftServer.getGlobalEventHandler();
        handler.addListener(AsyncPlayerConfigurationEvent.class, event ->{
            Player player = event.getPlayer();
            player.setGameMode(GameMode.CREATIVE);
            player.getAttribute(Attribute.GENERIC_STEP_HEIGHT).setBaseValue(1);
            event.setSpawningInstance(instanceContainer);
            player.setRespawnPoint(new Pos(0,0,0));
            event.getSpawningInstance().sendMessage(Component.text(player.getUsername() + "has joined"));
        });

        minecraftServer.start("0.0.0.0", 25565);

    }

}