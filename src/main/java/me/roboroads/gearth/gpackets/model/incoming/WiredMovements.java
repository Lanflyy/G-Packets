package me.roboroads.gearth.gpackets.model.incoming;

import gearth.protocol.HMessage;
import gearth.protocol.HPacket;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;
import me.roboroads.gearth.gpackets.model.incoming.wired.WiredMovement;
import me.roboroads.gearth.gpackets.util.JsonUtils;
import me.roboroads.gearth.gpackets.util.Utils;
import me.roboroads.gearth.gpackets.util.interfaces.JsonSerializable;
import me.roboroads.gearth.gpackets.util.interfaces.PacketCreator;

import java.util.List;

@Data
@Builder
@Jacksonized
public class WiredMovements implements PacketCreator, JsonSerializable {
    public static final String HEADER = "WiredMovements";

    List<WiredMovement> movements;

    public static WiredMovements fromPacket(HPacket packet) {
        return new WiredMovements(Utils.readList(packet, WiredMovement::fromPacket));
    }

    public static WiredMovements fromJson(String json) {
        return JsonUtils.parse(WiredMovements.class, json);
    }

    @Override
    public HPacket toPacket() {
        HPacket packet = new HPacket(HEADER, HMessage.Direction.TOCLIENT);
        packet.appendInt(movements != null ? movements.size() : 0);
        if (movements != null) {
            for (WiredMovement movement : movements) {
                movement.appendToPacket(packet);
            }
        }
        return packet;
    }
}
