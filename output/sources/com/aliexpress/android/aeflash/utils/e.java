package com.aliexpress.android.aeflash.utils;

import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f17641a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f17642b;

    public final void a(@NotNull String tag, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809770888")) {
            iSurgeon.surgeon$dispatch("809770888", new Object[]{this, tag, objArr});
            return;
        }
        kotlin.jvm.internal.i.f(tag, "tag");
        if (f17642b) {
            c(Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final void b(@NotNull String tag, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125889399")) {
            iSurgeon.surgeon$dispatch("-1125889399", new Object[]{this, tag, objArr});
        } else {
            kotlin.jvm.internal.i.f(tag, "tag");
            c(Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final String c(Object... objArr) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015549030")) {
            return (String) iSurgeon.surgeon$dispatch("2015549030", new Object[]{this, objArr});
        }
        StringBuilder sb2 = new StringBuilder();
        int length = objArr.length;
        while (i12 < length) {
            Object obj = objArr[i12];
            i12++;
            if (obj != null) {
                sb2.append("->");
                sb2.append(obj.toString());
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "builder.toString()");
        return string;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "50133533") ? (String) iSurgeon.surgeon$dispatch("50133533", new Object[]{this}) : "SREFlash";
    }

    public final void e(@NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999533149")) {
            iSurgeon.surgeon$dispatch("1999533149", new Object[]{this, "AESreFlash", objArr});
        } else if (f17642b) {
            Toast.makeText(AESreFlash.f17346f.a().d(), android.taobao.windvane.embed.a.c("AESreFlash:", c(Arrays.copyOf(objArr, objArr.length))), 0).show();
        }
    }

    public final void f(@NotNull Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872833375")) {
            iSurgeon.surgeon$dispatch("-1872833375", new Object[]{this, th2});
        } else if (f17642b) {
            th2.printStackTrace();
        }
    }

    public final void g(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624974590")) {
            iSurgeon.surgeon$dispatch("624974590", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            f17642b = z12;
        }
    }
}
