package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.category.usecase.x;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/lv3/CategoryLv3FloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/aesearch/category/module/content/floor/lv3/c;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryLv3FloorHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FunctionReferenceImpl a;

    @NotNull
    public final iy.a b;

    @NotNull
    public final x c;

    @NotNull
    public final g d;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.category.module.content.floor.lv3.CategoryLv3FloorHolder$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass1 extends Lambda implements kv1.a<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1497828368") ? (String) iSurgeon.surgeon$dispatch("-1497828368", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryLv3FloorHolder(@NotNull View view, @NotNull kv1.a<String> aVar) {
        super(view);
        i.f(aVar, "tabIdProvider");
        this.a = (FunctionReferenceImpl) aVar;
        this.b = new iy.a(view);
        Context context = view.getContext();
        i.e(context, "itemView.context");
        this.c = new x(new h(context));
        this.d = new g(0);
    }

    public final void S(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135307468")) {
            iSurgeon.surgeon$dispatch("2135307468", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        TextView textView = (TextView) this.b.b(2131363596);
        if (textView == null) {
            return;
        }
        int identifier = textView.getResources().getIdentifier(z ? "icon_icChevronUp32" : "icon_icChevronDown32", "string", textView.getContext().getPackageName());
        if (identifier != 0) {
            textView.setText(textView.getContext().getString(identifier));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aesearch.category.module.content.floor.lv3.CategoryLv3FloorHolder$bindGrid$adapter$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.android.aesearch.category.module.content.floor.lv3.CategoryLv3FloorHolder$bindGrid$adapter$2] */
    public final void T(final hx.f fVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422867944")) {
            iSurgeon.surgeon$dispatch("1422867944", new Object[]{this, fVar, Boolean.valueOf(z)});
            return;
        }
        iy.a aVar = this.b;
        RecyclerView recyclerViewB = aVar.b(2131363597);
        if (recyclerViewB == null) {
            return;
        }
        aVar.t(2131363597, z);
        if (z) {
            if (recyclerViewB.getLayoutManager() == null) {
                recyclerViewB.setLayoutManager(new GridLayoutManager(recyclerViewB.getContext(), 3));
            }
            if (recyclerViewB.getItemDecorationCount() == 0) {
                recyclerViewB.addItemDecoration(new f());
            }
            e eVar = new e(new p<Integer, hx.g, l>() { // from class: com.aliexpress.android.aesearch.category.module.content.floor.lv3.CategoryLv3FloorHolder$bindGrid$adapter$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Number) obj).intValue(), (hx.g) obj2);
                    return l.a;
                }

                public final void invoke(int i, @NotNull hx.g gVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1420728587")) {
                        iSurgeon2.surgeon$dispatch("1420728587", new Object[]{this, Integer.valueOf(i), gVar});
                        return;
                    }
                    i.f(gVar, "item");
                    this.this$0.d.e(fVar, i);
                    this.this$0.c.a(gVar);
                }
            }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.category.module.content.floor.lv3.CategoryLv3FloorHolder$bindGrid$adapter$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m341invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m341invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1450393445")) {
                        iSurgeon2.surgeon$dispatch("-1450393445", new Object[]{this});
                        return;
                    }
                    this.this$0.d.f();
                    CategoryLv3FloorHolder categoryLv3FloorHolder = this.this$0;
                    categoryLv3FloorHolder.c.b(fVar, (String) categoryLv3FloorHolder.a.invoke());
                }
            });
            recyclerViewB.setAdapter(eVar);
            eVar.s(fVar.e(), fVar.c());
        }
    }

    public final int U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708973981")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1708973981", new Object[]{this})).intValue();
        }
        Integer numValueOf = Integer.valueOf(getBindingAdapterPosition());
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        RemoteImageView remoteImageViewB;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837432598")) {
            iSurgeon.surgeon$dispatch("-1837432598", new Object[]{this, cVar});
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setFullSpan(true);
        }
        if (cVar == null) {
            return;
        }
        hx.f fVarT0 = cVar.T0();
        boolean zU0 = cVar.U0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1404534909");
        iy.a aVar2 = this.b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1404534909", new Object[]{this, fVarT0, Boolean.valueOf(zU0)});
        } else {
            boolean z = fVarT0.g().length() > 0;
            aVar2.t(2131363600, z);
            if (z) {
                aVar2.q(2131363599, fVarT0.g());
                boolean z2 = fVarT0.h().length() > 0;
                aVar2.t(2131363601, z2);
                if (z2 && (remoteImageViewB = aVar2.b(2131363601)) != null) {
                    remoteImageViewB.load(fVarT0.h());
                }
                aVar2.t(2131363596, fVarT0.a());
                if (fVarT0.a()) {
                    S(zU0);
                }
            }
        }
        T(fVarT0, cVar.U0());
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "327868378")) {
            iSurgeon3.surgeon$dispatch("327868378", new Object[]{this, cVar, fVarT0});
        } else if (fVarT0.a()) {
            aVar2.p(2131363600, new CategoryLv3FloorHolder$bindFoldToggle$1(cVar, this, fVarT0));
        }
        aVar2.t(2131363595, false);
        if (cVar.V0()) {
            this.d.c(fVarT0, U());
        }
    }
}
