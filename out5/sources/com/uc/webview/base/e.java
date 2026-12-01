package com.uc.webview.base;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public final Throwable b;
    public boolean a = true;
    public final ArrayList c = new ArrayList(9);
    public final ArrayList d = new ArrayList(5);

    public e(String str, Throwable th) {
        b("k_ct", "exception");
        b("k_ac", str);
        this.b = th;
    }

    public final e a(String str, String str2) {
        this.d.add(str + ":\n" + str2);
        return this;
    }

    public final e b(String str, String str2) {
        this.c.add(str + ": " + str2);
        return this;
    }

    public final StringBuffer a() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
            stringBuffer.append("\n");
        }
        stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\nException message:\nBack traces starts.\n");
        Throwable th = this.b;
        int i = Log.c;
        int i2 = com.uc.webview.base.klog.d.h;
        stringBuffer.append(android.util.Log.getStackTraceString(th));
        stringBuffer.append("Back traces ends.\n");
        for (String str : this.d) {
            stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            stringBuffer.append(str);
            stringBuffer.append("\n");
        }
        return stringBuffer;
    }
}
