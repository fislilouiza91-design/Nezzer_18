package com.aliexpress.module.home.debug;

import android.app.Activity;
import java.util.List;
import yl.i1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e implements d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31217c;

    public /* synthetic */ e(Object obj, Object obj2, int i12) {
        this.f31215a = i12;
        this.f31216b = obj;
        this.f31217c = obj2;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) {
        switch (this.f31215a) {
            case 0:
                return v.i((Activity) this.f31216b, (List) this.f31217c, (d61.f.e) bVar);
            default:
                return i1.a((String) this.f31216b, (i1) this.f31217c, (d61.f.e) bVar);
        }
    }
}
