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

    @NotNull
    public static final e a = new e();
    public static boolean b;

    public final void a(@NotNull String str, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809770888")) {
            iSurgeon.surgeon$dispatch("809770888", new Object[]{this, str, objArr});
            return;
        }
        kotlin.jvm.internal.i.f(str, "tag");
        if (b) {
            c(Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final void b(@NotNull String str, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125889399")) {
            iSurgeon.surgeon$dispatch("-1125889399", new Object[]{this, str, objArr});
        } else {
            kotlin.jvm.internal.i.f(str, "tag");
            c(Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final String c(Object... objArr) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015549030")) {
            return (String) iSurgeon.surgeon$dispatch("2015549030", new Object[]{this, objArr});
        }
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj != null) {
                sb.append("->");
                sb.append(obj.toString());
            }
        }
        String string = sb.toString();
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
        } else if (b) {
            Toast.makeText(AESreFlash.f.a().d(), android.taobao.windvane.embed.a.c("AESreFlash:", c(Arrays.copyOf(objArr, objArr.length))), 0).show();
        }
    }

    public final void f(@NotNull Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872833375")) {
            iSurgeon.surgeon$dispatch("-1872833375", new Object[]{this, th});
        } else if (b) {
            th.printStackTrace();
        }
    }

    public final void g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624974590")) {
            iSurgeon.surgeon$dispatch("624974590", new Object[]{this, Boolean.valueOf(z)});
        } else {
            b = z;
        }
    }
}
