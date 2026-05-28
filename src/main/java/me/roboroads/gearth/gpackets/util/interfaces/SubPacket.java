package me.roboroads.gearth.gpackets.util.interfaces;

import gearth.protocol.HPacket;

public interface SubPacket {
    void appendPacket(HPacket packet);
}
