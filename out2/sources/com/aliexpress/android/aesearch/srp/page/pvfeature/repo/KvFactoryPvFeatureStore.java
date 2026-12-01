package com.aliexpress.android.aesearch.srp.page.pvfeature.repo;

import ab0.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w10.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class KvFactoryPvFeatureStore implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new a<ab0.a>() { // from class: com.aliexpress.android.aesearch.srp.page.pvfeature.repo.KvFactoryPvFeatureStore$prefs$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ab0.a m592invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "746910999") ? (ab0.a) iSurgeon.surgeon$dispatch("746910999", new Object[]{this}) : b.a(com.aidc.immortal.a.a, "pv_feature_cache");
        }
    });

    @Override // w10.c
    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1140852883") ? (String) iSurgeon.surgeon$dispatch("-1140852883", new Object[]{this, "pv_feature_exposure_records", null}) : e().getString("pv_feature_exposure_records", null);
    }

    @Override // w10.c
    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-207403718") ? ((Long) iSurgeon.surgeon$dispatch("-207403718", new Object[]{this, "pv_feature_last_updated", 0L})).longValue() : e().getLong("pv_feature_last_updated", 0L);
    }

    @Override // w10.c
    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839284102")) {
            iSurgeon.surgeon$dispatch("-839284102", new Object[]{this, "pv_feature_exposure_records", str});
        } else {
            i.f(str, "value");
            e().putString("pv_feature_exposure_records", str);
        }
    }

    @Override // w10.c
    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084099719")) {
            iSurgeon.surgeon$dispatch("-1084099719", new Object[]{this});
        } else {
            e().b();
        }
    }

    @Override // w10.c
    public final void d(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954726847")) {
            iSurgeon.surgeon$dispatch("1954726847", new Object[]{this, "pv_feature_last_updated", Long.valueOf(j)});
        } else {
            e().putLong("pv_feature_last_updated", j);
        }
    }

    public final ab0.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1122250431") ? (ab0.a) iSurgeon.surgeon$dispatch("1122250431", new Object[]{this}) : (ab0.a) this.a.getValue();
    }
}
