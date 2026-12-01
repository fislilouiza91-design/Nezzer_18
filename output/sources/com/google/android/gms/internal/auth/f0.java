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

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("GservicesLoader.class")
    public static f0 f43633c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Context f43634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final e0 f43635b;

    public f0() {
        this.f43634a = null;
        this.f43635b = null;
    }

    public static f0 a(Context context) {
        f0 f0Var;
        synchronized (f0.class) {
            try {
                if (f43633c == null) {
                    f43633c = PermissionChecker.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new f0(context) : new f0();
                }
                f0Var = f43633c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f0Var;
    }

    public static synchronized void c() {
        Context context;
        try {
            f0 f0Var = f43633c;
            if (f0Var != null && (context = f0Var.f43634a) != null && f0Var.f43635b != null) {
                context.getContentResolver().unregisterContentObserver(f43633c.f43635b);
            }
            f43633c = null;
        } catch (Throwable th2) {
            throw th2;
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
        Context context = this.f43634a;
        if (context != null) {
            UserManager userManager = w.f43744a;
            if (Build.VERSION.SDK_INT >= 24 && !w.f43745b) {
                synchronized (w.class) {
                    try {
                        if (!w.f43745b) {
                            int i12 = 1;
                            while (true) {
                                boolean z12 = false;
                                if (i12 <= 2) {
                                    if (w.f43744a == null) {
                                        w.f43744a = (UserManager) context.getSystemService(UserManager.class);
                                    }
                                    UserManager userManager2 = w.f43744a;
                                    if (userManager2 == null) {
                                        z12 = true;
                                    } else {
                                        try {
                                            if (userManager2.isUserUnlocked() || !userManager2.isUserRunning(Process.myUserHandle())) {
                                                z12 = true;
                                            }
                                        } catch (NullPointerException unused) {
                                            w.f43744a = null;
                                            i12++;
                                        }
                                    }
                                    if (z12) {
                                        w.f43745b = true;
                                    }
                                    if (!z12) {
                                    }
                                }
                                if (z12) {
                                    w.f43744a = null;
                                }
                                if (z12) {
                                    w.f43745b = true;
                                }
                                if (!z12) {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            try {
                ?? r1 = new Object() { // from class: com.google.android.gms.internal.auth.d0
                    public final Object a() {
                        f0 f0Var = this.f43619a;
                        String str2 = str;
                        ContentResolver contentResolver = f0Var.f43634a.getContentResolver();
                        Uri uri = t.f43714a;
                        synchronized (t.class) {
                            try {
                                String str3 = null;
                                if (t.f43718e == null) {
                                    t.f43717d.set(false);
                                    t.f43718e = new HashMap(16, 1.0f);
                                    t.f43723j = new Object();
                                    contentResolver.registerContentObserver(t.f43714a, true, new s(null));
                                } else if (t.f43717d.getAndSet(false)) {
                                    t.f43718e.clear();
                                    t.f43719f.clear();
                                    t.f43720g.clear();
                                    t.f43721h.clear();
                                    t.f43722i.clear();
                                    t.f43723j = new Object();
                                }
                                Object obj = t.f43723j;
                                if (t.f43718e.containsKey(str2)) {
                                    String str4 = (String) t.f43718e.get(str2);
                                    if (str4 != null) {
                                        str3 = str4;
                                    }
                                    return str3;
                                }
                                int length = t.f43724k.length;
                                Cursor cursorQuery = contentResolver.query(t.f43714a, null, null, new String[]{str2}, null);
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
                                    } catch (Throwable th3) {
                                        cursorQuery.close();
                                        throw th3;
                                    }
                                }
                                return null;
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                };
                try {
                    objA = r1.a();
                } catch (SecurityException unused2) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        objA = r1.a();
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
        this.f43634a = context;
        e0 e0Var = new e0(null);
        this.f43635b = e0Var;
        context.getContentResolver().registerContentObserver(t.f43714a, true, e0Var);
    }
}
