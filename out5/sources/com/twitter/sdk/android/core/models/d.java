package com.twitter.sdk.android.core.models;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements JsonSerializer<c>, JsonDeserializer<c> {
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (!jsonElement.isJsonObject()) {
            return new c();
        }
        Set<Map.Entry> setEntrySet = jsonElement.getAsJsonObject().entrySet();
        HashMap map = new HashMap(32);
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            JsonObject asJsonObject = ((JsonElement) entry.getValue()).getAsJsonObject();
            JsonElement jsonElement2 = asJsonObject.get("type");
            Object objDeserialize = null;
            if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                String asString = jsonElement2.getAsString();
                asString.getClass();
                switch (asString) {
                    case "STRING":
                        objDeserialize = jsonDeserializationContext.deserialize(asJsonObject.get("string_value"), String.class);
                        break;
                    case "USER":
                        objDeserialize = jsonDeserializationContext.deserialize(asJsonObject.get("user_value"), h.class);
                        break;
                    case "IMAGE":
                        objDeserialize = jsonDeserializationContext.deserialize(asJsonObject.get("image_value"), e.class);
                        break;
                    case "BOOLEAN":
                        objDeserialize = jsonDeserializationContext.deserialize(asJsonObject.get("boolean_value"), Boolean.class);
                        break;
                }
            }
            map.put(str, objDeserialize);
        }
        return new c(map);
    }

    public final /* bridge */ /* synthetic */ JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        return null;
    }
}
