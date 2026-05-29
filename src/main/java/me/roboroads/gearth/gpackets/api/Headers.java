package me.roboroads.gearth.gpackets.api;

import gearth.protocol.HMessage.Direction;
import lombok.AllArgsConstructor;
import lombok.Getter;
import me.roboroads.gearth.gpackets.model.incoming.Users;
import me.roboroads.gearth.gpackets.model.incoming.WiredMovements;
import me.roboroads.gearth.gpackets.api.outgoing.Chat;
import me.roboroads.gearth.gpackets.util.interfaces.PacketCreator;

@AllArgsConstructor
@Getter
public enum Headers {
    USERS("Users", Direction.TOCLIENT, Users.class),
    WIRED_MOVEMENTS("WiredMovements", Direction.TOCLIENT, WiredMovements.class),
    CHAT("Chat", Direction.TOSERVER, Chat.class);

    private final String headerName;
    private final Direction direction;
    private final Class<? extends PacketCreator> packetClass;

    public static Headers fromHeaderName(String headerName) {
        for (Headers h : values()) {
            if (h.headerName.equals(headerName)) {
                return h;
            }
        }
        return null;
    }

    public static Headers fromClass(Class<?> packetClass) {
        for (Headers h : values()) {
            if (h.packetClass.equals(packetClass)) {
                return h;
            }
        }
        return null;
    }
}
