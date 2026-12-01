package o61;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final h0 a = new h0();
    public static volatile boolean b = true;
    public static volatile boolean c = true;
    public static volatile boolean d = true;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277315092")) {
            iSurgeon.surgeon$dispatch("-1277315092", new Object[]{this});
            return;
        }
        OrangeConfig orangeConfig = OrangeConfig.getInstance();
        b = "true".equals(orangeConfig != null ? orangeConfig.getConfig("ae_sky_credentials", "isPasskeyEnabled", "true") : null);
        d = "true".equals(orangeConfig != null ? orangeConfig.getConfig("ae_sky_credentials", "closeCreatePasskeyGuide", "true") : null);
    }

    public final synchronized boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108809150")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2108809150", new Object[]{this})).booleanValue();
        }
        OrangeConfig orangeConfig = OrangeConfig.getInstance();
        d = "true".equals(orangeConfig != null ? orangeConfig.getConfig("ae_sky_credentials", "closeCreatePasskeyGuide", "true") : null);
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    public final synchronized boolean c() {
        boolean zBooleanValue;
        boolean z = false;
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-321920871")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-321920871", new Object[]{this})).booleanValue();
            }
            OrangeConfig orangeConfig = OrangeConfig.getInstance();
            if ("true".equals(orangeConfig != null ? orangeConfig.getConfig("ae_sky_credentials", "isPasskeyEnabled", "true") : null)) {
                Context context = com.aidc.immortal.a.a;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1064637497")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1064637497", new Object[]{this, context})).booleanValue();
                } else if (context == null) {
                    zBooleanValue = false;
                } else {
                    try {
                        if (com.google.android.gms.common.h.d.b(com.google.android.gms.common.i.a, context) == 0) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } catch (Exception e) {
                        dm.j.a("checkGMSUsability", e);
                    }
                }
                if (zBooleanValue && c) {
                    z = true;
                }
            }
            b = z;
            return b;
        }
    }

    public final synchronized void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16920969")) {
            iSurgeon.surgeon$dispatch("16920969", new Object[]{this, Boolean.valueOf(z)});
        } else {
            c = z;
        }
    }
}
