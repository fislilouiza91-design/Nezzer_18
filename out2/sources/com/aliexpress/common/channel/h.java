package com.aliexpress.common.channel;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static h b;
    public SharedPreferences a;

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
        if (b == null) {
            synchronized (h.class) {
                try {
                    if (b == null) {
                        h hVar = new h();
                        hVar.a = context.getApplicationContext().getSharedPreferences("com.alibaba.aliexpresshd.csp", 0);
                        b = hVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-116539587") ? ((Boolean) iSurgeon.surgeon$dispatch("-116539587", new Object[]{this, "csp_already_read_preinstalled_flag", Boolean.FALSE})).booleanValue() : this.a.getBoolean("csp_already_read_preinstalled_flag", false);
    }

    public final String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849197036") ? (String) iSurgeon.surgeon$dispatch("1849197036", new Object[]{this, str, str2}) : this.a.getString(str, str2);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290226720")) {
            iSurgeon.surgeon$dispatch("290226720", new Object[]{this, "csp_already_read_preinstalled_flag", Boolean.TRUE});
        } else {
            this.a.edit().putBoolean("csp_already_read_preinstalled_flag", true).apply();
        }
    }

    public final void f(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67660261")) {
            iSurgeon.surgeon$dispatch("-67660261", new Object[]{this, str, str2});
        } else {
            this.a.edit().putString(str, str2).apply();
        }
    }
}
