package com.uc.webview.internal.stats;

import android.os.Message;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49845a;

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
        String str = c().f49855a;
        l lVarB = b();
        int i12 = StatsManager.f49823f;
        com.uc.webview.base.task.c.f49242a.f49243a.f49241a.execute(new q(Message.obtain(null, 1, lVarB)));
        f();
    }

    public static String a(String str, HashMap map) {
        if (map.size() == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(map.size() * 16);
        if (str.isEmpty()) {
            sb2.append(str);
            sb2.append(": ");
        }
        sb2.append("{");
        for (Object obj : map.keySet()) {
            sb2.append(obj);
            sb2.append(": ");
            sb2.append(map.get(obj));
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        sb2.setLength(sb2.length() - 2);
        sb2.append("}");
        return sb2.toString();
    }
}
