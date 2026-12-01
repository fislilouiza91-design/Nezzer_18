package ij;

import com.alibaba.felin.optional.dialog.GravityEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static c f14052f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GravityEnum f14053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GravityEnum f14054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GravityEnum f14055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GravityEnum f14056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public GravityEnum f14057e;

    public static c a(boolean z10) {
        if (f14052f == null && z10) {
            c cVar = new c();
            GravityEnum gravityEnum = GravityEnum.START;
            cVar.f14053a = gravityEnum;
            cVar.f14054b = gravityEnum;
            cVar.f14055c = gravityEnum;
            cVar.f14056d = gravityEnum;
            cVar.f14057e = gravityEnum;
            f14052f = cVar;
        }
        return f14052f;
    }
}
