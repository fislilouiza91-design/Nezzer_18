package com.alibaba.aliexpress.android.search.image.rapid;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ImageSearchRapidFilterDTO f7283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ImageSearchRapidFilterItemDTO f7284b;

    public b(@NotNull ImageSearchRapidFilterDTO imageSearchRapidFilterDTO, @Nullable ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO) {
        this.f7283a = imageSearchRapidFilterDTO;
        this.f7284b = imageSearchRapidFilterItemDTO;
    }

    @NotNull
    public final ImageSearchRapidFilterDTO a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-489864134") ? (ImageSearchRapidFilterDTO) iSurgeon.surgeon$dispatch("-489864134", new Object[]{this}) : this.f7283a;
    }

    @Nullable
    public final ImageSearchRapidFilterItemDTO b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1501122930") ? (ImageSearchRapidFilterItemDTO) iSurgeon.surgeon$dispatch("1501122930", new Object[]{this}) : this.f7284b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782909144")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("782909144", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f7283a, bVar.f7283a) && i.a(this.f7284b, bVar.f7284b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478223729")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-478223729", new Object[]{this})).intValue();
        }
        int iHashCode = this.f7283a.hashCode() * 31;
        ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO = this.f7284b;
        return iHashCode + (imageSearchRapidFilterItemDTO != null ? imageSearchRapidFilterItemDTO.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-387944107")) {
            return (String) iSurgeon.surgeon$dispatch("-387944107", new Object[]{this});
        }
        return "ImageSearchRapidDisplayItem(filter=" + this.f7283a + ", item=" + this.f7284b + ')';
    }
}
