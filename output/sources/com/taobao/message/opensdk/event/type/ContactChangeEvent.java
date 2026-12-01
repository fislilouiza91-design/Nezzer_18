package com.taobao.message.opensdk.event.type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ContactChangeEvent {
    public long contactId;
    public Type type;

    public enum Type {
        UPDATE,
        ACCEPT,
        DELETE,
        RELATION
    }

    public ContactChangeEvent(Type type, long j12) {
        this.type = type;
        this.contactId = j12;
    }
}
