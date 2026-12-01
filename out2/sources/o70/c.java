package o70;

import android.os.Bundle;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements ViewPager.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuNewPicViewFragment a;

    public c(AISkuNewPicViewFragment aISkuNewPicViewFragment) {
        this.a = aISkuNewPicViewFragment;
    }

    public final void onPageScrollStateChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901989085")) {
            iSurgeon.surgeon$dispatch("901989085", new Object[]{this, Integer.valueOf(i)});
        }
    }

    public final void onPageScrolled(int i, float f, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543177092")) {
            iSurgeon.surgeon$dispatch("-1543177092", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
        }
    }

    public final void onPageSelected(int i) {
        AISkuNewPicViewFragment.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663921256")) {
            iSurgeon.surgeon$dispatch("663921256", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        AISkuNewPicViewFragment aISkuNewPicViewFragment = this.a;
        aISkuNewPicViewFragment.k = i;
        ProductDetail.SkuPropertyValue skuPropertyValueC = null;
        if (com.aliexpress.service.utils.a.p(aISkuNewPicViewFragment.getContext())) {
            TextView textView = aISkuNewPicViewFragment.t;
            if (textView == null) {
                i.o("tv_indicate_text");
                throw null;
            }
            StringBuilder sb = new StringBuilder();
            AISkuNewPicViewFragment.b bVar = aISkuNewPicViewFragment.s;
            sb.append((bVar != null ? ((com.alibaba.felin.core.adapter.b) bVar).a.size() : 1) - aISkuNewPicViewFragment.k);
            sb.append('/');
            AISkuNewPicViewFragment.b bVar2 = aISkuNewPicViewFragment.s;
            sb.append(bVar2 != null ? Integer.valueOf(((com.alibaba.felin.core.adapter.b) bVar2).a.size()) : null);
            textView.setText(sb.toString());
        } else {
            TextView textView2 = aISkuNewPicViewFragment.t;
            if (textView2 == null) {
                i.o("tv_indicate_text");
                throw null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aISkuNewPicViewFragment.k + 1);
            sb2.append('/');
            AISkuNewPicViewFragment.b bVar3 = aISkuNewPicViewFragment.s;
            sb2.append(bVar3 != null ? Integer.valueOf(((com.alibaba.felin.core.adapter.b) bVar3).a.size()) : null);
            textView2.setText(sb2.toString());
        }
        AISkuNewPicViewFragment.b bVar4 = aISkuNewPicViewFragment.s;
        if (aISkuNewPicViewFragment.M2(bVar4 != null ? (AISkuNewPicViewFragment.c) ((com.alibaba.felin.core.adapter.b) bVar4).a.get(i) : null)) {
            JSONObject jSONObject = new JSONObject();
            AISkuNewPicViewFragment.b bVar5 = aISkuNewPicViewFragment.s;
            if (bVar5 != null && (cVar = (AISkuNewPicViewFragment.c) ((com.alibaba.felin.core.adapter.b) bVar5).a.get(i)) != null) {
                ProductDetail.SkuPropertyValue skuPropertyValueA = cVar.a();
                skuPropertyValueC = skuPropertyValueA != null ? skuPropertyValueA : cVar.c();
            }
            jSONObject.put("skuPv", skuPropertyValueC);
            jSONObject.put("index", Integer.valueOf(aISkuNewPicViewFragment.k));
            jSONObject.put("isSkuImage", Boolean.TRUE);
            EventCenter.b().d(EventBean.build(EventType.build("back_from_black_light", 1799), jSONObject));
        }
        FragmentActivity activity = aISkuNewPicViewFragment.getActivity();
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        String stringExtra = activity.getIntent().getStringExtra("productId");
        if (x.c(stringExtra)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("productId", stringExtra);
        ke.i.g("Page_Detail_BigPic_Switch_Exposure", map);
        try {
            Bundle arguments = aISkuNewPicViewFragment.getArguments();
            i.c(arguments);
            if ("ClothLookbook".equals(arguments.getString("scene"))) {
                HashMap map2 = new HashMap();
                map2.put("index", String.valueOf(i));
                map2.put("sense", "ClothLookbook");
                ke.i.g("Page_Detail_BDG_FlulScreenViewer_Exposure", map2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
