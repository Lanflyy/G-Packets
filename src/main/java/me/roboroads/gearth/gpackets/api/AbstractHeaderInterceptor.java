package me.roboroads.gearth.gpackets.api;

import gearth.extensions.ExtensionForm;
import gearth.protocol.HMessage;
import gearth.protocol.HPacket;
import me.roboroads.gearth.gpackets.api.incoming.PacketListener;
import me.roboroads.gearth.gpackets.util.interfaces.PacketCreator;

public abstract class AbstractHeaderInterceptor<T extends PacketCreator> {

    protected final String header;

    protected AbstractHeaderInterceptor(Class<T> packetClass) {
        Headers headerEnum = Headers.fromClass(packetClass);
        if (headerEnum != null) {
            this.header = headerEnum.headerName();
        } else {
            try {
                this.header = (String) packetClass.getField("HEADER").get(null);
            } catch (Exception e) {
                throw new IllegalArgumentException("Packet class " + packetClass.getName() + " must define a public static final String HEADER field or be registered in Headers", e);
            }
        }
    }

    protected abstract T read(HMessage packet);

    protected void intercept(
            ExtensionForm extension,
            HMessage.Direction direction,
            PacketListener<T> listener
    ) {
        extension.intercept(direction, header, message -> {
        	HPacket packet = message.getPacket();
        	// reset the read index in case the same intercepter has been used by different classes
        	packet.resetReadIndex();
            T entity = read(message);
            listener.onMessageIntercepted(entity, message);
        });
    }
}