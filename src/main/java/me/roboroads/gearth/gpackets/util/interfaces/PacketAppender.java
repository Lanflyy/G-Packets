package me.roboroads.gearth.gpackets.util.interfaces;

import gearth.protocol.HPacket;

public interface PacketAppender {
    void appendToPacket(HPacket packet);
}
