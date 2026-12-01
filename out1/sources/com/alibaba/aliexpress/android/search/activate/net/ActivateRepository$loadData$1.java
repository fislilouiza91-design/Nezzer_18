package com.alibaba.aliexpress.android.search.activate.net;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Lcom/alibaba/aliexpress/android/search/activate/bean/ActivateTppResult;", "kotlin.jvm.PlatformType", "objs", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "invoke", "([Ljava/lang/Object;)Lcom/alibaba/aliexpress/android/search/activate/bean/ActivateTppResult;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class ActivateRepository$loadData$1 extends Lambda implements l<Object[], ActivateTppResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ActivateRepository$loadData$1 INSTANCE = new ActivateRepository$loadData$1();

    public ActivateRepository$loadData$1() {
        super(1);
    }

    public final ActivateTppResult invoke(@NotNull Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641119928")) {
            return (ActivateTppResult) iSurgeon.surgeon$dispatch("-1641119928", new Object[]{this, objArr});
        }
        i.f(objArr, "objs");
        Object obj = objArr[0];
        i.d(obj, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult");
        ActivateTppResult activateTppResult = (ActivateTppResult) obj;
        ActivateTppResult activateTppResult2 = new ActivateTppResult();
        activateTppResult2.dynamicCellList = activateTppResult.dynamicCellList;
        activateTppResult2.bigSaleBanner = activateTppResult.bigSaleBanner;
        activateTppResult2.equityText = activateTppResult.equityText;
        activateTppResult2.equityType = activateTppResult.equityType;
        activateTppResult2.aheTemplateItemMap.clear();
        Map<String, AHETemplateItem> map = activateTppResult2.aheTemplateItemMap;
        Map<String, AHETemplateItem> map2 = activateTppResult.aheTemplateItemMap;
        i.e(map2, "render.aheTemplateItemMap");
        map.putAll(map2);
        activateTppResult2.aheTemplateItemList.clear();
        List<AHETemplateItem> list = activateTppResult2.aheTemplateItemList;
        List<AHETemplateItem> list2 = activateTppResult.aheTemplateItemList;
        i.e(list2, "render.aheTemplateItemList");
        list.addAll(list2);
        return activateTppResult2;
    }
}
