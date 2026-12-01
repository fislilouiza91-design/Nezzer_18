package com.alibaba.global.payment.sdk.front.repo;

import android.graphics.drawable.Drawable;
import com.alibaba.fastjson.JSONObject;
import ek.f;
import java.io.Serializable;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements f.a, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f11126b;

    public /* synthetic */ a(Object obj, Serializable serializable) {
        this.f11125a = obj;
        this.f11126b = serializable;
    }

    @Override // ek.f.a
    public Object a(f.d dVar) {
        return b.i((b) this.f11125a, (JSONObject) this.f11126b, dVar);
    }

    public void accept(Object obj) {
        lq0.a.q1((lq0.a) this.f11125a, (String) this.f11126b, (Drawable) obj);
    }
}
