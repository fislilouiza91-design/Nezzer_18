package com.aliexpress.android.data;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Trigger implements Serializable {
    public static final String ACTION_TYPE_APPOUT = "appOut";
    public static final String ACTION_TYPE_LEAVE = "leave";
    public static final String ACTION_TYPE_PV = "pv";

    @Nullable
    public String actionType;

    @Nullable
    public List<String> scenes;

    public Trigger() {
    }

    public Trigger(String str, List<String> list) {
        this.actionType = str;
        this.scenes = list;
    }
}
