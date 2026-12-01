package com.ahe.android.hybridengine;

import android.os.Build;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEDarkModeCenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ub0.e f4769b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHEDrawType {
    }

    public static void a(View view) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "255098111")) {
            iSurgeon.surgeon$dispatch("255098111", new Object[]{view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1149208955")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1149208955", new Object[0])).booleanValue();
        } else if (f4769b != null) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            f4769b.a(view);
        } else if (Build.VERSION.SDK_INT >= 29) {
            view.setForceDarkAllowed(false);
        }
    }

    public static boolean b() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129442928")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2129442928", new Object[0])).booleanValue();
        }
        if (AHEngine.p() != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1149208955")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1149208955", new Object[0])).booleanValue();
            } else {
                zBooleanValue = f4769b != null;
            }
            if (zBooleanValue) {
                return f4769b.b(AHEngine.p());
            }
            if ((AHEngine.p().getResources().getConfiguration().uiMode & 48) == 32) {
                return true;
            }
        }
        return false;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "943512036") ? ((Boolean) iSurgeon.surgeon$dispatch("943512036", new Object[0])).booleanValue() : f4768a;
    }
}
