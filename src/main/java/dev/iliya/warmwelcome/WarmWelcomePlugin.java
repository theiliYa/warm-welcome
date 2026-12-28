package dev.iliya.warmwelcome;

import java.time.Duration;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.title.Title;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class WarmWelcomePlugin extends JavaPlugin implements Listener {

    private final MiniMessage miniMessage = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("WarmWelcome enabled.");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        // Replace the vanilla messages so the ones from config.yml are used.
        event.joinMessage(null);

        boolean firstJoin = !player.hasPlayedBefore();
        announce(firstJoin ? "messages.first-join" : "messages.join", player);

        boolean titleEnabled = getConfig().getBoolean("title.enabled", false);
        boolean titleOnlyFirstJoin = getConfig().getBoolean("title.only-first-join", false);
        if (titleEnabled && (!titleOnlyFirstJoin || firstJoin)) {
            Component title = format(getConfig().getString("title.title", ""), player);
            Component subtitle = format(getConfig().getString("title.subtitle", ""), player);
            Title.Times times = Title.Times.times(
                    ticksToDuration(getConfig().getLong("title.fade-in-ticks", 10)),
                    ticksToDuration(getConfig().getLong("title.stay-ticks", 60)),
                    ticksToDuration(getConfig().getLong("title.fade-out-ticks", 10))
            );
            player.showTitle(Title.title(title, subtitle, times));
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        event.quitMessage(null);
        announce("messages.quit", event.getPlayer());
    }

    private void announce(String path, Player player) {
        String template = getConfig().getString(path, "");
        if (template == null || template.isBlank()) {
            return;
        }
        getServer().broadcast(format(template, player));
    }

    private Component format(String template, Player player) {
        return miniMessage.deserialize(
                template,
                Placeholder.unparsed("player", player.getName()),
                Placeholder.unparsed("online", String.valueOf(getServer().getOnlinePlayers().size()))
        );
    }

    private Duration ticksToDuration(long ticks) {
        return Duration.ofMillis(Math.max(0L, ticks) * 50L);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            reloadConfig();
            sender.sendMessage(Component.text("WarmWelcome configuration reloaded.", NamedTextColor.GREEN));
            return true;
        }

        sender.sendMessage(Component.text("Usage: /" + label + " reload", NamedTextColor.YELLOW));
        return true;
    }
}
