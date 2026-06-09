package electron.neutrus.event;

import electron.neutrus.Neutrus;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientChatReceivedEvent;

import java.util.Locale;
import java.util.Set;

@EventBusSubscriber(modid = Neutrus.MODID, bus = EventBusSubscriber.Bus.GAME)
public class ModEvents {

    private static final Set<String> BLOCKED = Set.of(
            "PRIDE",
            "LGBT",
            "GAY",
            "LESBIAN",
            "TRANS"
    );

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onChat(ClientChatReceivedEvent event) {

        if (!event.isSystem()) return;

        String msg = event.getMessage().getString().toUpperCase(Locale.ROOT);

        for (String blocked : BLOCKED) {
            if (msg.contains(blocked)) {
                event.setCanceled(true);
                return;
            }
        }
    }

}
