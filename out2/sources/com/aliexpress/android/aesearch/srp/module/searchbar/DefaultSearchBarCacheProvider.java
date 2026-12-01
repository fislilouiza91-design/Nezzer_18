package com.aliexpress.android.aesearch.srp.module.searchbar;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DefaultSearchBarCacheProvider implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final kotlin.e b = kotlin.f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.DefaultSearchBarCacheProvider$prefs$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m546invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "405057553") ? (SharedPreferences) iSurgeon.surgeon$dispatch("405057553", new Object[]{this}) : this.this$0.a.getApplicationContext().getSharedPreferences("search_bar_prefs", 0);
        }
    });

    public DefaultSearchBarCacheProvider(@NotNull Context context) {
        this.a = context;
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.a
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1740350106") ? ((Boolean) iSurgeon.surgeon$dispatch("1740350106", new Object[]{this})).booleanValue() : g().getBoolean("IS_LIGHT_MODE", true);
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.a
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321583896")) {
            return (String) iSurgeon.surgeon$dispatch("-321583896", new Object[]{this});
        }
        String string = g().getString("ATMOSPHERE_URL", InitSecurityBridge.BLANK_STRING);
        return string == null ? InitSecurityBridge.BLANK_STRING : string;
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.a
    public final void c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963642254")) {
            iSurgeon.surgeon$dispatch("-963642254", new Object[]{this, Boolean.valueOf(z)});
        } else {
            g().edit().putBoolean("IS_LIGHT_MODE", z).apply();
        }
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.a
    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047137422")) {
            iSurgeon.surgeon$dispatch("1047137422", new Object[]{this, str});
        } else {
            g().edit().putString("ATMOSPHERE_URL", str).apply();
        }
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.a
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228383510")) {
            iSurgeon.surgeon$dispatch("1228383510", new Object[]{this, Boolean.FALSE});
        } else {
            g().edit().putBoolean("CAMERA_NEW_FEATURE", false).apply();
        }
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.a
    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-996409842") ? ((Boolean) iSurgeon.surgeon$dispatch("-996409842", new Object[]{this})).booleanValue() : g().getBoolean("CAMERA_NEW_FEATURE", true);
    }

    public final SharedPreferences g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1316329897") ? (SharedPreferences) iSurgeon.surgeon$dispatch("1316329897", new Object[]{this}) : (SharedPreferences) this.b.getValue();
    }
}
