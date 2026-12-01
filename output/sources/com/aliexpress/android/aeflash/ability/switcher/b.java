package com.aliexpress.android.aeflash.ability.switcher;

import android.app.Application;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f17355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static SharedPreferences f17356b;

    static {
        b bVar = new b();
        f17355a = bVar;
        bVar.a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862015608")) {
            iSurgeon.surgeon$dispatch("1862015608", new Object[]{this});
        } else {
            if (f17356b != null) {
                return;
            }
            Application applicationD = AESreFlash.f17346f.a().d();
            f17356b = applicationD == null ? null : applicationD.getSharedPreferences("SRESwitcherLocal", 0);
        }
    }

    @NotNull
    public final String b(@NotNull String key, @NotNull String defaultValue) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030443676")) {
            return (String) iSurgeon.surgeon$dispatch("1030443676", new Object[]{this, "ae_sre_switcher", key, defaultValue});
        }
        i.f(key, "key");
        i.f(defaultValue, "defaultValue");
        a();
        SharedPreferences sharedPreferences = f17356b;
        return (sharedPreferences == null || (string = sharedPreferences.getString(key, defaultValue)) == null) ? defaultValue : string;
    }
}
