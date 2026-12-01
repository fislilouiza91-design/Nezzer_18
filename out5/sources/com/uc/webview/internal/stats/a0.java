package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.uc.webview.base.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 {
    public final File a;
    public final com.uc.webview.base.io.a b = new com.uc.webview.base.io.a();

    public a0(File file) {
        this.a = file;
    }

    public final synchronized void a(ArrayList arrayList) {
        com.uc.webview.base.io.d dVar;
        Map map;
        if (arrayList.isEmpty()) {
            int i = Log.c;
            return;
        }
        long length = 0;
        try {
            dVar = new com.uc.webview.base.io.d(this.a, Long.MAX_VALUE, this.b);
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m mVar = (m) it.next();
                    if (!TextUtils.isEmpty(mVar.a) && (map = mVar.b) != null && !map.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(mVar.a);
                        for (Map.Entry entry : mVar.b.entrySet()) {
                            String str = (String) entry.getKey();
                            String str2 = (String) entry.getValue();
                            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                                sb.append("`");
                                sb.append(str);
                                sb.append("`");
                                sb.append(str2);
                            }
                        }
                        String string = sb.toString();
                        length += (long) string.length();
                        int i2 = Log.c;
                        if (dVar.f == null) {
                            dVar.f = new com.uc.webview.base.io.c(dVar, dVar.a, true);
                        }
                        com.uc.webview.base.io.c cVar = dVar.f;
                        if (dVar.d != null) {
                            string = com.uc.webview.base.b.b(string);
                        }
                        cVar.a(string);
                    }
                }
                dVar.a();
            } catch (Throwable th) {
                th = th;
                try {
                    Log.w("a0", "save failed", th);
                    if (dVar != null) {
                        dVar.a();
                    }
                } catch (Throwable th2) {
                    if (dVar != null) {
                        dVar.a();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            dVar = null;
        }
        Log.d("a0", "save size:" + length + ", total:" + this.a.length());
    }

    public final synchronized ArrayList a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        com.uc.webview.base.io.d dVar = null;
        arrayList2 = null;
        try {
            com.uc.webview.base.io.d dVar2 = new com.uc.webview.base.io.d(this.a, Long.MAX_VALUE, this.b);
            try {
                if (!dVar2.c()) {
                    dVar2.b();
                    int i = Log.c;
                    dVar2.a();
                } else {
                    arrayList = new ArrayList();
                    while (true) {
                        try {
                            String strD = dVar2.d();
                            if (strD == null) {
                                break;
                            }
                            String[] strArrSplit = strD.trim().split("`");
                            if (strArrSplit != null && strArrSplit.length >= 3 && strArrSplit.length % 2 == 1) {
                                String str = strArrSplit[0];
                                HashMap map = new HashMap();
                                int i2 = 1;
                                do {
                                    String str2 = strArrSplit[i2];
                                    String str3 = strArrSplit[i2 + 1];
                                    i2 += 2;
                                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                                        map.put(str2, str3);
                                    }
                                } while (i2 < strArrSplit.length);
                                if (!map.isEmpty()) {
                                    arrayList.add(new m(str, map));
                                }
                            } else {
                                Log.w("a0", "load error line data:" + strD);
                            }
                        } catch (Throwable th) {
                            th = th;
                            dVar = dVar2;
                            try {
                                Log.w("a0", "load failed", th);
                                if (dVar != null) {
                                    dVar.a();
                                }
                            } catch (Throwable th2) {
                                if (dVar != null) {
                                    dVar.a();
                                }
                                throw th2;
                            }
                        }
                    }
                    dVar2.a();
                    arrayList2 = arrayList;
                }
            } catch (Throwable th3) {
                th = th3;
                arrayList = null;
            }
        } catch (Throwable th4) {
            th = th4;
            arrayList = null;
        }
        com.uc.webview.base.io.h.b(this.a, "a0".concat("-cl"));
        return arrayList2;
    }
}
