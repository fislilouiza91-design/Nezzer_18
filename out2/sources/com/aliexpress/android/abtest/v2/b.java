package com.aliexpress.android.abtest.v2;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import kotlin.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull final AEApp aEApp) {
        i.f(aEApp, "context");
        this.a = f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.android.abtest.v2.AbTestRepo$sharedPreferences$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final SharedPreferences m99invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1246593881") ? (SharedPreferences) iSurgeon.surgeon$dispatch("1246593881", new Object[]{this}) : aEApp.getSharedPreferences("ae_global_exps", 0);
            }
        });
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594290737")) {
            return (String) iSurgeon.surgeon$dispatch("-1594290737", new Object[]{this, "ae_single_exp", null});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "-93302799") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("-93302799", new Object[]{this}) : (SharedPreferences) this.a.getValue()).getString("ae_single_exp", null);
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983009435")) {
            iSurgeon.surgeon$dispatch("-983009435", new Object[]{this, "ae_single_exp", str});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-93302799") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("-93302799", new Object[]{this}) : (SharedPreferences) this.a.getValue()).edit().putString("ae_single_exp", str).apply();
        }
    }
}
