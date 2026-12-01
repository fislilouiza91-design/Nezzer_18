package com.aliexpress.module.myae.anc;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f32476c;

    public /* synthetic */ d0(int i12, Serializable serializable, Object obj) {
        this.f32474a = i12;
        this.f32475b = obj;
        this.f32476c = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32474a) {
            case 0:
                e0.h((e0) this.f32475b, (JSONObject) this.f32476c);
                break;
            default:
                ze0.g.f((android.taobao.windvane.webview.h) this.f32475b, (String) this.f32476c);
                break;
        }
    }
}
