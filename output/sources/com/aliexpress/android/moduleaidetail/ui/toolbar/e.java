package com.aliexpress.android.moduleaidetail.ui.toolbar;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f22026a;

    public e(@Nullable String str) {
        this.f22026a = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2113218301") ? (String) iSurgeon.surgeon$dispatch("-2113218301", new Object[]{this}) : "detailScreenshotShare";
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1975969442") ? (String) iSurgeon.surgeon$dispatch("1975969442", new Object[]{this}) : this.f22026a;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "25540215") ? (String) iSurgeon.surgeon$dispatch("25540215", new Object[]{this}) : "Page_Detail_Share_Panel_imageSearch";
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1587288964") ? (String) iSurgeon.surgeon$dispatch("1587288964", new Object[]{this}) : "1";
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407506317")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("407506317", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                eVar.getClass();
                if (!i.a(this.f22026a, eVar.f22026a)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075441988")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2075441988", new Object[]{this})).intValue();
        }
        String str = this.f22026a;
        return ((((1519 + (str != null ? str.hashCode() : 0)) * 31) - 539693494) * 31) + 858463624;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "859470144") ? (String) iSurgeon.surgeon$dispatch("859470144", new Object[]{this}) : a0.b(new StringBuilder("ImageSearchShareData(showImageSearchEntry=1, imageSearchFilePath="), this.f22026a, ", imageSearchOsf=Page_Detail_Share_Panel_imageSearch, imageSearchBizSource=detailScreenshotShare)");
    }
}
