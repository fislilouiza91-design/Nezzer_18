package com.aliexpress.android.aeflash.monitor;

import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final SharedPreferences a;

    @NotNull
    public final AtomicBoolean b;
    public final long c;

    @NotNull
    public final Handler d;

    public c(@NotNull ContextWrapper contextWrapper) {
        i.f(contextWrapper, "ctx");
        this.a = contextWrapper.getSharedPreferences("safemode", 0);
        this.b = new AtomicBoolean(true);
        this.c = 1000L;
        this.d = new Handler(Looper.getMainLooper());
    }

    public static void a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238123301")) {
            iSurgeon.surgeon$dispatch("238123301", new Object[]{cVar});
        } else {
            i.f(cVar, "this$0");
            cVar.b.set(true);
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994844459")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1994844459", new Object[]{this})).intValue();
        }
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("crash_count", 0);
        }
        return -1;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158732975")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-158732975", new Object[]{this})).intValue();
        }
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("startup_crash_count", 0);
        }
        return -1;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1231173791")) {
            iSurgeon.surgeon$dispatch("1231173791", new Object[]{this});
            return;
        }
        if (this.b.get()) {
            int iB = b();
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putInt("crash_count", iB + 1);
            editorEdit.apply();
        }
        f();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674638625")) {
            iSurgeon.surgeon$dispatch("1674638625", new Object[]{this});
            return;
        }
        if (this.b.get()) {
            int iC = c();
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putInt("startup_crash_count", iC + 1);
            editorEdit.apply();
        }
        f();
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "262767642")) {
            iSurgeon.surgeon$dispatch("262767642", new Object[]{this});
            return;
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putString("crash_time", str);
        editorEdit.apply();
        this.b.set(false);
        this.d.postDelayed(new b(this, 0), this.c);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791706972")) {
            iSurgeon.surgeon$dispatch("1791706972", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("crash_count", 0);
            editorEdit.apply();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871298052")) {
            iSurgeon.surgeon$dispatch("1871298052", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("startup_crash_count", 0);
            editorEdit.apply();
        }
    }
}
