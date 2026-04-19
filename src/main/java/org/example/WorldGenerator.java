package org.example;

import de.articdive.jnoise.core.api.functions.Interpolation;
import de.articdive.jnoise.generators.noise_parameters.fade_functions.FadeFunction;
import de.articdive.jnoise.pipeline.JNoise;
import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Point;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.batch.AbsoluteBlockBatch;
import net.minestom.server.instance.block.Block;
import net.minestom.server.instance.generator.GenerationUnit;

import java.util.Random;

public class WorldGenerator {

    private static final int SEED = 82;
    private static final Interpolation INTERPOLATION = Interpolation.COSINE;
    private static final FadeFunction FADE_FUNCTION = FadeFunction.NONE;
    private static final float SCALE = 0.009f;
    private static final int MAX_HEIGHT = 61;
    private static final JNoise noise = JNoise.newBuilder().perlin(SEED,INTERPOLATION,FADE_FUNCTION).build();

    public static InstanceContainer generate(){
        InstanceContainer instanceContainer = MinecraftServer.getInstanceManager().createInstanceContainer();
        instanceContainer.setGenerator(unit ->{
            Point start = unit.absoluteStart();
            for (int x = 0; x < unit.size().x(); x++) {
                for (int z = 0; z < unit.size().z(); z++) {
                    Point bottom = start.add(x,0,z);
                    synchronized (noise){
                        double height = noise.evaluateNoise(bottom.x()*SCALE,bottom.z()*SCALE) * MAX_HEIGHT;
                        fill(unit,bottom,height);
                    }
                }
            }
        });
        return instanceContainer;
    }

    private static void fill(GenerationUnit unit, Point bottom, double height){
        Random random = new Random();
        if (height < -15){
            fillWater(unit,bottom,height);
        } else if(height > 20){
            fillSnow(unit,bottom,height);
        } else{
            fillGrass(unit,bottom,height);
            if (random.nextInt( 10000) < 50){
                TreeGenerator.generateTree(bottom.withY(height),unit);
            }
        }
    }

//    private static double y(double x, double z) {
//        int octaves = 4;
//        double persistence = 0.25;
//        double frequency = 0.25;
//        double amplitude = 1.2;
//        double maxValue = 0;
//        double noiseSum = 0;
//
//        for (int i = 0; i < octaves; i++) {
//            noiseSum += noise.evaluateNoise((x * frequency), (z * frequency)) * amplitude;
//            maxValue += amplitude;
//
//            amplitude *= persistence;
//            frequency *= 2.0f;
//        }
//
//        double normalizedNoise = noiseSum / maxValue;
//
//        return Math.pow(5, normalizedNoise + 2)*16;
//    }

    private static void fillUnderground(GenerationUnit unit,Point bottom, double height){
        unit.modifier().fill(bottom, bottom.add(1,0,1).withY(height-6   ), Block.STONE);
    }

    private static void fillSnow(GenerationUnit unit,Point bottom, double height){
        Random random = new Random();
        if (random.nextInt(100) < 90){
            unit.modifier().fill(bottom, bottom.add(1,0,1).withY(height+1), Block.SNOW);
        }
        unit.modifier().fill(bottom, bottom.add(1,0,1).withY(height), Block.SNOW_BLOCK);
        fillUnderground(unit,bottom,height);
    }

    private static void fillWater(GenerationUnit unit,Point bottom, double height){
        unit.modifier().fill(bottom,bottom.add(1,0,1).withY(-15), Block.WATER);
        unit.modifier().fill(bottom,bottom.add(1,0,1).withY(height), Block.SAND);
        fillUnderground(unit,bottom,height-15);
    }

    private static void fillGrass(GenerationUnit unit,Point bottom, double height){
        Random random = new Random();
        if(random.nextInt(100) < 25){
            unit.modifier().fill(bottom,bottom.add(1,0,1).withY(height+1), Block.SHORT_GRASS);
        }
        switch (random.nextInt(200)){
            case (1) :
                unit.modifier().fill(bottom,bottom.add(1,0,1).withY(height+1), Block.ALLIUM);
                break;
            case (2) :
                unit.modifier().fill(bottom,bottom.add(1,0,1).withY(height+1), Block.AZURE_BLUET);
                break;
            case (3):
                unit.modifier().fill(bottom,bottom.add(1,0,1).withY(height+1), Block.POPPY);
                break;
            case(4):
                unit.modifier().fill(bottom,bottom.add(1,0,1).withY(height+1), Block.CORNFLOWER);
                break;
            default:
                break;
        }
        unit.modifier().fill(bottom, bottom.add(1,0,1).withY(height), Block.GRASS_BLOCK);
        unit.modifier().fill(bottom,bottom.add(1,0,1).withY(height-1), Block.DIRT);
        fillUnderground(unit,bottom,height);
    }

}
