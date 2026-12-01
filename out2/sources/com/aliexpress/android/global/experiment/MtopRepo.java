package com.aliexpress.android.global.experiment;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.task.task.BusinessResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class MtopRepo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.android.global.experiment.MtopRepo$sharedPreferences$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m606invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "922678165") ? (SharedPreferences) iSurgeon.surgeon$dispatch("922678165", new Object[]{this}) : com.aidc.immortal.a.a.getSharedPreferences("ae_global_exps", 0);
        }
    });

    public static void a(a aVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725507656")) {
            iSurgeon.surgeon$dispatch("-725507656", new Object[]{aVar, businessResult});
        } else {
            aVar.onBusinessResult(businessResult);
        }
    }

    @Nullable
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830382837")) {
            return (String) iSurgeon.surgeon$dispatch("-830382837", new Object[]{this, str, null});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "-468083411") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("-468083411", new Object[]{this}) : (SharedPreferences) this.a.getValue()).getString(str, null);
    }

    public final void c(@NotNull String str, @Nullable String str2, @NotNull final a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525007862")) {
            iSurgeon.surgeon$dispatch("-525007862", new Object[]{this, str, str2, null, aVar});
            return;
        }
        h hVar = new h("mtop.aidc.abtest.exp.ab", "mtop.aidc.abtest.exp.ab", "1.0", NetType.POST);
        hVar.putRequest("countryCode", str);
        hVar.putRequest("sign1", str2);
        hVar.putRequest("sign2", (String) null);
        hVar.asyncRequest(new b61.b() { // from class: com.aliexpress.android.global.experiment.g
            public final void onBusinessResult(BusinessResult businessResult) {
                MtopRepo.a(aVar, businessResult);
            }
        });
    }

    public final void d(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123965097")) {
            iSurgeon.surgeon$dispatch("1123965097", new Object[]{this, str, str2});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-468083411") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("-468083411", new Object[]{this}) : (SharedPreferences) this.a.getValue()).edit().putString(str, str2).apply();
        }
    }
}
