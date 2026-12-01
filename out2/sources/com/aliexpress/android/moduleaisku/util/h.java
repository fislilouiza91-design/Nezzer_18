package com.aliexpress.android.moduleaisku.util;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    @NotNull
    public final List<AHETemplateItem> a(@Nullable List<? extends GalaxyTemplate> list) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-226384940")) {
            return (List) iSurgeon.surgeon$dispatch("-226384940", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        for (GalaxyTemplate galaxyTemplate : list) {
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            String str = galaxyTemplate.compName;
            if (str == null && (str = ((DynamicTemplate) galaxyTemplate).name) == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            aHETemplateItem.name = str;
            String str2 = galaxyTemplate.version;
            aHETemplateItem.version = (str2 == null || (lI = kotlin.text.s.i(str2)) == null) ? -1L : lI.longValue();
            aHETemplateItem.templateUrl = galaxyTemplate.url;
            arrayList.add(aHETemplateItem);
        }
        return arrayList;
    }
}
