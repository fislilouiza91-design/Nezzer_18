package com.aliexpress.android.moduleaidetail.ui.description;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f21324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f21325c;

    public i(int i12, @NotNull String imageUrl, @Nullable String str) {
        kotlin.jvm.internal.i.f(imageUrl, "imageUrl");
        this.f21323a = i12;
        this.f21324b = imageUrl;
        this.f21325c = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1462871156") ? (String) iSurgeon.surgeon$dispatch("-1462871156", new Object[]{this}) : this.f21324b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2006777377") ? ((Integer) iSurgeon.surgeon$dispatch("2006777377", new Object[]{this})).intValue() : this.f21323a;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-748524436") ? (String) iSurgeon.surgeon$dispatch("-748524436", new Object[]{this}) : this.f21325c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102617709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1102617709", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                if (this.f21323a == iVar.f21323a && kotlin.jvm.internal.i.a(this.f21324b, iVar.f21324b) && kotlin.jvm.internal.i.a(this.f21325c, iVar.f21325c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629681116")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1629681116", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.f21323a * 31, 31, this.f21324b);
        String str = this.f21325c;
        return iA + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933086816")) {
            return (String) iSurgeon.surgeon$dispatch("933086816", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("BrandStoryMediaItem(type=");
        sb2.append(this.f21323a);
        sb2.append(", imageUrl=");
        sb2.append(this.f21324b);
        sb2.append(", videoUrl=");
        return z0.b(sb2, this.f21325c, ')');
    }
}
