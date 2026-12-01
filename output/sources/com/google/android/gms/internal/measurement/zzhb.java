package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzhb {

    @GuardedBy("DirectBootUtils.class")
    private static UserManager zza;
    private static volatile boolean zzb = !zzb();

    private zzhb() {
    }

    /* JADX WARN: Code duplicated, block: B:32:0x004a A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x0029, B:34:0x004e, B:35:0x0050, B:24:0x002f, B:26:0x0035, B:32:0x004a, B:30:0x0043), top: B:41:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x004e A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x0029, B:34:0x004e, B:35:0x0050, B:24:0x002f, B:26:0x0035, B:32:0x004a, B:30:0x0043), top: B:41:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0053 A[RETURN] */
    public static boolean zza(Context context) {
        boolean z12;
        if (zzb() && !zzb) {
            synchronized (zzhb.class) {
                try {
                    if (zzb) {
                        return false;
                    }
                    int i12 = 1;
                    while (true) {
                        if (i12 <= 2) {
                            if (zza == null) {
                                zza = (UserManager) context.getSystemService(UserManager.class);
                            }
                            UserManager userManager = zza;
                            if (userManager == null) {
                                z12 = true;
                            } else {
                                try {
                                    z12 = userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle());
                                    if (z12) {
                                        zza = null;
                                    }
                                } catch (NullPointerException unused) {
                                    zza = null;
                                    i12++;
                                }
                            }
                            if (z12) {
                                zzb = true;
                            }
                            if (!z12) {
                                return true;
                            }
                        }
                        if (z12) {
                            zza = null;
                        }
                        if (z12) {
                            zzb = true;
                        }
                        if (!z12) {
                            return true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 24)
    public static boolean zzb() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
