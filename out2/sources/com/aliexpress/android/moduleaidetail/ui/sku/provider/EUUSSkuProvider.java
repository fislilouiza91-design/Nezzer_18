package com.aliexpress.android.moduleaidetail.ui.sku.provider;

import android.view.View;
import android.view.ViewGroup;
import c60.f;
import com.alibaba.aliexpress.android.search.core.pop.feedback.o;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.sku.AdjustTriggerType;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuImageItemView;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class EUUSSkuProvider extends BaseSkuProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public RemoteImageView d;

    @Nullable
    public SkuPropertyRowView e;

    @Nullable
    public View f;

    @Nullable
    public String g;
    public boolean h;

    @Nullable
    public String i;
    public boolean j;

    public static void B(EUUSSkuProvider eUUSSkuProvider, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956028668")) {
            iSurgeon.surgeon$dispatch("1956028668", new Object[]{eUUSSkuProvider, view});
            return;
        }
        i.f(eUUSSkuProvider, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2027437709")) {
            iSurgeon2.surgeon$dispatch("2027437709", new Object[]{eUUSSkuProvider});
            return;
        }
        eUUSSkuProvider.h = true;
        RemoteImageView remoteImageView = eUUSSkuProvider.d;
        if (remoteImageView != null) {
            remoteImageView.setSelected(true);
        }
        eUUSSkuProvider.t().E3();
        try {
            ke.i.E("Page_Detail", "Page_Detail_Button-topskubtn_mainpicture_Click", "a1z65.detail.topsku.mainpicturebtn", (Map) null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void C(c60.e eVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659938335")) {
            iSurgeon.surgeon$dispatch("-1659938335", new Object[]{this, eVar, Boolean.valueOf(z)});
            return;
        }
        if (t().f3()) {
            List<f> listF = eVar.f();
            if (!(listF instanceof Collection) || !listF.isEmpty()) {
                Iterator<T> it = listF.iterator();
                while (it.hasNext()) {
                    if (((f) it.next()).o()) {
                        List<f> listF2 = eVar.f();
                        ArrayList arrayList = new ArrayList(s.m(listF2));
                        Iterator<T> it2 = listF2.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(f.a((f) it2.next(), false, false, false, null, 32703));
                        }
                        eVar = c60.e.a(eVar, arrayList, 16379);
                        break;
                    }
                }
            }
        }
        if (z) {
            SkuPropertyRowView skuPropertyRowView = this.e;
            if (skuPropertyRowView != null) {
                skuPropertyRowView.refresh(eVar);
            }
        } else {
            SkuPropertyRowView skuPropertyRowView2 = this.e;
            if (skuPropertyRowView2 != null) {
                skuPropertyRowView2.setData(eVar);
            }
        }
        if (!i.a(t().z2().d(), Boolean.TRUE)) {
            List<f> listF3 = eVar.f();
            if (!(listF3 instanceof Collection) || !listF3.isEmpty()) {
                Iterator<T> it3 = listF3.iterator();
                while (it3.hasNext()) {
                    if (((f) it3.next()).o()) {
                        D();
                        return;
                    }
                }
            }
        }
        this.h = true;
        RemoteImageView remoteImageView = this.d;
        if (remoteImageView == null) {
            return;
        }
        remoteImageView.setSelected(true);
    }

    public final void D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26580898")) {
            iSurgeon.surgeon$dispatch("26580898", new Object[]{this});
            return;
        }
        if (this.h) {
            this.h = false;
            RemoteImageView remoteImageView = this.d;
            if (remoteImageView == null) {
                return;
            }
            remoteImageView.setSelected(false);
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-950101525")) {
            iSurgeon.surgeon$dispatch("-950101525", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    @NotNull
    public final Map<String, SkuPropertyRowView> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726575491")) {
            return (Map) iSurgeon.surgeon$dispatch("-726575491", new Object[]{this});
        }
        String str = this.i;
        if (str == null) {
            return i0.e();
        }
        SkuPropertyRowView skuPropertyRowView = this.e;
        return skuPropertyRowView == null ? i0.e() : h0.b(new Pair(str, skuPropertyRowView));
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void e(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844009626")) {
            iSurgeon.surgeon$dispatch("-1844009626", new Object[]{this, jSONObject});
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("imageUrl") : null;
        if (string == null || string.length() == 0 || i.a(string, this.g)) {
            return;
        }
        this.g = string;
        RemoteImageView remoteImageView = this.d;
        if (remoteImageView != null) {
            remoteImageView.load(string);
        }
    }

    @Override // p60.c
    @NotNull
    public final List<c60.e> h(@NotNull List<c60.e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119241340")) {
            return (List) iSurgeon.surgeon$dispatch("-2119241340", new Object[]{this, list});
        }
        i.f(list, "allProperties");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((c60.e) obj).d()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p60.c
    public final void i(@NotNull View view, @NotNull List<c60.e> list) {
        RemoteImageView remoteImageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522249266")) {
            iSurgeon.surgeon$dispatch("-1522249266", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (list.isEmpty()) {
            return;
        }
        c60.e eVar = (c60.e) y.G(list);
        this.i = eVar.j();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-30556476")) {
            iSurgeon2.surgeon$dispatch("-30556476", new Object[]{this});
        } else {
            String str = this.g;
            if (str != null && str.length() > 0 && (remoteImageView = this.d) != null) {
                remoteImageView.load(str);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-777637913")) {
            iSurgeon3.surgeon$dispatch("-777637913", new Object[]{this, eVar});
        } else if (x50.a.a.b() && !this.j) {
            this.j = true;
            try {
                ke.i.e("Page_Detail", "Page_Detail_topskubtn_mainpicture_Exposure", "a1z65.detail.topsku.mainpicturebtn", (Map) null);
                ke.i.e("Page_Detail", "Page_Detail_topskubtn_more_Exposure", "a1z65.detail.topsku.morebtn", (Map) null);
                if (!eVar.f().isEmpty()) {
                    ke.i.e("Page_Detail", "Page_Detail_topskubtn_sku_Exposure", "a1z65.detail.topsku.skubtn", (Map) null);
                    ke.i.e("Page_Detail", "Page_Detail_BDG_SKU_Exposure", "a1z65.detail.sku.0", (Map) null);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        C(eVar, false);
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void j(@NotNull View view, @NotNull List<c60.e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647431537")) {
            iSurgeon.surgeon$dispatch("-1647431537", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (list.isEmpty()) {
            return;
        }
        C((c60.e) y.G(list), true);
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void n(@NotNull View view, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1812862522")) {
            iSurgeon.surgeon$dispatch("1812862522", new Object[]{this, view, str});
            return;
        }
        i.f(view, "contentView");
        super.n(view, str);
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider
    @NotNull
    public final View x(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-244833513")) {
            return (View) iSurgeon.surgeon$dispatch("-244833513", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560974, viewGroup, false);
        RemoteImageView remoteImageViewFindViewById = viewA.findViewById(2131364410);
        remoteImageViewFindViewById.setBackgroundResource(2131230972);
        remoteImageViewFindViewById.setOnClickListener(new o(this, 1));
        this.d = remoteImageViewFindViewById;
        SkuPropertyRowView skuPropertyRowView = (SkuPropertyRowView) viewA.findViewById(2131366492);
        this.e = skuPropertyRowView;
        skuPropertyRowView.setItemSpacingWithLastItemEnd(8, 40);
        final int i = (int) (viewA.getResources().getDisplayMetrics().density * 48.0f);
        skuPropertyRowView.setImageItemConfig(new kv1.l<SkuImageItemView, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSSkuProvider$onCreateContentView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SkuImageItemView) obj);
                return l.a;
            }

            public final void invoke(@NotNull SkuImageItemView skuImageItemView) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-360305780")) {
                    iSurgeon2.surgeon$dispatch("-360305780", new Object[]{this, skuImageItemView});
                } else {
                    i.f(skuImageItemView, "it");
                    skuImageItemView.setImageSize(i);
                }
            }
        });
        skuPropertyRowView.setOnValueClickListener(new p<String, String, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSSkuProvider$onCreateContentView$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (String) obj2);
                return l.a;
            }

            public final void invoke(@NotNull String str, @NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1108306145")) {
                    iSurgeon2.surgeon$dispatch("-1108306145", new Object[]{this, str, str2});
                    return;
                }
                i.f(str, "propertyId");
                i.f(str2, "valueId");
                this.this$0.A(str, str2);
                this.this$0.D();
                this.this$0.t().f4(false);
                this.this$0.t().H3(str, str2, AdjustTriggerType.ChangeSku);
            }
        });
        boolean z = viewA.getResources().getConfiguration().getLayoutDirection() == 1;
        View viewFindViewById = viewA.findViewById(2131368252);
        viewFindViewById.setBackgroundResource(z ? 2131231274 : 2131231273);
        z(viewFindViewById, new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSSkuProvider$onCreateContentView$4$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m755invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m755invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1686461117")) {
                    iSurgeon2.surgeon$dispatch("1686461117", new Object[]{this});
                } else {
                    this.this$0.y();
                }
            }
        });
        View viewFindViewById2 = viewA.findViewById(2131367942);
        viewFindViewById2.setScaleX(z ? -1.0f : 1.0f);
        z(viewFindViewById2, new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSSkuProvider$onCreateContentView$5$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m756invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m756invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1180902492")) {
                    iSurgeon2.surgeon$dispatch("1180902492", new Object[]{this});
                } else {
                    this.this$0.y();
                }
            }
        });
        this.f = viewFindViewById2;
        z(viewA, new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSSkuProvider$onCreateContentView$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m757invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m757invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "32242600")) {
                    iSurgeon2.surgeon$dispatch("32242600", new Object[]{this});
                } else {
                    this.this$0.y();
                }
            }
        });
        return viewA;
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674063694")) {
            iSurgeon.surgeon$dispatch("-674063694", new Object[]{this});
            return;
        }
        super.y();
        try {
            ke.i.E("Page_Detail", "Page_Detail_Button-topskubtn_more_Click", "a1z65.detail.topsku.morebtn", (Map) null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
