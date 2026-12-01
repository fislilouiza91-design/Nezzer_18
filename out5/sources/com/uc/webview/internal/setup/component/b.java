package com.uc.webview.internal.setup.component;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.io.PathUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {
    public static final String a;

    static {
        a = "U4BaseCache0".concat(EnvInfo.is64Bit() ? "Arm64" : "Arm32");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    public static l1 a(j0 j0Var) {
        i0 i0Var;
        File[] fileArrListFiles;
        Context context = EnvInfo.getContext();
        HashMap map = PathUtils.a;
        File file = new File(PathUtils.getDirRoot(context), ".u4patch");
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new a())) == null || fileArrListFiles.length == 0) {
            i0Var = null;
        } else {
            String str = a;
            String strA = com.uc.webview.base.w.a(str, "");
            if (!TextUtils.isEmpty(strA)) {
                File file2 = new File(file, strA);
                if (!file2.exists()) {
                    j0Var.a(-277, new t(strA, null));
                } else if (file2.isDirectory() && !new File(file2, Long.toString(k2.a(file2))).exists()) {
                    j0Var.a(-278, new t(strA, null));
                }
                try {
                    com.uc.webview.base.w.a().a(str, "").a();
                } catch (Throwable unused) {
                }
                strA = null;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    if (TextUtils.isEmpty(strA) || !strA.equals(file3.getName())) {
                        file3.getName();
                        if (file3.isDirectory()) {
                            com.uc.webview.base.io.h.a("U4Patch", file3, false, (ArrayList) null);
                        } else {
                            file3.delete();
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (TextUtils.isEmpty(strA)) {
                i0Var = null;
            } else {
                File file4 = new File(file, strA);
                i0Var = new i0(strA);
                i0Var.c = file4;
            }
        }
        if (i0Var == null) {
            return null;
        }
        String str2 = a;
        return new l1(new r1(str2, 99, 0, str2, ""), i0Var, false);
    }
}
