package com.alibaba.aliexpress.android.search.image.sortbar;

import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageOrder;", "Ljava/io/Serializable;", "()V", "order", CodeInputView.EMPTY_TEXT, "getOrder", "()Ljava/lang/String;", "setOrder", "(Ljava/lang/String;)V", AHETabItemWidgetNode.TYPE_SELECTED, "getSelected", "setSelected", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageOrder implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String order;

    @Nullable
    private String selected;

    @Nullable
    public final String getOrder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-791924611") ? (String) iSurgeon.surgeon$dispatch("-791924611", new Object[]{this}) : this.order;
    }

    @Nullable
    public final String getSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1769706498") ? (String) iSurgeon.surgeon$dispatch("1769706498", new Object[]{this}) : this.selected;
    }

    public final void setOrder(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583458919")) {
            iSurgeon.surgeon$dispatch("-583458919", new Object[]{this, str});
        } else {
            this.order = str;
        }
    }

    public final void setSelected(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856001252")) {
            iSurgeon.surgeon$dispatch("-856001252", new Object[]{this, str});
        } else {
            this.selected = str;
        }
    }
}
