package com.aliexpress.component.countrypickerv3.pojo;

import android.taobao.windvane.embed.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchItem;
import com.aliexpress.component.countrypickerv2.pojo.SearchItemData;
import com.aliexpress.component.countrypickerv2.pojo.SearchItemDisplay;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/component/countrypickerv3/pojo/SearchRegionData;", "Lcom/aliexpress/component/countrypickerv3/weight/RegionListView$c;", "Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchItem;", "areaSearchItem", "<init>", "(Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchItem;)V", InitSecurityBridge.BLANK_STRING, "getN", "()Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "getData", "()Ljava/lang/Object;", "getC", InitSecurityBridge.BLANK_STRING, "getCountryFlagRes", "()I", "getAreaSearchItem", "()Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchItem;", "Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchItem;", "library_release"}, k = 1, mv = {1, 4, 0})
public final class SearchRegionData extends RegionListView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final AreaSearchItem areaSearchItem;

    public SearchRegionData(@NotNull AreaSearchItem areaSearchItem) {
        i.g(areaSearchItem, "areaSearchItem");
        this.areaSearchItem = areaSearchItem;
    }

    @NotNull
    public final AreaSearchItem getAreaSearchItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-19466185") ? (AreaSearchItem) iSurgeon.surgeon$dispatch("-19466185", new Object[]{this}) : this.areaSearchItem;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    @NotNull
    public String getC() {
        String resultId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1714000596")) {
            return (String) iSurgeon.surgeon$dispatch("-1714000596", new Object[]{this});
        }
        SearchItemData data = this.areaSearchItem.getData();
        return (data == null || (resultId = data.getResultId()) == null) ? InitSecurityBridge.BLANK_STRING : resultId;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public int getCountryFlagRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829383416")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1829383416", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    @NotNull
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-964081719") ? iSurgeon.surgeon$dispatch("-964081719", new Object[]{this}) : this.areaSearchItem;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    @NotNull
    public String getN() {
        String resultName;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610859447")) {
            return (String) iSurgeon.surgeon$dispatch("610859447", new Object[]{this});
        }
        List<SearchItemDisplay> display = this.areaSearchItem.getDisplay();
        List<SearchItemDisplay> list = display;
        if (list == null || list.isEmpty()) {
            SearchItemData data = this.areaSearchItem.getData();
            return (data == null || (resultName = data.getResultName()) == null) ? InitSecurityBridge.BLANK_STRING : resultName;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = display.iterator();
        while (it.hasNext()) {
            String content = ((SearchItemDisplay) it.next()).getContent();
            if (content != null) {
                arrayList.add(content);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            String strC = (String) obj;
            if (i > 0) {
                strC = a.c(" ", strC);
            }
            arrayList2.add(strC);
            i = i2;
        }
        return y.N(arrayList2, InitSecurityBridge.BLANK_STRING, (String) null, (String) null, (l) null, 62);
    }
}
