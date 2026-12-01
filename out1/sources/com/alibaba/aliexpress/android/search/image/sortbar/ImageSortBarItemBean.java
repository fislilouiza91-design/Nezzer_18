package com.alibaba.aliexpress.android.search.image.sortbar;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarItemBean;", "Ljava/io/Serializable;", "()V", "sortMultiCopy", CodeInputView.EMPTY_TEXT, "getSortMultiCopy", "()Ljava/lang/String;", "setSortMultiCopy", "(Ljava/lang/String;)V", "sortOrders", CodeInputView.EMPTY_TEXT, "Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageOrder;", "getSortOrders", "()Ljava/util/List;", "setSortOrders", "(Ljava/util/List;)V", "sortType", "getSortType", "setSortType", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSortBarItemBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String sortMultiCopy;

    @Nullable
    private List<ImageOrder> sortOrders;

    @Nullable
    private String sortType;

    @Nullable
    public final String getSortMultiCopy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "285306377") ? (String) iSurgeon.surgeon$dispatch("285306377", new Object[]{this}) : this.sortMultiCopy;
    }

    @Nullable
    public final List<ImageOrder> getSortOrders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-752377625") ? (List) iSurgeon.surgeon$dispatch("-752377625", new Object[]{this}) : this.sortOrders;
    }

    @Nullable
    public final String getSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1434242837") ? (String) iSurgeon.surgeon$dispatch("1434242837", new Object[]{this}) : this.sortType;
    }

    public final void setSortMultiCopy(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614100595")) {
            iSurgeon.surgeon$dispatch("-1614100595", new Object[]{this, str});
        } else {
            this.sortMultiCopy = str;
        }
    }

    public final void setSortOrders(@Nullable List<ImageOrder> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825651003")) {
            iSurgeon.surgeon$dispatch("-825651003", new Object[]{this, list});
        } else {
            this.sortOrders = list;
        }
    }

    public final void setSortType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629527145")) {
            iSurgeon.surgeon$dispatch("1629527145", new Object[]{this, str});
        } else {
            this.sortType = str;
        }
    }
}
