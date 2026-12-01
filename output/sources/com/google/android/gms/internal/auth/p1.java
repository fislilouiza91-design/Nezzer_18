package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p1 implements k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p1 f43690a = new p1();

    @Override // com.google.android.gms.internal.auth.k2
    public final j2 zzb(Class cls) {
        if (!s1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (j2) s1.a(cls.asSubclass(s1.class)).h(3);
        } catch (Exception e12) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e12);
        }
    }

    @Override // com.google.android.gms.internal.auth.k2
    public final boolean zzc(Class cls) {
        return s1.class.isAssignableFrom(cls);
    }
}
