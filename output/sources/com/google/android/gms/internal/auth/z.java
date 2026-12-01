package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z implements c0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("ConfigurationContentLoader.class")
    public static final androidx.collection.a f43757g = new androidx.collection.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f43758h = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f43759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f43760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f43761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f43762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Map f43763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    public final ArrayList f43764f;

    public z(ContentResolver contentResolver, Uri uri) {
        y yVar = new y(this);
        this.f43761c = yVar;
        this.f43762d = new Object();
        this.f43764f = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f43759a = contentResolver;
        this.f43760b = uri;
        contentResolver.registerContentObserver(uri, false, yVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static z a(ContentResolver contentResolver, Uri uri) {
        z zVar;
        synchronized (z.class) {
            androidx.collection.a aVar = f43757g;
            zVar = (z) aVar.get(uri);
            if (zVar == null) {
                try {
                    z zVar2 = new z(contentResolver, uri);
                    try {
                        aVar.put(uri, zVar2);
                    } catch (SecurityException unused) {
                    }
                    zVar = zVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return zVar;
    }

    public static synchronized void b() {
        try {
            for (V v12 : f43757g.values()) {
                v12.f43759a.unregisterContentObserver(v12.f43761c);
            }
            f43757g.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.auth.c0
    public final Object zzb(String str) {
        Map map;
        Object objA;
        Map map2 = this.f43763e;
        if (map2 == null) {
            synchronized (this.f43762d) {
                map2 = this.f43763e;
                if (map2 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            com.alibaba.android.bindingx.core.internal.t tVar = new com.alibaba.android.bindingx.core.internal.t(this);
                            try {
                                objA = tVar.a();
                            } catch (SecurityException unused) {
                                long jClearCallingIdentity = Binder.clearCallingIdentity();
                                try {
                                    objA = tVar.a();
                                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                                } catch (Throwable th2) {
                                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                                    throw th2;
                                }
                            }
                            map = (Map) objA;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = null;
                        }
                        this.f43763e = map;
                        map2 = map;
                    } catch (Throwable th3) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th3;
                    }
                }
            }
        }
        if (map2 == null) {
            map2 = Collections.EMPTY_MAP;
        }
        return (String) map2.get(str);
    }
}
