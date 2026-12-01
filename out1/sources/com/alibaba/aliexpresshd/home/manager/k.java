package com.alibaba.aliexpresshd.home.manager;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f8229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Vibrator f8230b;

    public k(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        this.f8229a = context;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881716338")) {
            iSurgeon.surgeon$dispatch("-1881716338", new Object[]{this});
            return;
        }
        try {
            int i10 = Build.VERSION.SDK_INT;
            Context context = this.f8229a;
            kotlin.l lVar = null;
            if (i10 >= 31) {
                if (this.f8230b == null) {
                    Object systemService = context.getSystemService("vibrator_manager");
                    VibratorManager vibratorManagerA = h.a(systemService) ? i.a(systemService) : null;
                    this.f8230b = vibratorManagerA == null ? null : vibratorManagerA.getDefaultVibrator();
                }
                Vibrator vibrator = this.f8230b;
                if (vibrator != null) {
                    vibrator.vibrate(VibrationEffect.createOneShot(5L, 50));
                    lVar = kotlin.l.a;
                }
            } else {
                if (this.f8230b == null) {
                    Object systemService2 = context.getSystemService("vibrator");
                    this.f8230b = systemService2 instanceof Vibrator ? (Vibrator) systemService2 : null;
                }
                if (i10 >= 29) {
                    Vibrator vibrator2 = this.f8230b;
                    if (vibrator2 != null) {
                        vibrator2.vibrate(VibrationEffect.createOneShot(5L, 50));
                        lVar = kotlin.l.a;
                    }
                } else {
                    Vibrator vibrator3 = this.f8230b;
                    if (vibrator3 != null) {
                        vibrator3.vibrate(100L);
                        lVar = kotlin.l.a;
                    }
                }
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
