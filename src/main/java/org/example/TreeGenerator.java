package org.example;

import net.minestom.server.coordinate.Point;
import net.minestom.server.instance.block.Block;
import net.minestom.server.instance.generator.GenerationUnit;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TreeGenerator {

    private static final Random random = new Random();

    public static void generateTree(Point bottom, GenerationUnit unit){
        int logHeight = random.nextInt(3,7);
        Point topPosition = bottom.add(0,logHeight,0);
        unit.modifier().fill(bottom, topPosition.add(1,0,1), Block.OAK_LOG);
    }




}
