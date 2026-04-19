package org.example;

import net.minestom.server.command.builder.Command;
import net.minestom.server.command.builder.arguments.ArgumentType;

public class Test extends Command {

    public Test(){
        super("test");

        setDefaultExecutor((sender, context) ->{
            sender.sendMessage("Wow");
        });

        var numberArgument = ArgumentType.Integer("number");

        numberArgument.setCallback((sender, exception) -> {
            final String input = exception.getInput();
            System.out.println("we are here");
            sender.sendMessage(">:(");
        });

        addSyntax((sender, context) -> {
           final int num = context.get(numberArgument);
           sender.sendMessage("Hmmm... Your number is " + num);
        },numberArgument);

    }

}
