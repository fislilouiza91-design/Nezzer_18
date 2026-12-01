package ij;

import com.alibaba.felin.optional.dialog.GravityEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static c f55998f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GravityEnum f55999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GravityEnum f56000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GravityEnum f56001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GravityEnum f56002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public GravityEnum f56003e;

    public static c a(boolean z12) {
        if (f55998f == null && z12) {
            c cVar = new c();
            GravityEnum gravityEnum = GravityEnum.START;
            cVar.f55999a = gravityEnum;
            cVar.f56000b = gravityEnum;
            cVar.f56001c = gravityEnum;
            cVar.f56002d = gravityEnum;
            cVar.f56003e = gravityEnum;
            f55998f = cVar;
        }
        return f55998f;
    }
}
