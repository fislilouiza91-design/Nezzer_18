package jt;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public final AHETemplateItem a(@NotNull GalaxyTemplate galaxyTemplate) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189216098")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("189216098", new Object[]{this, galaxyTemplate});
        }
        i.f(galaxyTemplate, AHEWrapperView.TEMPLATE);
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = t.p(t.p(ht.d.a(galaxyTemplate), "ahe$", InitSecurityBridge.BLANK_STRING), "native$", InitSecurityBridge.BLANK_STRING);
        String str = galaxyTemplate.version;
        long jLongValue = -1;
        if (str != null && (lI = s.i(str)) != null) {
            jLongValue = lI.longValue();
        }
        aHETemplateItem.version = jLongValue;
        aHETemplateItem.templateUrl = galaxyTemplate.url;
        return aHETemplateItem;
    }

    @NotNull
    public final List<AHETemplateItem> b(@NotNull List<? extends GalaxyTemplate> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766702867")) {
            return (List) iSurgeon.surgeon$dispatch("1766702867", new Object[]{this, list});
        }
        List<? extends GalaxyTemplate> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(a.a((GalaxyTemplate) it.next()));
        }
        return arrayList;
    }
}
