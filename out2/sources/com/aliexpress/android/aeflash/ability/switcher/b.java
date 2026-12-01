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

    @NotNull
    public static final b a;

    @Nullable
    public static SharedPreferences b;

    static {
        b bVar = new b();
        a = bVar;
        bVar.a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862015608")) {
            iSurgeon.surgeon$dispatch("1862015608", new Object[]{this});
        } else {
            if (b != null) {
                return;
            }
            Application applicationD = AESreFlash.f.a().d();
            b = applicationD == null ? null : applicationD.getSharedPreferences("SRESwitcherLocal", 0);
        }
    }

    @NotNull
    public final String b(@NotNull String str, @NotNull String str2) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030443676")) {
            return (String) iSurgeon.surgeon$dispatch("1030443676", new Object[]{this, "ae_sre_switcher", str, str2});
        }
        i.f(str, "key");
        i.f(str2, "defaultValue");
        a();
        SharedPreferences sharedPreferences = b;
        return (sharedPreferences == null || (string = sharedPreferences.getString(str, str2)) == null) ? str2 : string;
    }
}
