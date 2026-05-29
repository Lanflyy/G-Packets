package me.roboroads.gearth.gpackets.model.incoming;

import gearth.protocol.HMessage;
import gearth.protocol.HPacket;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;
import me.roboroads.gearth.gpackets.api.Headers;
import me.roboroads.gearth.gpackets.model.incoming.user.User;
import me.roboroads.gearth.gpackets.util.JsonUtils;
import me.roboroads.gearth.gpackets.util.Utils;
import me.roboroads.gearth.gpackets.util.interfaces.JsonSerializable;
import me.roboroads.gearth.gpackets.util.interfaces.PacketCreator;

import java.util.List;

@Data
@Builder
@Jacksonized
public class Users implements PacketCreator, JsonSerializable {
    List<User> users;

    public static Users fromPacket(HPacket packet) {
        List<User> list = Utils.readList(packet, User::fromPacket);

        return new Users(list);
    }

    public static Users fromJson(String json) {
        return JsonUtils.parse(Users.class, json);
    }

    public HPacket toPacket() {
        HPacket packet = new HPacket(getHeader().headerName(), HMessage.Direction.TOCLIENT);

        packet.appendInt(users.size());
        for (User user : users) {
            user.appendToPacket(packet);
        }

        return packet;
    }

	@Override
	public Headers getHeader() {
		return Headers.USERS;
	}
}
