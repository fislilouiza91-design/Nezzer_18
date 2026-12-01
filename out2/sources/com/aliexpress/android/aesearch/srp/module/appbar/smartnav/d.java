package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavUiType;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final SmartNavUiType b;

    @Nullable
    public final String c;
    public final boolean d;

    @NotNull
    public final String e;

    @NotNull
    public final f00.a f;
    public final int g;

    public d(@NotNull String str, @NotNull SmartNavUiType smartNavUiType, @Nullable String str2, boolean z, @NotNull String str3, @NotNull f00.a aVar, int i) {
        i.f(str, AEDetailRichTextBannerItem.TYPE_TEXT);
        i.f(smartNavUiType, "uiType");
        i.f(str3, "contentDescription");
        this.a = str;
        this.b = smartNavUiType;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = aVar;
        this.g = i;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-41720253") ? (String) iSurgeon.surgeon$dispatch("-41720253", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-40885676") ? (String) iSurgeon.surgeon$dispatch("-40885676", new Object[]{this}) : this.c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1061726070") ? ((Integer) iSurgeon.surgeon$dispatch("-1061726070", new Object[]{this})).intValue() : this.g;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-703778327") ? ((Boolean) iSurgeon.surgeon$dispatch("-703778327", new Object[]{this})).booleanValue() : this.d;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298079024")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-298079024", new Object[]{this})).booleanValue();
        }
        SmartNavUiType smartNavUiType = SmartNavUiType.RESEARCH_IMAGE_TEXT;
        SmartNavUiType smartNavUiType2 = this.b;
        return smartNavUiType2 == smartNavUiType || smartNavUiType2 == SmartNavUiType.FILTER_IMAGE_TEXT;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472005941")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1472005941", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && this.b == dVar.b && i.a(this.c, dVar.c) && this.d == dVar.d && i.a(this.e, dVar.e) && i.a(this.f, dVar.f) && this.g == dVar.g;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207110586")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1207110586", new Object[]{this})).booleanValue();
        }
        return this.b == SmartNavUiType.RESEARCH_TEXT;
    }

    @NotNull
    public final f00.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1520036023") ? (f00.a) iSurgeon.surgeon$dispatch("1520036023", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-923270803") ? (String) iSurgeon.surgeon$dispatch("-923270803", new Object[]{this}) : this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291505388")) {
            return ((Integer) iSurgeon.surgeon$dispatch("291505388", new Object[]{this})).intValue();
        }
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.d;
        return ((this.f.hashCode() + d1.a((iHashCode2 + (z ? 1 : z)) * 31, 31, this.e)) * 31) + this.g;
    }

    @NotNull
    public final SmartNavUiType i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-425473316") ? (SmartNavUiType) iSurgeon.surgeon$dispatch("-425473316", new Object[]{this}) : this.b;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307478243")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1307478243", new Object[]{this})).booleanValue();
        }
        SmartNavUiType smartNavUiType = SmartNavUiType.FILTER_TEXT;
        SmartNavUiType smartNavUiType2 = this.b;
        return smartNavUiType2 == smartNavUiType || smartNavUiType2 == SmartNavUiType.FILTER_IMAGE_TEXT;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500779880")) {
            return (String) iSurgeon.surgeon$dispatch("-500779880", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SmartNavRenderModel(text=");
        sb.append(this.a);
        sb.append(", uiType=");
        sb.append(this.b);
        sb.append(", imageUrl=");
        sb.append(this.c);
        sb.append(", selected=");
        sb.append(this.d);
        sb.append(", contentDescription=");
        sb.append(this.e);
        sb.append(", sourceItem=");
        sb.append(this.f);
        sb.append(", position=");
        return android.taobao.windvane.webview.c.a(sb, this.g, ')');
    }
}
