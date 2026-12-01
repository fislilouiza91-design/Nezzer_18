package com.alibaba.android.umbrella.link;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.ta.utdid2.device.UTUtdid;
import com.ut.mini.UTPageHitHelper;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final tu1.f f9270a = new tu1.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<c> f9272c;

    public h() {
        j jVar = new j();
        jVar.f9274a = null;
        new i(jVar).start();
        this.f9271b = jVar;
        this.f9272c = new b<>();
    }

    public static String a(h hVar, String str, String str2, String str3, String str4) {
        tu1.f fVar = hVar.f9270a;
        fVar.getClass();
        if (!m.b(str2)) {
            str2 = "ANY";
        }
        StringBuilder sbC = ag0.i.c("DC_", str, "_", str2, "_");
        sbC.append(str3);
        return fVar.e(new String[]{sbC.toString(), android.taobao.windvane.extra.uc.m.a("DC_", str, "_", str2, "_ANY"), android.taobao.windvane.extra.uc.i.b("DC_", str, "_ANY_ANY"), "DC_ANY_ANY_ANY"}) ? "umbrella2" : str4;
    }

    @Nullable
    public final l b(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, int i10, @Nullable String str4, @Nullable String str5, @Nullable Map<UMDimKey, Object> map, @Nullable d dVar) {
        String strValueOf;
        c cVar = new c();
        if (!m.a(str)) {
            cVar.f9237a = str;
            if (str2 != null) {
                cVar.f9238b = str2;
            }
        }
        if (!m.a(str3)) {
            cVar.f9243g = str3;
        }
        cVar.f9246j = !m.a(str4) ? 1 : 0;
        cVar.f9247k = i10;
        if (!m.a(str4)) {
            cVar.f9244h = str4;
            if (str5 != null) {
                cVar.f9245i = str5;
            }
        }
        if (map != null && !map.isEmpty()) {
            cVar.f9248l = map;
        }
        if (!dVar.f9251a.isEmpty()) {
            cVar.f9249m = dVar;
        }
        if (lVar == null) {
            lVar = new l(ci.c.a(CodeInputView.EMPTY_TEXT));
        }
        cVar.f9240d = lVar;
        if (m.a(ci.c.f4734b)) {
            synchronized (ci.c.class) {
                try {
                    if (m.a(ci.c.f4734b)) {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            strValueOf = UTUtdid.instance((Context) null).getValue();
                        } catch (Throwable unused) {
                            strValueOf = String.valueOf(SystemClock.currentThreadTimeMillis());
                        }
                        sb2.append(strValueOf);
                        sb2.append("-");
                        sb2.append(String.valueOf(System.currentTimeMillis() - 1546272000433L));
                        sb2.append(ci.c.f4733a.nextInt(9999));
                        ci.c.f4734b = sb2.toString();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        String str6 = ci.c.f4734b;
        if (!m.a(str6)) {
            cVar.f9239c = str6;
        }
        String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
        if (!m.a(currentPageName)) {
            cVar.f9241e = currentPageName;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = m.a(threadCurrentThread.getName()) ? "default_thread" : threadCurrentThread.getName();
        long id = threadCurrentThread.getId();
        ThreadGroup threadGroup = threadCurrentThread.getThreadGroup();
        String name2 = "default_group";
        if (threadGroup != null && !m.a(threadGroup.getName())) {
            name2 = threadGroup.getName();
        }
        String str7 = name2 + "|" + name + "|" + id;
        if (!m.a(str7)) {
            cVar.f9242f = str7;
        }
        if (cVar.f9240d != null) {
            e eVar = new e(this, cVar);
            Handler handler = this.f9271b.f9274a;
            if (handler == null) {
                eVar.run();
            } else {
                handler.post(eVar);
            }
        }
        return cVar.f9240d;
    }
}
