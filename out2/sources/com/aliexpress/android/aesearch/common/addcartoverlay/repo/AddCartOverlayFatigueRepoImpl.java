package com.aliexpress.android.aesearch.common.addcartoverlay.repo;

import ab0.b;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import kotlin.text.w;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AddCartOverlayFatigueRepoImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final e b = f.b(new a<SharedPreferences>() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.repo.AddCartOverlayFatigueRepoImpl$prefs$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m365invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "426703016") ? (SharedPreferences) iSurgeon.surgeon$dispatch("426703016", new Object[]{this}) : b.c(com.aidc.immortal.a.a.getApplicationContext(), "search_addcart_overlay_fatigue");
        }
    });

    public AddCartOverlayFatigueRepoImpl(@NotNull String str) {
        this.a = str;
    }

    @Nullable
    public final ix.a a(@Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079562192")) {
            return (ix.a) iSurgeon.surgeon$dispatch("2079562192", new Object[]{this, str});
        }
        if (str == null || w.E(str)) {
            return null;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            obj = Result.constructor-impl((InstrumentAPI.support(iSurgeon2, "82567040") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("82567040", new Object[]{this}) : (SharedPreferences) this.b.getValue()).getString(str, null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return ix.b.a.a((String) (Result.isFailure-impl(obj) ? null : obj));
    }

    public final void b(@Nullable String str, @NotNull ix.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630832917")) {
            iSurgeon.surgeon$dispatch("630832917", new Object[]{this, str, aVar});
            return;
        }
        if (str == null || w.E(str)) {
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "82567040") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("82567040", new Object[]{this}) : (SharedPreferences) this.b.getValue()).edit().putString(str, ix.b.a.b(aVar)).apply();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731038008")) {
            return (String) iSurgeon.surgeon$dispatch("1731038008", new Object[]{this});
        }
        return "search_addcart_overlay_fatigue_" + this.a;
    }
}
