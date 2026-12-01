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

    @GuardedBy("ConfigurationContentLoader.class")
    public static final androidx.collection.a g = new androidx.collection.a();
    public static final String[] h = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public final y c;
    public final Object d;
    public volatile Map e;

    @GuardedBy("this")
    public final ArrayList f;

    public z(ContentResolver contentResolver, Uri uri) {
        y yVar = new y(this);
        this.c = yVar;
        this.d = new Object();
        this.f = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.a = contentResolver;
        this.b = uri;
        contentResolver.registerContentObserver(uri, false, yVar);
    }

    public static z a(ContentResolver contentResolver, Uri uri) {
        z zVar;
        synchronized (z.class) {
            androidx.collection.a aVar = g;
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
            for (z zVar : g.values()) {
                zVar.a.unregisterContentObserver(zVar.c);
            }
            g.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.auth.c0
    public final Object zzb(String str) {
        Map map;
        Object objA;
        Map map2 = this.e;
        if (map2 == null) {
            synchronized (this.d) {
                map2 = this.e;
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
                                } catch (Throwable th) {
                                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                                    throw th;
                                }
                            }
                            map = (Map) objA;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = null;
                        }
                        this.e = map;
                        map2 = map;
                    } catch (Throwable th2) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th2;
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
