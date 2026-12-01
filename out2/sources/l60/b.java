package l60;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ViewPager.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIPicViewFragment a;

    public b(AIPicViewFragment aIPicViewFragment) {
        this.a = aIPicViewFragment;
    }

    public final void onPageScrollStateChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979692878")) {
            iSurgeon.surgeon$dispatch("-979692878", new Object[]{this, Integer.valueOf(i)});
        }
    }

    public final void onPageScrolled(int i, float f, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616875183")) {
            iSurgeon.surgeon$dispatch("-1616875183", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
        }
    }

    public final void onPageSelected(int i) {
        Intent intent;
        ProductDetail.SkuPropertyValue skuPropertyValueA;
        AIPicViewFragment.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076133501")) {
            iSurgeon.surgeon$dispatch("2076133501", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        AIPicViewFragment aIPicViewFragment = this.a;
        aIPicViewFragment.k = i;
        if (com.aliexpress.service.utils.a.p(aIPicViewFragment.getContext())) {
            TextView textView = aIPicViewFragment.t;
            if (textView == null) {
                i.o("tvIndicateText");
                throw null;
            }
            StringBuilder sb = new StringBuilder();
            AIPicViewFragment.b bVar = aIPicViewFragment.s;
            sb.append((bVar != null ? ((com.alibaba.felin.core.adapter.b) bVar).a.size() : 1) - aIPicViewFragment.k);
            sb.append('/');
            AIPicViewFragment.b bVar2 = aIPicViewFragment.s;
            sb.append(bVar2 != null ? Integer.valueOf(((com.alibaba.felin.core.adapter.b) bVar2).a.size()) : null);
            textView.setText(sb.toString());
        } else {
            TextView textView2 = aIPicViewFragment.t;
            if (textView2 == null) {
                i.o("tvIndicateText");
                throw null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aIPicViewFragment.k + 1);
            sb2.append('/');
            AIPicViewFragment.b bVar3 = aIPicViewFragment.s;
            sb2.append(bVar3 != null ? Integer.valueOf(((com.alibaba.felin.core.adapter.b) bVar3).a.size()) : null);
            textView2.setText(sb2.toString());
        }
        AIPicViewFragment.b bVar4 = aIPicViewFragment.s;
        if (aIPicViewFragment.M2(bVar4 != null ? (AIPicViewFragment.c) ((com.alibaba.felin.core.adapter.b) bVar4).a.get(i) : null)) {
            JSONObject jSONObject = new JSONObject();
            AIPicViewFragment.b bVar5 = aIPicViewFragment.s;
            if (bVar5 == null || (cVar = (AIPicViewFragment.c) ((com.alibaba.felin.core.adapter.b) bVar5).a.get(i)) == null) {
                skuPropertyValueA = null;
            } else {
                skuPropertyValueA = cVar.a();
                if (skuPropertyValueA == null) {
                    skuPropertyValueA = cVar.c();
                }
            }
            jSONObject.put("skuPv", skuPropertyValueA);
            jSONObject.put("index", Integer.valueOf(aIPicViewFragment.k));
            jSONObject.put("isSkuImage", Boolean.TRUE);
            EventCenter.b().d(EventBean.build(EventType.build("back_from_black_light", 1799), jSONObject));
        }
        FragmentActivity activity = aIPicViewFragment.getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("productId");
        if (x.c(stringExtra)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("productId", stringExtra);
        ke.i.g("Page_Detail_BigPic_Switch_Exposure", map);
        try {
            Bundle arguments = aIPicViewFragment.getArguments();
            if ("ClothLookbook".equals(arguments != null ? arguments.getString("scene") : null)) {
                HashMap map2 = new HashMap();
                map2.put("index", String.valueOf(i));
                map2.put("sense", "ClothLookbook");
                ke.i.g("Page_Detail_BDG_FlulScreenViewer_Exposure", map2);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
