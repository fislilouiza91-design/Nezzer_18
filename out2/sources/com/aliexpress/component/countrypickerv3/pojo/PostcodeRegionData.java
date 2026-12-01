package com.aliexpress.component.countrypickerv3.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.pojo.PostcodeAutoCompleteItem;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/component/countrypickerv3/pojo/PostcodeRegionData;", "Lcom/aliexpress/component/countrypickerv3/weight/RegionListView$c;", "Lcom/aliexpress/component/countrypickerv2/pojo/PostcodeAutoCompleteItem;", "item", "<init>", "(Lcom/aliexpress/component/countrypickerv2/pojo/PostcodeAutoCompleteItem;)V", InitSecurityBridge.BLANK_STRING, "getN", "()Ljava/lang/String;", "getSubName", InitSecurityBridge.BLANK_STRING, "getData", "()Ljava/lang/Object;", "getC", InitSecurityBridge.BLANK_STRING, "getCountryFlagRes", "()I", "getHighlightLimit", "getItem", "()Lcom/aliexpress/component/countrypickerv2/pojo/PostcodeAutoCompleteItem;", "Lcom/aliexpress/component/countrypickerv2/pojo/PostcodeAutoCompleteItem;", "library_release"}, k = 1, mv = {1, 4, 0})
public final class PostcodeRegionData extends RegionListView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final PostcodeAutoCompleteItem item;

    public PostcodeRegionData(@NotNull PostcodeAutoCompleteItem postcodeAutoCompleteItem) {
        i.g(postcodeAutoCompleteItem, "item");
        this.item = postcodeAutoCompleteItem;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    @NotNull
    public String getC() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084043695")) {
            return (String) iSurgeon.surgeon$dispatch("-2084043695", new Object[]{this});
        }
        String cityId = this.item.getCityId();
        if (cityId == null) {
            cityId = this.item.getProvinceId();
        }
        return cityId != null ? cityId : InitSecurityBridge.BLANK_STRING;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public int getCountryFlagRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307051347")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-307051347", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    @NotNull
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "263004804") ? iSurgeon.surgeon$dispatch("263004804", new Object[]{this}) : this.item;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public int getHighlightLimit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-142689852") ? ((Integer) iSurgeon.surgeon$dispatch("-142689852", new Object[]{this})).intValue() : getN().length();
    }

    @NotNull
    public final PostcodeAutoCompleteItem getItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1186083741") ? (PostcodeAutoCompleteItem) iSurgeon.surgeon$dispatch("1186083741", new Object[]{this}) : this.item;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    @NotNull
    public String getN() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240816348")) {
            return (String) iSurgeon.surgeon$dispatch("240816348", new Object[]{this});
        }
        String postCode = this.item.getPostCode();
        if (postCode == null) {
            postCode = this.item.getTitle();
        }
        return postCode != null ? postCode : InitSecurityBridge.BLANK_STRING;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    @Nullable
    public String getSubName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717026969")) {
            return (String) iSurgeon.surgeon$dispatch("717026969", new Object[]{this});
        }
        String autoCompleteDetailAddress = this.item.getAutoCompleteDetailAddress();
        if (autoCompleteDetailAddress != null && autoCompleteDetailAddress.length() != 0) {
            return autoCompleteDetailAddress;
        }
        ArrayList arrayListL = o.l(new String[]{this.item.getCityName(), this.item.getProvinceName()});
        if (arrayListL.isEmpty()) {
            return null;
        }
        return y.N(arrayListL, ", ", (String) null, (String) null, (l) null, 62);
    }
}
