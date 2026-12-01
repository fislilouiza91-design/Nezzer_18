package com.aliexpress.app.optimize.startup.abtest;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements zg0.c, zg0.d {
    public final /* synthetic */ int a;

    public void onConfigUpdate(String str) {
        switch (this.a) {
            case 1:
                uw.b.a(str);
                break;
            default:
                wq0.a.a(str);
                break;
        }
    }

    public void onConfigUpdate(String str, Map map) {
        d.d(str, map);
    }
}
