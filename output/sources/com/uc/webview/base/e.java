package com.uc.webview.base;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f49162b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f49161a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f49163c = new ArrayList(9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f49164d = new ArrayList(5);

    public e(String str, Throwable th2) {
        b("k_ct", "exception");
        b("k_ac", str);
        this.f49162b = th2;
    }

    public final e a(String str, String str2) {
        this.f49164d.add(str + ":\n" + str2);
        return this;
    }

    public final e b(String str, String str2) {
        this.f49163c.add(str + ": " + str2);
        return this;
    }

    public final StringBuffer a() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f49163c.iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
            stringBuffer.append("\n");
        }
        stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\nException message:\nBack traces starts.\n");
        Throwable th2 = this.f49162b;
        int i12 = Log.f49150c;
        int i13 = com.uc.webview.base.klog.d.f49202h;
        stringBuffer.append(android.util.Log.getStackTraceString(th2));
        stringBuffer.append("Back traces ends.\n");
        for (String str : this.f49164d) {
            stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            stringBuffer.append(str);
            stringBuffer.append("\n");
        }
        return stringBuffer;
    }
}
