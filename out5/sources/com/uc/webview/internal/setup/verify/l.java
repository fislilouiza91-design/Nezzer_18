package com.uc.webview.internal.setup.verify;

import android.content.Context;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.export.Build;
import com.uc.webview.internal.interfaces.IStartupController;
import com.uc.webview.internal.setup.s0;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {
    public static final HashMap a = new HashMap();

    public static void a(String[] strArr, boolean z) {
        TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CHECK_COMPATIABLE);
        try {
            IStartupController iStartupController = IStartupController.Instance.get();
            if (!z) {
                if (!EnvInfo.g()) {
                    ErrorCode.COMPATIABLE_NOT_SUPPORT_ARCH.report(EnvInfo.i());
                }
                iStartupController.checkCompatiable(Build.Version.NAME, Build.Version.SUPPORT_U4_MIN);
            }
            iStartupController.checkAuthorization(EnvInfo.getContext(), strArr);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void a(Context context, File file, File file2, int i, boolean z) {
        File file3;
        boolean z2;
        String str;
        synchronized (a(file)) {
            try {
                if (i == 0) {
                    Log.d("Verifier", "checkDex disabled");
                    return;
                }
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CHECK_DEX_VALIDITY);
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z3 = 2 == i;
                    if (file2.exists()) {
                        file3 = new File(file2.isDirectory() ? file2 : new File(file2.getParent()), ".qf" + PathUtils.generateName(file2));
                    } else {
                        file3 = null;
                        z3 = true;
                    }
                    StringBuilder sb = new StringBuilder("file:");
                    sb.append(file2.getPath());
                    sb.append(", flag:");
                    sb.append(file3 != null ? file3.getPath() : "null");
                    sb.append(", exists:");
                    sb.append(file3 != null ? Boolean.valueOf(file3.exists()) : "null");
                    sb.append(", ignore:");
                    sb.append(z3);
                    Log.i("Qchk", sb.toString());
                    boolean zExists = (z3 || file3 == null) ? false : file3.exists();
                    if (!zExists) {
                        z2 = z || j.a(context, file2.getAbsolutePath());
                        if (file3 != null) {
                            com.uc.webview.base.io.h.b(file3, "Qchk-sv");
                            if (z2) {
                                com.uc.webview.base.io.h.a(file3, "Qchk-sv");
                            }
                        }
                    } else {
                        com.uc.webview.base.timing.d.a(1L, StartupTimingKeys.CHECK_DEX_VALIDITY_QUICK);
                        z2 = zExists;
                    }
                    StringBuilder sb2 = new StringBuilder("checkDex ");
                    if (z2) {
                        str = "success";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(", cost:");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append(" [");
                    sb2.append(file2.getAbsolutePath());
                    sb2.append("] hitQuick:");
                    sb2.append(zExists);
                    Log.i("Verifier", sb2.toString());
                    if (!z2) {
                        ErrorCode.VERIFY_DEX_FAILED.report();
                    }
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                    }
                } catch (Throwable th) {
                    if (traceEventScoped != null) {
                        try {
                            traceEventScoped.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static boolean a(File file, File file2, File file3, int i, ClassLoader classLoader, boolean z, boolean z2, Object[] objArr) {
        k kVar;
        File file4;
        Object[] objArr2;
        boolean zA;
        String str;
        Object obj;
        File file5;
        File file6;
        synchronized (a(file)) {
            boolean z3 = true;
            try {
                if (i == 0) {
                    Log.d("Verifier", "checkLib disabled");
                    return true;
                }
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CHECK_LIB_VALIDITY);
                String strConcat = null;
                if (file3 == null) {
                    try {
                        File fileCoreLib = PathUtils.getFileCoreLib(file2);
                        if (2 != i) {
                            z3 = false;
                        }
                        kVar = new k(fileCoreLib, z3);
                    } catch (Throwable th) {
                        if (traceEventScoped != null) {
                            try {
                                traceEventScoped.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } else {
                    kVar = null;
                }
                boolean zExists = (kVar == null || kVar.b || (file6 = kVar.a) == null) ? false : file6.exists();
                if (zExists && !z2) {
                    HashMap map = PathUtils.a;
                    String str2 = ".wvf" + GlobalSettings.getStringValue(237);
                    File file7 = new File(file, str2 + "_s");
                    File file8 = new File(file, str2 + "_f");
                    if (!file7.exists() && file8.exists()) {
                        com.uc.webview.base.io.h.b(file8, "FlagMarker-cl");
                        com.uc.webview.base.io.h.b(file7, "FlagMarker-cl");
                        if (!file7.exists()) {
                            file8.exists();
                        }
                    } else {
                        Log.d("Verifier", "checkLibFull: no wvFlag");
                        zExists = false;
                    }
                }
                com.uc.webview.base.timing.d.a(zExists ? 1L : 0L, StartupTimingKeys.CHECK_DEX_VALIDITY_QUICK);
                if (!zExists) {
                    objArr2 = objArr == null ? new Object[2] : objArr;
                    file4 = file2;
                    zA = d.a(file4, file3, classLoader, z, objArr2);
                    if (kVar != null && (file5 = kVar.a) != null) {
                        com.uc.webview.base.io.h.b(file5, "Qchk-sv");
                        if (zA) {
                            com.uc.webview.base.io.h.a(kVar.a, "Qchk-sv");
                        }
                    }
                } else {
                    file4 = file2;
                    com.uc.webview.base.timing.d.a(1L, StartupTimingKeys.CHECK_LIB_VALIDITY_QUICK);
                    objArr2 = objArr;
                    zA = zExists;
                }
                StringBuilder sb = new StringBuilder("checkLib ");
                if (zA) {
                    str = "success";
                } else {
                    str = "failed";
                }
                sb.append(str);
                sb.append(" [");
                sb.append(file4.getAbsolutePath());
                sb.append("] hitQuick:");
                sb.append(zExists);
                Log.i("Verifier", sb.toString());
                if (!zA) {
                    if (objArr2 != null && objArr2.length > 0 && (obj = objArr2[0]) != null) {
                        strConcat = "vrfError=".concat(String.valueOf(obj));
                    }
                    ErrorCode.VERIFY_LIB_FAILED.report(strConcat);
                }
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                return zA;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static Object a(File file) {
        Object obj;
        HashMap map = a;
        synchronized (map) {
            try {
                String absolutePath = file.getAbsolutePath();
                obj = map.get(absolutePath);
                if (obj == null) {
                    obj = new Object();
                    map.put(absolutePath, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public static void a(s0 s0Var) {
        File file;
        if (s0Var == null || 1 == s0Var.c) {
            return;
        }
        Log.d("Verifier", "clearFlags");
        com.uc.webview.base.io.g gVar = s0Var.m;
        if (gVar != null) {
            gVar.a();
        }
        File file2 = s0Var.h;
        File file3 = null;
        if (file2 != null) {
            if (file2.exists()) {
                file = new File(file2.isDirectory() ? file2 : new File(file2.getParent()), ".qf" + PathUtils.generateName(file2));
            } else {
                file = null;
            }
            StringBuilder sb = new StringBuilder("file:");
            sb.append(file2.getPath());
            sb.append(", flag:");
            sb.append(file != null ? file.getPath() : "null");
            sb.append(", exists:");
            sb.append(file != null ? Boolean.valueOf(file.exists()) : "null");
            sb.append(", ignore:true");
            Log.i("Qchk", sb.toString());
            if (file != null) {
                com.uc.webview.base.io.h.b(file, "Qchk-cl");
            }
        }
        File file4 = s0Var.l;
        if (file4.exists()) {
            file3 = new File(file4.isDirectory() ? file4 : new File(file4.getParent()), ".qf" + PathUtils.generateName(file4));
        }
        StringBuilder sb2 = new StringBuilder("file:");
        sb2.append(file4.getPath());
        sb2.append(", flag:");
        sb2.append(file3 != null ? file3.getPath() : "null");
        sb2.append(", exists:");
        sb2.append(file3 != null ? Boolean.valueOf(file3.exists()) : "null");
        sb2.append(", ignore:true");
        Log.i("Qchk", sb2.toString());
        if (file3 == null) {
            return;
        }
        com.uc.webview.base.io.h.b(file3, "Qchk-cl");
    }
}
