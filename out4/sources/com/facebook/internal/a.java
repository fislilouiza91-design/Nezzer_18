package com.facebook.internal;

import android.content.Intent;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    @NotNull
    public static final C0020a d = new C0020a();

    @Nullable
    public static a e;
    public final int a;

    @NotNull
    public final UUID b;

    @Nullable
    public Intent c;

    /* JADX INFO: renamed from: com.facebook.internal.a$a, reason: collision with other inner class name */
    public static final class C0020a {
        public final synchronized boolean a(a aVar) {
            a aVar2;
            try {
                if (dh1.a.b(a.class)) {
                    aVar2 = null;
                } else {
                    try {
                        aVar2 = a.e;
                    } catch (Throwable th) {
                        dh1.a.a(a.class, th);
                        aVar2 = null;
                    }
                }
                if (!dh1.a.b(a.class)) {
                    try {
                        a.e = aVar;
                    } catch (Throwable th2) {
                        dh1.a.a(a.class, th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
            return aVar2 != null;
        }
    }

    public a(int i) {
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.i.e(uuidRandomUUID, "randomUUID()");
        this.a = i;
        this.b = uuidRandomUUID;
    }

    @NotNull
    public final UUID a() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return this.b;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final void b() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            d.a(this);
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
