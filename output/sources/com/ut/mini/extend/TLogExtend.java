package com.ut.mini.extend;

import com.ut.mini.internal.LogAdapter;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogExtend {
    public static void registerTLog() {
        if (UTExtendSwitch.bTlogExtend) {
            e.f65686b = new LogAdapter();
        }
    }
}
