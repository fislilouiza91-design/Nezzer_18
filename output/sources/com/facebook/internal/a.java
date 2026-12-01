package com.facebook.internal;

import android.content.Intent;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C0365a f42549d = new C0365a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static a f42550e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final UUID f42552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Intent f42553c;

    /* JADX INFO: renamed from: com.facebook.internal.a$a, reason: collision with other inner class name */
    public static final class C0365a {
        /* JADX WARN: Code duplicated, block: B:19:0x0024  */
        /* JADX WARN: Code duplicated, block: B:20:0x0026  */
        /* JADX WARN: Code duplicated, block: B:30:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public final synchronized boolean a(a aVar) {
            a aVar2;
            boolean z12;
            if (dh1.a.b(a.class)) {
                aVar2 = null;
                if (!dh1.a.b(a.class)) {
                    try {
                        a.f42550e = aVar;
                    } catch (Throwable th2) {
                        dh1.a.a(a.class, th2);
                    }
                }
                if (aVar2 != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            } else {
                try {
                    aVar2 = a.f42550e;
                } catch (Throwable th3) {
                    dh1.a.a(a.class, th3);
                    aVar2 = null;
                }
                if (!dh1.a.b(a.class)) {
                    a.f42550e = aVar;
                }
                if (aVar2 != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            throw th;
            return z12;
        }
    }

    public a(int i12) {
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.i.e(uuidRandomUUID, "randomUUID()");
        this.f42551a = i12;
        this.f42552b = uuidRandomUUID;
    }

    @NotNull
    public final UUID a() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return this.f42552b;
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
            return null;
        }
    }

    public final void b() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            f42549d.a(this);
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }
}
