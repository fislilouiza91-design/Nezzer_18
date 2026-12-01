package com.aliexpress.android.moduleaidetail.ui.sku.provider;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import c60.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.sku.AdjustTriggerType;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class KRSkuProvider extends BaseSkuProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public SkuPropertyRowView d;

    @Nullable
    public TextView e;

    @Nullable
    public String f;

    @Nullable
    public final String B(@NotNull List<c60.e> list) {
        Object next;
        String strK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79333169")) {
            return (String) iSurgeon.surgeon$dispatch("-79333169", new Object[]{this, list});
        }
        i.f(list, "properties");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            c60.e eVar = (c60.e) it.next();
            Iterator<T> it2 = eVar.f().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((f) next).o());
            f fVar = (f) next;
            if (fVar != null && (strK = eVar.k()) != null && strK.length() != 0) {
                str = eVar.k() + ": " + fVar.i();
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        String strN = y.N(arrayList, ", ", (String) null, (String) null, (l) null, 62);
        if (strN.length() > 0) {
            return strN;
        }
        return null;
    }

    public final void C(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591206212")) {
            iSurgeon.surgeon$dispatch("-591206212", new Object[]{this, view});
            return;
        }
        view.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = 0;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void D(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000170529")) {
            iSurgeon.surgeon$dispatch("2000170529", new Object[]{this, view});
            return;
        }
        view.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    @NotNull
    public final Map<String, SkuPropertyRowView> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161569476")) {
            return (Map) iSurgeon.surgeon$dispatch("161569476", new Object[]{this});
        }
        String str = this.f;
        if (str == null) {
            return i0.e();
        }
        SkuPropertyRowView skuPropertyRowView = this.d;
        return skuPropertyRowView == null ? i0.e() : h0.b(new Pair(str, skuPropertyRowView));
    }

    @Override // p60.c
    @NotNull
    public final List<c60.e> h(@NotNull List<c60.e> list) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407029877")) {
            return (List) iSurgeon.surgeon$dispatch("-1407029877", new Object[]{this, list});
        }
        i.f(list, "allProperties");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c60.e eVar = (c60.e) next;
            if (eVar.e() && eVar.f().size() > 1) {
                break;
            }
        }
        c60.e eVar2 = (c60.e) next;
        return eVar2 != null ? q.b(eVar2) : EmptyList.INSTANCE;
    }

    @Override // p60.c
    public final void i(@NotNull View view, @NotNull List<c60.e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301840615")) {
            iSurgeon.surgeon$dispatch("301840615", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        if (list.isEmpty()) {
            C(view);
            return;
        }
        D(view);
        c60.e eVar = (c60.e) y.G(list);
        this.f = eVar.j();
        String strB = B(list);
        TextView textView = this.e;
        if (textView != null) {
            if (strB == null && (strB = eVar.k()) == null) {
                strB = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(strB);
        }
        SkuPropertyRowView skuPropertyRowView = this.d;
        if (skuPropertyRowView != null) {
            skuPropertyRowView.setData(eVar);
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void j(@NotNull View view, @NotNull List<c60.e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935220074")) {
            iSurgeon.surgeon$dispatch("-935220074", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        if (list.isEmpty()) {
            C(view);
            return;
        }
        D(view);
        c60.e eVar = (c60.e) y.G(list);
        String strB = B(list);
        TextView textView = this.e;
        if (textView != null) {
            if (strB == null && (strB = eVar.k()) == null) {
                strB = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(strB);
        }
        SkuPropertyRowView skuPropertyRowView = this.d;
        if (skuPropertyRowView != null) {
            skuPropertyRowView.refresh(eVar);
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider
    @NotNull
    public final View x(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057914274")) {
            return (View) iSurgeon.surgeon$dispatch("-1057914274", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560976, viewGroup, false);
        this.e = (TextView) viewA.findViewById(2131367950);
        SkuPropertyRowView skuPropertyRowView = (SkuPropertyRowView) viewA.findViewById(2131366492);
        this.d = skuPropertyRowView;
        skuPropertyRowView.setOnValueClickListener(new p<String, String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRSkuProvider$onCreateContentView$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (String) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str, @NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1920869702")) {
                    iSurgeon2.surgeon$dispatch("-1920869702", new Object[]{this, str, str2});
                    return;
                }
                i.f(str, "propertyId");
                i.f(str2, "valueId");
                this.this$0.A(str, str2);
                this.this$0.t().H3(str, str2, AdjustTriggerType.ChangeSku);
                this.this$0.w();
            }
        });
        z(viewA, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRSkuProvider$onCreateContentView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m760invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m760invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2051201531")) {
                    iSurgeon2.surgeon$dispatch("-2051201531", new Object[]{this});
                } else {
                    this.this$0.y();
                }
            }
        });
        return viewA;
    }
}
