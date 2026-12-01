package hy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarStyleVariant;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBoxStyle;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull gy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-139694179")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-139694179", new Object[]{this, aVar})).booleanValue();
        }
        return aVar.a().length() > 0 && !aVar.b();
    }

    public final boolean b(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908962752")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1908962752", new Object[]{this, Float.valueOf(f)})).booleanValue();
        }
        return f > 0.5f;
    }

    @NotNull
    public final SearchBoxStyle c(@NotNull gy.a aVar, @NotNull SearchBarStyleVariant searchBarStyleVariant) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258024474")) {
            return (SearchBoxStyle) iSurgeon.surgeon$dispatch("1258024474", new Object[]{this, aVar, searchBarStyleVariant});
        }
        i.f(searchBarStyleVariant, "styleVariant");
        if (aVar.b() && aVar.c() > 0.5f) {
            return SearchBoxStyle.BRANDZONE;
        }
        if (searchBarStyleVariant == SearchBarStyleVariant.TRANSPARENT_BORDER) {
            return SearchBoxStyle.TRANSPARENT_BORDER;
        }
        if (aVar.a().length() == 0) {
            return SearchBoxStyle.DEFAULT;
        }
        return aVar.d() ? SearchBoxStyle.LIGHT : SearchBoxStyle.DARK;
    }
}
