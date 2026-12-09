package net.flsmpplugins.claims.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

/*

The command `/claim` will let a player claim and manipulate chunk claims.
Each player has a set of 

*/

public class Claim {
    LiteralArgumentBuilder<CommandSourceStack> claimCommandRoot = Commands.literal("claim")
            .then(Commands.argument("name", StringArgumentType.word())
                    .then(Commands.literal("sethome"))
                    .then(Commands.literal("home"))
                    .then(Commands.literal("trust")
                            .then(Commands.argument("username", StringArgumentType.word())))
                    .then(Commands.literal("untrust")
                            .then(Commands.argument("username", StringArgumentType.word())))
                    .then(Commands.literal("info"))
                    .then(Commands.literal("delete")
                            .then(Commands.argument("confirmation", StringArgumentType.word())))
                    .then(Commands.literal("addchunk"))
                    .then(Commands.literal("removechunk"))
                    .then(Commands.literal("settings")
                            .then(Commands.literal("togglepvp"))
                            .then(Commands.literal("togglechests")))
            );
}
