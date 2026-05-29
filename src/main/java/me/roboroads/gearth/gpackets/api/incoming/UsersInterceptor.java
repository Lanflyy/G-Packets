package me.roboroads.gearth.gpackets.api.incoming;

import gearth.protocol.HMessage;
import me.roboroads.gearth.gpackets.model.incoming.Users;

public class UsersInterceptor extends AbstractIncomingHeaderInterceptor<Users> {

    public UsersInterceptor() {
        super(Users.class);
    }

    @Override
    protected Users read(HMessage hmessage) {
        return Users.fromPacket(hmessage.getPacket());
    }

    public String getHeader() {
        return this.header;
    }
}
