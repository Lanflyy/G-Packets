package me.roboroads.gearth.gpackets.util.interfaces;

import me.roboroads.gearth.gpackets.util.JsonUtils;

public interface JsonSerializable {
    static <T> T fromJson(Class<T> self, String json) {
        return JsonUtils.parse(self, json);
    }

    default String toJson() {
        return JsonUtils.stringify(this);
    }
}
