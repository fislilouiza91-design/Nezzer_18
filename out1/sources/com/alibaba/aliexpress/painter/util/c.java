package com.alibaba.aliexpress.painter.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f7974a = new AtomicBoolean(false);

    public static int a(Context context, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2083524344")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2083524344", new Object[]{context, Float.valueOf(f10)})).intValue();
        }
        try {
            return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return (int) (f10 + 0.5f);
        }
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1115700099") ? (String) iSurgeon.surgeon$dispatch("1115700099", new Object[0]) : Locale.getDefault().getLanguage();
    }

    public static int c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "462579638")) {
            return ((Integer) iSurgeon.surgeon$dispatch("462579638", new Object[]{context})).intValue();
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            com.aliexpress.service.utils.l.c("AndroidUtil", "Cannot find package and its version info.", new Object[0]);
            return -1;
        }
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1340603750") ? ((Boolean) iSurgeon.surgeon$dispatch("1340603750", new Object[0])).booleanValue() : f7974a.get();
    }

    @TargetApi(JSONToken.COLON)
    public static boolean e(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27140031")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-27140031", new Object[]{context})).booleanValue();
        }
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static boolean f(AEBasicActivity aEBasicActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1831050994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1831050994", new Object[]{aEBasicActivity})).booleanValue();
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) aEBasicActivity.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    public static void g(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998722269")) {
            iSurgeon.surgeon$dispatch("998722269", new Object[]{str, context});
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(new File(str)));
            context.sendBroadcast(intent);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void h(Context context) {
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308642059")) {
            iSurgeon.surgeon$dispatch("1308642059", new Object[]{context});
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f7974a;
            if (context.getApplicationInfo() != null && (context.getApplicationInfo().flags & 2) != 0) {
                z10 = true;
            }
            atomicBoolean.set(z10);
        } catch (Exception unused) {
        }
    }
}
