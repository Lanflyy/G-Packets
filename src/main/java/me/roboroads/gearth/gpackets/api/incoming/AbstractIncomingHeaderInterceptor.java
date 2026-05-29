package me.roboroads.gearth.gpackets.api.incoming;

import gearth.extensions.ExtensionForm;
import gearth.protocol.HMessage.Direction;
import me.roboroads.gearth.gpackets.api.AbstractHeaderInterceptor;
import me.roboroads.gearth.gpackets.util.interfaces.PacketCreator;

public abstract class AbstractIncomingHeaderInterceptor<T extends PacketCreator> extends AbstractHeaderInterceptor<T> {

	protected AbstractIncomingHeaderInterceptor(Class<T> packetClass) {
		super(packetClass);
	}

	protected void intercept(ExtensionForm extension, PacketListener<T> listener) {
		intercept(extension, Direction.TOCLIENT, listener);
    }
}
