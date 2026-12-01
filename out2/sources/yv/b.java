package yv;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate;
import d5.c;
import d5.f;
import d5.g;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ItemAHEDelegate a;

    public b(ItemAHEDelegate itemAHEDelegate) {
        this.a = itemAHEDelegate;
    }

    public final void onNotificationListener(@Nullable c cVar) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647158118")) {
            iSurgeon.surgeon$dispatch("1647158118", new Object[]{this, cVar});
            return;
        }
        yb0.a aVar = yb0.a.a;
        ArrayList arrayList = cVar.a;
        ItemAHEDelegate itemAHEDelegate = this.a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aVar.c((AHETemplateItem) it.next(), itemAHEDelegate.a.b());
            }
        }
        ArrayList arrayList2 = cVar.b;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                aVar.b((AHETemplateItem) it2.next(), itemAHEDelegate.a.b());
            }
        }
        ArrayList arrayList3 = cVar.c;
        if (arrayList3 != null) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                aVar.g(itemAHEDelegate.a.b(), (f) it3.next());
            }
        }
        if (itemAHEDelegate.g) {
            ArrayList<AHETemplateItem> arrayList4 = cVar.a;
            if (arrayList4 != null) {
                for (AHETemplateItem aHETemplateItem : arrayList4) {
                    e eVar = e.a;
                    if (eVar.f()) {
                        String str = "[AHEDelegate] updateFlow download callback refresh " + aHETemplateItem.name;
                        StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                        sb.append("[AHEDelegate] updateFlow download callback refresh " + aHETemplateItem.name);
                        System.out.println((Object) sb.toString());
                        if (eVar.g()) {
                            eVar.a().add(str);
                        }
                    }
                }
            }
            ItemAHEDelegate.t(itemAHEDelegate, cVar.a);
        }
        ArrayList arrayList5 = cVar.b;
        if (arrayList5 == null || arrayList5.isEmpty() || (i = itemAHEDelegate.f) >= 2) {
            return;
        }
        itemAHEDelegate.f = i + 1;
        e eVar2 = e.a;
        if (eVar2.f()) {
            String str2 = "[AHEDelegate] updateFlow ahe download retry #" + itemAHEDelegate.f + " for " + arrayList5.size() + " items";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[AHEDelegate] updateFlow ahe download retry #" + itemAHEDelegate.f + " for " + arrayList5.size() + " items");
            System.out.println((Object) sb2.toString());
            if (eVar2.g()) {
                eVar2.a().add(str2);
            }
        }
        itemAHEDelegate.a.e(arrayList5);
    }
}
