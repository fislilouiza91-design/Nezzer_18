package com.uc.webview.internal.setup;

import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c0 {
    public static String a(ClassLoader classLoader) {
        String str = "";
        try {
            String[][] strArrA = EnvInfo.a(classLoader);
            if (strArrA != null && strArrA.length > 0) {
                for (String[] strArr : strArrA) {
                    str = str + strArr[2];
                }
            }
        } catch (Throwable th) {
            Log.e("LRCI", "lfi failed", th);
        }
        Log.i("LRCI", "nld result:" + str);
        return TextUtils.isEmpty(str) ? str : String.valueOf(str.hashCode());
    }

    public static String a(String str, boolean z) {
        String string = "";
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            File file = new File(str);
            StringBuilder sb = new StringBuilder();
            if (!z) {
                File fileCoreDex = PathUtils.getFileCoreDex(file);
                if (fileCoreDex.exists()) {
                    sb.append("_");
                    sb.append(fileCoreDex.length());
                    sb.append("_");
                    sb.append(fileCoreDex.lastModified());
                }
            }
            File fileCoreLib = PathUtils.getFileCoreLib(PathUtils.getDirCoreLib(file));
            if (fileCoreLib.exists()) {
                sb.append("_");
                sb.append(fileCoreLib.length());
                sb.append("_");
                sb.append(fileCoreLib.lastModified());
            }
            string = sb.toString();
        } catch (Throwable th) {
            Log.e("LRCI", "lfi failed", th);
        }
        Log.i("LRCI", "lfi result:" + string);
        return TextUtils.isEmpty(string) ? string : String.valueOf(string.hashCode());
    }
}
