package com.aliexpress.common.channel;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h f25272b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f25273a;

    public static h b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2044262638") ? (h) iSurgeon.surgeon$dispatch("2044262638", new Object[0]) : c(c.b().a());
    }

    public static h c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929213954")) {
            return (h) iSurgeon.surgeon$dispatch("-1929213954", new Object[]{context});
        }
        if (context == null) {
            throw new RuntimeException("context can not be null");
        }
        if (f25272b == null) {
            synchronized (h.class) {
                try {
                    if (f25272b == null) {
                        h hVar = new h();
                        hVar.f25273a = context.getApplicationContext().getSharedPreferences("com.alibaba.aliexpresshd.csp", 0);
                        f25272b = hVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25272b;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-116539587") ? ((Boolean) iSurgeon.surgeon$dispatch("-116539587", new Object[]{this, "csp_already_read_preinstalled_flag", Boolean.FALSE})).booleanValue() : this.f25273a.getBoolean("csp_already_read_preinstalled_flag", false);
    }

    public final String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849197036") ? (String) iSurgeon.surgeon$dispatch("1849197036", new Object[]{this, str, str2}) : this.f25273a.getString(str, str2);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290226720")) {
            iSurgeon.surgeon$dispatch("290226720", new Object[]{this, "csp_already_read_preinstalled_flag", Boolean.TRUE});
        } else {
            this.f25273a.edit().putBoolean("csp_already_read_preinstalled_flag", true).apply();
        }
    }

    public final void f(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67660261")) {
            iSurgeon.surgeon$dispatch("-67660261", new Object[]{this, str, str2});
        } else {
            this.f25273a.edit().putString(str, str2).apply();
        }
    }
}
