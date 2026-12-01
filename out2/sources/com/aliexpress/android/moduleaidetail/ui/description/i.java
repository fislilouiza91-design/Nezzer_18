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
    public final int a;

    @NotNull
    public final String b;

    @Nullable
    public final String c;

    public i(int i, @NotNull String str, @Nullable String str2) {
        kotlin.jvm.internal.i.f(str, "imageUrl");
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1462871156") ? (String) iSurgeon.surgeon$dispatch("-1462871156", new Object[]{this}) : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2006777377") ? ((Integer) iSurgeon.surgeon$dispatch("2006777377", new Object[]{this})).intValue() : this.a;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-748524436") ? (String) iSurgeon.surgeon$dispatch("-748524436", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102617709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1102617709", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                if (this.a == iVar.a && kotlin.jvm.internal.i.a(this.b, iVar.b) && kotlin.jvm.internal.i.a(this.c, iVar.c)) {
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
        int iA = d1.a(this.a * 31, 31, this.b);
        String str = this.c;
        return iA + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933086816")) {
            return (String) iSurgeon.surgeon$dispatch("933086816", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BrandStoryMediaItem(type=");
        sb.append(this.a);
        sb.append(", imageUrl=");
        sb.append(this.b);
        sb.append(", videoUrl=");
        return z0.b(sb, this.c, ')');
    }
}
