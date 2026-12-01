package com.google.gson;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l12) {
            return l12 == null ? JsonNull.INSTANCE : new JsonPrimitive(l12);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l12) {
            return l12 == null ? JsonNull.INSTANCE : new JsonPrimitive(l12.toString());
        }
    };

    public abstract JsonElement serialize(Long l12);
}
