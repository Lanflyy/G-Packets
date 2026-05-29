package me.roboroads.gearth.gpackets.api.incoming;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.mockito.ArgumentCaptor;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import gearth.extensions.ExtensionForm;
import gearth.extensions.ExtensionBase.MessageListener;
import gearth.protocol.HMessage;
import gearth.protocol.HPacket;
import me.roboroads.gearth.gpackets.model.incoming.Users;
import me.roboroads.gearth.gpackets.model.incoming.user.User;
import me.roboroads.gearth.gpackets.model.incoming.user.Player;
import me.roboroads.gearth.gpackets.model.enums.Direction;
import me.roboroads.gearth.gpackets.model.enums.Gender;
import me.roboroads.gearth.gpackets.model.enums.UserType;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

@TestInstance(Lifecycle.PER_CLASS)
public class UsersInterceptorTest {
	UsersInterceptor u;

	@BeforeAll
	public void setup() {
		u = new UsersInterceptor();
	}

	@Test
	public void testInterceptor() {
		AtomicReference<Users> interceptedUsers = new AtomicReference<>();

		ExtensionForm extensionForm = mock(ExtensionForm.class);
		u.intercept(extensionForm, new PacketListener<Users>() {
			@Override
			public void onMessageIntercepted(Users entity, HMessage packet) {
				interceptedUsers.set(entity);
			}
		});

		ArgumentCaptor<MessageListener> listenerCaptor = ArgumentCaptor.forClass(MessageListener.class);

		verify(extensionForm).intercept(
				eq(HMessage.Direction.TOCLIENT),
				eq(u.getHeader()),
				listenerCaptor.capture()
		);

		MessageListener messageListener = listenerCaptor.getValue();
		assertNotNull(messageListener);

		Player player = Player.builder()
				.id(123)
				.name("TestUser")
				.custom("custom")
				.figure("figure")
				.roomIndex(1)
				.x(10)
				.y(10)
				.z("0.0")
				.dir(Direction.NORTH)
				.type(UserType.PLAYER)
				.sex(Gender.MALE)
				.groupId(1)
				.groupStatus(1)
				.groupName("groupName")
				.swimFigure("swimFigure")
				.achievementScore(100)
				.isModerator(false)
				.badgeRank(1)
				.build();

		Users users = Users.builder()
				.users(Collections.singletonList(player))
				.build();

		HPacket packet = users.toPacket();
		packet.resetReadIndex();

		HMessage message = new HMessage(packet, HMessage.Direction.TOCLIENT, 0);
		// simulate the interception of the message
		messageListener.act(message);

		Users result = interceptedUsers.get();
		assertNotNull(result, "Users was not intercepted");
		assertEquals(1, result.users().size());

		User resultUser = result.users().get(0);
		assertTrue(resultUser instanceof Player);
		Player resultPlayer = (Player) resultUser;
		assertEquals(123, resultPlayer.id());
		assertEquals("TestUser", resultPlayer.name());
		assertEquals(Gender.MALE, resultPlayer.sex());
	}
}
