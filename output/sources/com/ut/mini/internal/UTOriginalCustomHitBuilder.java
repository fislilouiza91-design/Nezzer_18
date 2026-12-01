package com.ut.mini.internal;

import androidx.appcompat.view.menu.c;
import com.ut.mini.UTHitBuilders;
import java.util.HashMap;
import java.util.Map;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTOriginalCustomHitBuilder extends UTHitBuilders.UTHitBuilder {
    public UTOriginalCustomHitBuilder(String str, int i12, String str2, String str3, String str4, Map<String, String> map) {
        if (!m.e(str)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_PAGE, str);
        }
        if (i12 == 1010 || i12 == 1023) {
            map = map == null ? new HashMap<>() : map;
            map.put("_original_eid", "" + i12);
        }
        super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_EVENT_ID, c.a(i12, ""));
        if (!m.e(str2)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG1, str2);
        }
        if (!m.e(str3)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG2, str3);
        }
        if (!m.e(str4)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG3, str4);
        }
        super.setProperties(map);
    }
}
