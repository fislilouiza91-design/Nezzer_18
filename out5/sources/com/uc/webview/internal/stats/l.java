package com.uc.webview.internal.stats;

import android.os.Message;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {
    public int a;

    static {
        new Random();
    }

    public boolean a(l lVar) {
        return false;
    }

    public abstract l b();

    public void b(l lVar) {
    }

    public abstract r c();

    public boolean d() {
        return !(this instanceof com.uc.webview.stats.j);
    }

    public abstract int e();

    public abstract void f();

    public abstract HashMap g();

    public abstract int h();

    public final void a() {
        String str = c().a;
        l lVarB = b();
        int i = StatsManager.f;
        com.uc.webview.base.task.c.a.a.a.execute(new q(Message.obtain(null, 1, lVarB)));
        f();
    }

    public static String a(String str, HashMap map) {
        if (map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(map.size() * 16);
        if (str.isEmpty()) {
            sb.append(str);
            sb.append(": ");
        }
        sb.append("{");
        for (Object obj : map.keySet()) {
            sb.append(obj);
            sb.append(": ");
            sb.append(map.get(obj));
            sb.append(", ");
        }
        sb.setLength(sb.length() - 2);
        sb.append("}");
        return sb.toString();
    }
}
