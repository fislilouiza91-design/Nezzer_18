package com.aliexpress.android.placeorder.ui.popup;

import android.content.Context;
import android.widget.FrameLayout;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.addon.service.floor.CardFloorContainer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements d5.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f24649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f24650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f24651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24652e;

    public /* synthetic */ a(Object obj, JSONObject jSONObject, FrameLayout frameLayout, Context context, int i12) {
        this.f24648a = i12;
        this.f24652e = obj;
        this.f24649b = jSONObject;
        this.f24650c = frameLayout;
        this.f24651d = context;
    }

    @Override // d5.g
    public final void onNotificationListener(d5.c cVar) {
        switch (this.f24648a) {
            case 0:
                AHEPageDialogFragment.K2((AHEPageDialogFragment) this.f24652e, this.f24649b, this.f24650c, this.f24651d, cVar);
                break;
            default:
                CardFloorContainer.downloadTemplate$lambda$7((CardFloorContainer) this.f24652e, this.f24649b, this.f24650c, this.f24651d, cVar);
                break;
        }
    }
}
