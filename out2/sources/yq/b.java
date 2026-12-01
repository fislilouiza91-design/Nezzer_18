package yq;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.monitor.printer.model.ItemInfo;
import com.aliexpress.adc.utils.m;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nIPerformancePrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/IPerformancePrinter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1855#2,2:87\n*S KotlinDebug\n*F\n+ 1 IPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/IPerformancePrinter\n*L\n22#1:87,2\n*E\n"})
public abstract class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    public b(@NotNull JSONObject jSONObject) {
        i.f(jSONObject, "performanceData");
        this.a = jSONObject;
    }

    @Nullable
    public final ItemInfo a(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044243172")) {
            return (ItemInfo) iSurgeon.surgeon$dispatch("1044243172", new Object[]{this, list});
        }
        i.f(list, PhotoPickerActivity.PHOTO_PICKER_LIST);
        if (list.size() == 3) {
            return new ItemInfo(list.get(0), Long.valueOf(b(list.get(1), list.get(2))));
        }
        if (list.size() == 2) {
            return new ItemInfo(list.get(0), this.a.get(list.get(1)));
        }
        return null;
    }

    public final long b(@NotNull String str, @NotNull String str2) {
        JSONObject jSONObject = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543208564")) {
            return ((Long) iSurgeon.surgeon$dispatch("543208564", new Object[]{this, str, str2})).longValue();
        }
        i.f(str, "end");
        i.f(str2, "start");
        try {
            Long l = jSONObject.getLong(str2);
            if (l == null) {
                l = null;
            }
            Long l2 = jSONObject.getLong(str);
            Long l3 = l2 != null ? l2 : null;
            if (l == null || l3 == null) {
                return -1L;
            }
            return l3.longValue() - l.longValue();
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return -1L;
        }
    }

    @NotNull
    public abstract List<ItemInfo> c();

    public final long d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465346769")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1465346769", new Object[]{this, str})).longValue();
        }
        Long l = this.a.getLong(str);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    @NotNull
    public final List<ItemInfo> e() {
        Collection collectionI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52734313")) {
            return (List) iSurgeon.surgeon$dispatch("-52734313", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1899882403")) {
            collectionI = (List) iSurgeon2.surgeon$dispatch("-1899882403", new Object[]{this});
        } else {
            m mVar = m.a;
            collectionI = r.i(new ItemInfo[]{new ItemInfo("ADC: deviceLevel", String.valueOf(mVar.a())), new ItemInfo("ADC: deviceScore", String.valueOf(mVar.b()))});
        }
        arrayList.addAll(collectionI);
        ISurgeon iSurgeon3 = $surgeonFlag;
        Iterator it = (InstrumentAPI.support(iSurgeon3, "-517171622") ? (List) iSurgeon3.surgeon$dispatch("-517171622", new Object[]{this}) : r.g(new List[]{r.g(new String[]{"ADC:webViewGetType", "webViewGetType"}), r.g(new String[]{"ADC:createViewTime", "createViewTime"}), r.g(new String[]{"ADC:webviewInitTime", "webviewInitTime"}), r.g(new String[]{"ADC:webviewCostTime", "webviewCostTime"}), r.g(new String[]{"ADC:ucWebview", "ucWebview"}), r.g(new String[]{"ADC:adcEnter:stage1", "pageInit", "pageEnterTime"}), r.g(new String[]{"ADC:adcEnter:stage2", "pageNavigationStart", "pageInit"}), r.g(new String[]{"ADC:adcRenderEnd", "adcRenderEnd"}), r.g(new String[]{"ADC:renderType", "renderType"}), r.g(new String[]{"ADC:adcTTI", "adcTTI"}), r.g(new String[]{"ADC:webviewCreateType", "webViewGetType"})})).iterator();
        while (it.hasNext()) {
            ItemInfo itemInfoA = a((List) it.next());
            if (itemInfoA != null) {
                arrayList.add(itemInfoA);
            }
        }
        return arrayList;
    }

    public abstract void f(@NotNull List<ItemInfo> list);
}
