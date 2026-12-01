package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import java.util.HashMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 implements c0 {

    @GuardedBy("GservicesLoader.class")
    public static f0 c;

    @Nullable
    public final Context a;

    @Nullable
    public final e0 b;

    public f0() {
        this.a = null;
        this.b = null;
    }

    public static f0 a(Context context) {
        f0 f0Var;
        synchronized (f0.class) {
            try {
                if (c == null) {
                    c = PermissionChecker.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new f0(context) : new f0();
                }
                f0Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f0Var;
    }

    public static synchronized void c() {
        Context context;
        try {
            f0 f0Var = c;
            if (f0Var != null && (context = f0Var.a) != null && f0Var.b != null) {
                context.getContentResolver().unregisterContentObserver(c.b);
            }
            c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0051 A[Catch: all -> 0x001c, TryCatch #3 {all -> 0x001c, blocks: (B:11:0x0016, B:13:0x001a, B:20:0x0023, B:22:0x0027, B:23:0x002f, B:35:0x0051, B:36:0x0053, B:26:0x0035, B:28:0x003b, B:31:0x0047, B:33:0x004d), top: B:59:0x0016, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0056  */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.auth.d0] */
    @Override // com.google.android.gms.internal.auth.c0
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String zzb(final String str) {
        Object objA;
        Context context = this.a;
        if (context != null) {
            UserManager userManager = w.a;
            if (Build.VERSION.SDK_INT >= 24 && !w.b) {
                synchronized (w.class) {
                    try {
                        if (!w.b) {
                            int i = 1;
                            while (true) {
                                boolean z = false;
                                if (i <= 2) {
                                    if (w.a == null) {
                                        w.a = (UserManager) context.getSystemService(UserManager.class);
                                    }
                                    UserManager userManager2 = w.a;
                                    if (userManager2 == null) {
                                        z = true;
                                    } else {
                                        try {
                                            if (userManager2.isUserUnlocked() || !userManager2.isUserRunning(Process.myUserHandle())) {
                                                z = true;
                                            }
                                        } catch (NullPointerException unused) {
                                            w.a = null;
                                            i++;
                                        }
                                    }
                                    if (z) {
                                        w.b = true;
                                    }
                                    if (!z) {
                                    }
                                }
                                if (z) {
                                    w.a = null;
                                }
                                if (z) {
                                    w.b = true;
                                }
                                if (!z) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            try {
                ?? r0 = new Object() { // from class: com.google.android.gms.internal.auth.d0
                    public final Object a() {
                        f0 f0Var = this.a;
                        String str2 = str;
                        ContentResolver contentResolver = f0Var.a.getContentResolver();
                        Uri uri = t.a;
                        synchronized (t.class) {
                            try {
                                String str3 = null;
                                if (t.e == null) {
                                    t.d.set(false);
                                    t.e = new HashMap(16, 1.0f);
                                    t.j = new Object();
                                    contentResolver.registerContentObserver(t.a, true, new s(null));
                                } else if (t.d.getAndSet(false)) {
                                    t.e.clear();
                                    t.f.clear();
                                    t.g.clear();
                                    t.h.clear();
                                    t.i.clear();
                                    t.j = new Object();
                                }
                                Object obj = t.j;
                                if (t.e.containsKey(str2)) {
                                    String str4 = (String) t.e.get(str2);
                                    if (str4 != null) {
                                        str3 = str4;
                                    }
                                    return str3;
                                }
                                int length = t.k.length;
                                Cursor cursorQuery = contentResolver.query(t.a, null, null, new String[]{str2}, null);
                                if (cursorQuery != null) {
                                    try {
                                        if (!cursorQuery.moveToFirst()) {
                                            t.a(obj, str2, null);
                                            cursorQuery.close();
                                            return null;
                                        }
                                        String string = cursorQuery.getString(1);
                                        cursorQuery.close();
                                        if (string != null && string.equals(null)) {
                                            string = null;
                                        }
                                        t.a(obj, str2, string);
                                        if (string != null) {
                                            return string;
                                        }
                                    } catch (Throwable th2) {
                                        cursorQuery.close();
                                        throw th2;
                                    }
                                }
                                return null;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                };
                try {
                    objA = r0.a();
                } catch (SecurityException unused2) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        objA = r0.a();
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
                return (String) objA;
            } catch (IllegalStateException | NullPointerException | SecurityException unused3) {
                "Unable to read GServices for: ".concat(String.valueOf(str));
            }
        }
        return null;
    }

    public f0(Context context) {
        this.a = context;
        e0 e0Var = new e0(null);
        this.b = e0Var;
        context.getContentResolver().registerContentObserver(t.a, true, e0Var);
    }
}
