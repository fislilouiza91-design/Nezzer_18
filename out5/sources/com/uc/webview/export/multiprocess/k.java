package com.uc.webview.export.multiprocess;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {
    public final boolean a;

    public k() {
        Context contextA = com.uc.webview.export.multiprocess.helper.e.a();
        boolean z = false;
        if (contextA != null) {
            try {
                z = contextA.getSharedPreferences("u4app_core", 0).getBoolean("ALT", false);
            } catch (Throwable th) {
                com.uc.webview.export.multiprocess.helper.d.a("u4proc.Utils", "SharedPreferences.getBoolean(%s) failure", "ALT", th);
            }
        }
        this.a = z;
    }

    public final l[] a() {
        String string;
        Context contextA = com.uc.webview.export.multiprocess.helper.e.a();
        if (contextA != null) {
            try {
                if (contextA.getSharedPreferences("u4app_core", 0).getBoolean("enable", false)) {
                    com.uc.webview.export.multiprocess.helper.d.b("PreStartup", "ALT: %b", Boolean.valueOf(this.a));
                    Context contextA2 = com.uc.webview.export.multiprocess.helper.e.a();
                    String string2 = "";
                    if (contextA2 == null) {
                        string = "";
                    } else {
                        try {
                            string = contextA2.getSharedPreferences("u4app_core", 0).getString("proc_ids", "");
                        } catch (Throwable th) {
                            com.uc.webview.export.multiprocess.helper.d.a("u4proc.Utils", "SharedPreferences.getString(%s) failure", "proc_ids", th);
                            string = "";
                        }
                    }
                    if (!TextUtils.isEmpty(string)) {
                        com.uc.webview.export.multiprocess.helper.d.b("PreStartup", "ProcIDs: %s", string);
                        String[] strArrSplit = string.split(",");
                        if (strArrSplit.length != 0) {
                            Context contextA3 = com.uc.webview.export.multiprocess.helper.e.a();
                            if (contextA3 != null) {
                                try {
                                    string2 = contextA3.getSharedPreferences("u4app_core", 0).getString("svc_names", "");
                                } catch (Throwable th2) {
                                    com.uc.webview.export.multiprocess.helper.d.a("u4proc.Utils", "SharedPreferences.getString(%s) failure", "svc_names", th2);
                                }
                            }
                            if (!TextUtils.isEmpty(string2)) {
                                com.uc.webview.export.multiprocess.helper.d.b("PreStartup", "SvcClsNames: %s", string2);
                                String[] strArrSplit2 = string2.split(",");
                                if (strArrSplit2.length != 0 && strArrSplit.length == strArrSplit2.length) {
                                    l[] lVarArr = new l[3];
                                    int i = 0;
                                    while (i < strArrSplit.length) {
                                        String strTrim = strArrSplit[i];
                                        if (strTrim != null) {
                                            strTrim = strTrim.trim();
                                        }
                                        if (strTrim == null || strTrim.length() == 0) {
                                            com.uc.webview.export.multiprocess.helper.d.b("PreStartup", "No. %d proc id is empty", Integer.valueOf(i));
                                            break;
                                        }
                                        int i2 = Integer.parseInt(strTrim);
                                        if (i2 < 0 || i2 >= 3) {
                                            com.uc.webview.export.multiprocess.helper.d.a("PreStartup", "No. %d proc id(%d) is invalid", Integer.valueOf(i), Integer.valueOf(i2));
                                            break;
                                        }
                                        if (lVarArr[i2] != null) {
                                            com.uc.webview.export.multiprocess.helper.d.a("PreStartup", "No. %d proc id(%d) is duplicate", Integer.valueOf(i), Integer.valueOf(i2));
                                            break;
                                        }
                                        String strTrim2 = strArrSplit2[i];
                                        if (strTrim2 != null) {
                                            strTrim2 = strTrim2.trim();
                                        }
                                        if (strTrim2 == null || strTrim2.length() == 0) {
                                            com.uc.webview.export.multiprocess.helper.d.a("PreStartup", "No. %d svc cls name is empty", Integer.valueOf(i));
                                            break;
                                        }
                                        l lVar = new l(i2, strTrim2);
                                        lVarArr[i2] = lVar;
                                        Object[] objArr = {lVar};
                                        if (com.uc.webview.export.multiprocess.helper.d.b) {
                                            String strA = com.uc.webview.export.multiprocess.helper.d.a("Found service setting: %s", objArr);
                                            Throwable thA = com.uc.webview.export.multiprocess.helper.d.a(objArr);
                                            if (thA != null) {
                                                com.uc.webview.export.multiprocess.helper.d.a(2, "PreStartup", strA, thA);
                                            } else {
                                                com.uc.webview.export.multiprocess.helper.d.a(2, "PreStartup", strA, null);
                                            }
                                        }
                                        i++;
                                    }
                                    if (i == strArrSplit.length) {
                                        return lVarArr;
                                    }
                                }
                            }
                        }
                    }
                    com.uc.webview.export.multiprocess.helper.d.a(5, "PreStartup", "PreStartup is disable or can't found service setting", null);
                    return null;
                }
            } catch (Throwable th3) {
                com.uc.webview.export.multiprocess.helper.d.a("u4proc.Utils", "SharedPreferences.getBoolean(%s) failure", "enable", th3);
            }
        }
        com.uc.webview.export.multiprocess.helper.d.a(4, "PreStartup", "PreStartup is disable", null);
        return null;
    }
}
