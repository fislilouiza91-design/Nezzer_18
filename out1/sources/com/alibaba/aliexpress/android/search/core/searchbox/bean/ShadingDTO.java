package com.alibaba.aliexpress.android.search.core.searchbox.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/ShadingDTO;", "Ljava/io/Serializable;", "()V", "carouselInterval", CodeInputView.EMPTY_TEXT, "getCarouselInterval", "()I", "setCarouselInterval", "(I)V", "querys", "Ljava/util/List;", "Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/AeSearchBarActionPointDTO;", "getQuerys", "()Ljava/util/List;", "setQuerys", "(Ljava/util/List;)V", "searchBarType", CodeInputView.EMPTY_TEXT, "getSearchBarType", "()Ljava/lang/String;", "setSearchBarType", "(Ljava/lang/String;)V", "shadingCarousel", CodeInputView.EMPTY_TEXT, "getShadingCarousel", "()Z", "setShadingCarousel", "(Z)V", "shadingDirect", "getShadingDirect", "setShadingDirect", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ShadingDTO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "carousel_interval")
    private int carouselInterval;

    @Nullable
    private List<AeSearchBarActionPointDTO> querys;

    @JSONField(name = "search_bar_type")
    @Nullable
    private String searchBarType;

    @JSONField(name = "shading_carousel")
    private boolean shadingCarousel;

    @JSONField(name = "shading_direct")
    private boolean shadingDirect;

    public final int getCarouselInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907542881") ? ((Integer) iSurgeon.surgeon$dispatch("1907542881", new Object[]{this})).intValue() : this.carouselInterval;
    }

    @Nullable
    public final List<AeSearchBarActionPointDTO> getQuerys() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1245955969") ? (List) iSurgeon.surgeon$dispatch("-1245955969", new Object[]{this}) : this.querys;
    }

    @Nullable
    public final String getSearchBarType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1316442034") ? (String) iSurgeon.surgeon$dispatch("-1316442034", new Object[]{this}) : this.searchBarType;
    }

    public final boolean getShadingCarousel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1676338161") ? ((Boolean) iSurgeon.surgeon$dispatch("1676338161", new Object[]{this})).booleanValue() : this.shadingCarousel;
    }

    public final boolean getShadingDirect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242137400") ? ((Boolean) iSurgeon.surgeon$dispatch("-242137400", new Object[]{this})).booleanValue() : this.shadingDirect;
    }

    public final void setCarouselInterval(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1056588897")) {
            iSurgeon.surgeon$dispatch("1056588897", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.carouselInterval = i10;
        }
    }

    public final void setQuerys(@Nullable List<AeSearchBarActionPointDTO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642860589")) {
            iSurgeon.surgeon$dispatch("642860589", new Object[]{this, list});
        } else {
            this.querys = list;
        }
    }

    public final void setSearchBarType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271306216")) {
            iSurgeon.surgeon$dispatch("271306216", new Object[]{this, str});
        } else {
            this.searchBarType = str;
        }
    }

    public final void setShadingCarousel(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740049403")) {
            iSurgeon.surgeon$dispatch("1740049403", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.shadingCarousel = z10;
        }
    }

    public final void setShadingDirect(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472797444")) {
            iSurgeon.surgeon$dispatch("472797444", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.shadingDirect = z10;
        }
    }
}
