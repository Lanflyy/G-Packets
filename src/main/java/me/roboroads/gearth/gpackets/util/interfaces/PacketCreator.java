package me.roboroads.gearth.gpackets.util.interfaces;

import gearth.protocol.HPacket;
import me.roboroads.gearth.gpackets.api.Headers;

public interface PacketCreator {
    HPacket toPacket();
    Headers getHeader();
}
