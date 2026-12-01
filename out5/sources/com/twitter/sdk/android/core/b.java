package com.twitter.sdk.android.core;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import com.twitter.sdk.android.core.internal.oauth.OAuth2Token;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements JsonSerializer<a>, JsonDeserializer<a> {
    public static final HashMap b;
    public final Gson a = new Gson();

    static {
        HashMap map = new HashMap();
        b = map;
        map.put("oauth1a", TwitterAuthToken.class);
        map.put("oauth2", OAuth2Token.class);
        map.put("guest", GuestAuthToken.class);
    }

    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        String asString = asJsonObject.getAsJsonPrimitive("auth_type").getAsString();
        return (a) this.a.fromJson(asJsonObject.get("auth_token"), (Class) b.get(asString));
    }

    public final JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        String str;
        a aVar = (a) obj;
        JsonObject jsonObject = new JsonObject();
        Class<?> cls = aVar.getClass();
        for (Map.Entry entry : b.entrySet()) {
            if (((Class) entry.getValue()).equals(cls)) {
                str = (String) entry.getKey();
                jsonObject.addProperty("auth_type", str);
                jsonObject.add("auth_token", this.a.toJsonTree(aVar));
                return jsonObject;
            }
        }
        str = "";
        jsonObject.addProperty("auth_type", str);
        jsonObject.add("auth_token", this.a.toJsonTree(aVar));
        return jsonObject;
    }
}
