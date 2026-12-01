package com.taobao.message.ripple.utils;

import androidx.concurrent.futures.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExceptionHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String timeoutMessage(long j, TimeUnit timeUnit) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022934582")) {
            return (String) iSurgeon.surgeon$dispatch("-2022934582", new Object[]{Long.valueOf(j), timeUnit});
        }
        StringBuilder sbA = a.a(j, "The source did not signal an event for ", " ");
        sbA.append(timeUnit.toString().toLowerCase());
        sbA.append(" and has been terminated.");
        return sbA.toString();
    }

    public static RuntimeException wrapOrThrow(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526782514")) {
            return (RuntimeException) iSurgeon.surgeon$dispatch("-1526782514", new Object[]{th});
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }
}
