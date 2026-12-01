package com.alibaba.global.util;

import com.twitter.sdk.android.core.identity.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TrackParams extends HashMap<String, String> {
    public TrackParams() {
        putAll((HashMap) b.b().f49075a);
    }

    public TrackParams(Map<String, String> map) {
        putAll(map);
        putAll((HashMap) b.b().f49075a);
    }
}
