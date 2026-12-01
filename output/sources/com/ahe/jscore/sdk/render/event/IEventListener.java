package com.ahe.jscore.sdk.render.event;

import com.ahe.jscore.jni.JSValue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface IEventListener {
    void addEventListener(String str, JSValue jSValue);

    void clearEventListeners(String str);

    void removeEventListener(String str, JSValue jSValue);
}
