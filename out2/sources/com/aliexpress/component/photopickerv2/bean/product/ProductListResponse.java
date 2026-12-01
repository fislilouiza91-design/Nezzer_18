package com.aliexpress.component.photopickerv2.bean.product;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0015JP\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001J\t\u0010 \u001a\u00020\tHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/aliexpress/component/photopickerv2/bean/product/ProductListResponse;", InitSecurityBridge.BLANK_STRING, "hasNext", InitSecurityBridge.BLANK_STRING, PhotoPickerActivity.PHOTO_PICKER_LIST, "Ljava/util/ArrayList;", "Lcom/aliexpress/component/photopickerv2/bean/product/Product;", "Lkotlin/collections/ArrayList;", "nextStartRowKey", InitSecurityBridge.BLANK_STRING, "totalSize", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Integer;)V", "getHasNext", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getList", "()Ljava/util/ArrayList;", "getNextStartRowKey", "()Ljava/lang/String;", "getTotalSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Integer;)Lcom/aliexpress/component/photopickerv2/bean/product/ProductListResponse;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "toString", "photo_picker_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class ProductListResponse {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Boolean hasNext;

    @Nullable
    private final ArrayList<Product> list;

    @Nullable
    private final String nextStartRowKey;

    @Nullable
    private final Integer totalSize;

    public ProductListResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static /* synthetic */ ProductListResponse copy$default(ProductListResponse productListResponse, Boolean bool, ArrayList arrayList, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = productListResponse.hasNext;
        }
        if ((i & 2) != 0) {
            arrayList = productListResponse.list;
        }
        if ((i & 4) != 0) {
            str = productListResponse.nextStartRowKey;
        }
        if ((i & 8) != 0) {
            num = productListResponse.totalSize;
        }
        return productListResponse.copy(bool, arrayList, str, num);
    }

    @Nullable
    public final Boolean component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1216235062") ? (Boolean) iSurgeon.surgeon$dispatch("-1216235062", new Object[]{this}) : this.hasNext;
    }

    @Nullable
    public final ArrayList<Product> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "525089734") ? (ArrayList) iSurgeon.surgeon$dispatch("525089734", new Object[]{this}) : this.list;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1563002443") ? (String) iSurgeon.surgeon$dispatch("-1563002443", new Object[]{this}) : this.nextStartRowKey;
    }

    @Nullable
    public final Integer component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-176457903") ? (Integer) iSurgeon.surgeon$dispatch("-176457903", new Object[]{this}) : this.totalSize;
    }

    @NotNull
    public final ProductListResponse copy(@Nullable Boolean hasNext, @Nullable ArrayList<Product> list, @Nullable String nextStartRowKey, @Nullable Integer totalSize) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1229762990") ? (ProductListResponse) iSurgeon.surgeon$dispatch("-1229762990", new Object[]{this, hasNext, list, nextStartRowKey, totalSize}) : new ProductListResponse(hasNext, list, nextStartRowKey, totalSize);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099660766")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1099660766", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof ProductListResponse) {
                ProductListResponse productListResponse = (ProductListResponse) other;
                if (!i.a(this.hasNext, productListResponse.hasNext) || !i.a(this.list, productListResponse.list) || !i.a(this.nextStartRowKey, productListResponse.nextStartRowKey) || !i.a(this.totalSize, productListResponse.totalSize)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final Boolean getHasNext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "220020743") ? (Boolean) iSurgeon.surgeon$dispatch("220020743", new Object[]{this}) : this.hasNext;
    }

    @Nullable
    public final ArrayList<Product> getList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1559482191") ? (ArrayList) iSurgeon.surgeon$dispatch("1559482191", new Object[]{this}) : this.list;
    }

    @Nullable
    public final String getNextStartRowKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1053135651") ? (String) iSurgeon.surgeon$dispatch("-1053135651", new Object[]{this}) : this.nextStartRowKey;
    }

    @Nullable
    public final Integer getTotalSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-112457863") ? (Integer) iSurgeon.surgeon$dispatch("-112457863", new Object[]{this}) : this.totalSize;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456980953")) {
            return ((Integer) iSurgeon.surgeon$dispatch("456980953", new Object[]{this})).intValue();
        }
        Boolean bool = this.hasNext;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        ArrayList<Product> arrayList = this.list;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        String str = this.nextStartRowKey;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.totalSize;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381930827")) {
            return (String) iSurgeon.surgeon$dispatch("1381930827", new Object[]{this});
        }
        return "ProductListResponse(hasNext=" + this.hasNext + ", list=" + this.list + ", nextStartRowKey=" + this.nextStartRowKey + ", totalSize=" + this.totalSize + ")";
    }

    public ProductListResponse(@Nullable Boolean bool, @Nullable ArrayList<Product> arrayList, @Nullable String str, @Nullable Integer num) {
        this.hasNext = bool;
        this.list = arrayList;
        this.nextStartRowKey = str;
        this.totalSize = num;
    }

    public /* synthetic */ ProductListResponse(Boolean bool, ArrayList arrayList, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : arrayList, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num);
    }
}
