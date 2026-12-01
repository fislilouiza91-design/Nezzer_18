package com.aliexpress.app.optimize.startup.abtest;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements zg0.c, zg0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25218a;

    @Override // zg0.d
    public void onConfigUpdate(String str) {
        switch (this.f25218a) {
            case 1:
                uw.b.a(str);
                break;
            default:
                wq0.a.a(str);
                break;
        }
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        d.d(str, map);
    }
}
