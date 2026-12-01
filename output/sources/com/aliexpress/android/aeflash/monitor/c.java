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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f17568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f17569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Handler f17571d;

    public c(@NotNull ContextWrapper ctx) {
        i.f(ctx, "ctx");
        this.f17568a = ctx.getSharedPreferences("safemode", 0);
        this.f17569b = new AtomicBoolean(true);
        this.f17570c = 1000L;
        this.f17571d = new Handler(Looper.getMainLooper());
    }

    public static void a(c this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238123301")) {
            iSurgeon.surgeon$dispatch("238123301", new Object[]{this$0});
        } else {
            i.f(this$0, "this$0");
            this$0.f17569b.set(true);
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994844459")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1994844459", new Object[]{this})).intValue();
        }
        SharedPreferences sharedPreferences = this.f17568a;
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
        SharedPreferences sharedPreferences = this.f17568a;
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
        if (this.f17569b.get()) {
            int iB = b();
            SharedPreferences.Editor editorEdit = this.f17568a.edit();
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
        if (this.f17569b.get()) {
            int iC = c();
            SharedPreferences.Editor editorEdit = this.f17568a.edit();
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
        SharedPreferences.Editor editorEdit = this.f17568a.edit();
        editorEdit.putString("crash_time", str);
        editorEdit.apply();
        this.f17569b.set(false);
        this.f17571d.postDelayed(new b(this, 0), this.f17570c);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791706972")) {
            iSurgeon.surgeon$dispatch("1791706972", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = this.f17568a;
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
        SharedPreferences sharedPreferences = this.f17568a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("startup_crash_count", 0);
            editorEdit.apply();
        }
    }
}
