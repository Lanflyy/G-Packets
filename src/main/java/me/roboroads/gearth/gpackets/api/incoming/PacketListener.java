package me.roboroads.gearth.gpackets.api.incoming;

import gearth.protocol.HMessage;

@FunctionalInterface
public interface PacketListener<T> {
    void onMessageIntercepted(T entity, HMessage packet);
}