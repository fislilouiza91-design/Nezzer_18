package com.ahe.android.hybridengine;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHEEngineConfig f4912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f4914c;

    public a(@NonNull g gVar) {
        if (gVar == null) {
            AHEEngineConfig aHEEngineConfig = new AHEEngineConfig("default_bizType");
            this.f4912a = aHEEngineConfig;
            this.f4913b = aHEEngineConfig.f4770a;
            this.f4914c = new g(aHEEngineConfig);
            return;
        }
        this.f4914c = gVar;
        AHEEngineConfig aHEEngineConfig2 = gVar.f5127a;
        this.f4912a = aHEEngineConfig2;
        this.f4913b = aHEEngineConfig2.f4770a;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "637470000") ? (String) iSurgeon.surgeon$dispatch("637470000", new Object[]{this}) : this.f4913b;
    }

    public final AHEEngineConfig c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-733953590") ? (AHEEngineConfig) iSurgeon.surgeon$dispatch("-733953590", new Object[]{this}) : this.f4912a;
    }
}
