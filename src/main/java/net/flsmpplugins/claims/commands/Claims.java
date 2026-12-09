package net.flsmpplugins.claims.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

/*

The command `/claims` will let a player claim a chunk.

 */
public class Claims {
    LiteralArgumentBuilder<CommandSourceStack> claimsCommandRoot = Commands.literal("claims");
}
