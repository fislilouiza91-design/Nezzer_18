package com.aliexpress.android.aesearch.recommend.module.waterfall;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/RcmdItemAHEFloorHolder;", "Lcom/aliexpress/android/aesearch/common/floor/product/ItemAHEFloorHolder;", "Lxx/b;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class RcmdItemAHEFloorHolder extends ItemAHEFloorHolder implements xx.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String j;

    @NotNull
    public final String k;

    @Nullable
    public final RcmdTabPageFragment l;

    @NotNull
    public final RcmdTabPageFragment$registerDelegate$delegate$1 m;

    @Nullable
    public final ez.b n;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdItemAHEFloorHolder$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass1 extends Lambda implements kv1.a<Float> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Float m429invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-965480133") ? (Float) iSurgeon.surgeon$dispatch("-965480133", new Object[]{this}) : Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdItemAHEFloorHolder(@NotNull FrameLayout frameLayout, @Nullable x0 x0Var, @Nullable RecyclerView recyclerView, @NotNull com.aliexpress.android.aesearch.common.floor.product.a aVar, @NotNull String str, @NotNull String str2, @Nullable RcmdTabPageFragment rcmdTabPageFragment, @Nullable ez.e eVar, @NotNull RcmdTabPageFragment$registerDelegate$delegate$1 rcmdTabPageFragment$registerDelegate$delegate$1) {
        super(frameLayout, x0Var, recyclerView, aVar);
        kotlin.jvm.internal.i.f(aVar, "callbacks");
        kotlin.jvm.internal.i.f(str, "spmB");
        kotlin.jvm.internal.i.f(str2, "pageName");
        kotlin.jvm.internal.i.f(rcmdTabPageFragment$registerDelegate$delegate$1, "globalCardHeightRatioProvider");
        this.j = str;
        this.k = str2;
        this.l = rcmdTabPageFragment;
        this.m = rcmdTabPageFragment$registerDelegate$delegate$1;
        this.n = (rcmdTabPageFragment == null || eVar == null) ? null : new ez.b(frameLayout, eVar);
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void U(float f, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1365030507")) {
            iSurgeon.surgeon$dispatch("1365030507", new Object[]{this, Integer.valueOf(i), Float.valueOf(f)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-763734002") ? ((Boolean) iSurgeon2.surgeon$dispatch("-763734002", new Object[]{this})).booleanValue() : t.m(tg0.e.q().g(), "KR", true)) {
            f = ((Number) invoke()).floatValue();
            if (f <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                f = 1.41f;
            }
        }
        super.U(f, i);
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void Z(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766291169")) {
            iSurgeon.surgeon$dispatch("-766291169", new Object[]{this, dVar, jSONObject, jSONObject2});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        String strConcat = this.k;
        if (strConcat.length() > 0) {
            if (!t.t(strConcat, "Page_", false)) {
                strConcat = "Page_".concat(strConcat);
            }
            jSONObject.put("pageName", strConcat);
        }
        String str = this.j;
        if (str.length() > 0) {
            jSONObject.put("spmB", str);
        }
        jSONObject.put("isCache", String.valueOf(dVar.n1()));
        jSONObject2.put("similarNewPath", "true");
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    @Nullable
    public final x4.c d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482956032")) {
            return (x4.c) iSurgeon.surgeon$dispatch("1482956032", new Object[]{this});
        }
        ez.b bVar = this.n;
        if (bVar != null) {
            return bVar.c();
        }
        return null;
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985366141")) {
            iSurgeon.surgeon$dispatch("1985366141", new Object[]{this});
            return;
        }
        ez.b bVar = this.n;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder, com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: g0 */
    public final void onBind(@Nullable com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228665370")) {
            iSurgeon.surgeon$dispatch("228665370", new Object[]{this, dVar});
            return;
        }
        for (int childCount = b0().getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = b0().getChildAt(childCount);
            if (kotlin.jvm.internal.i.a(childAt.getTag(), "jarvis_overlay") || kotlin.jvm.internal.i.a(childAt.getTag(), "addcart_overlay")) {
                b0().removeView(childAt);
            }
        }
        super.onBind(dVar);
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void h0(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160440710")) {
            iSurgeon.surgeon$dispatch("160440710", new Object[]{this, aHERootView});
            return;
        }
        ez.b bVar = this.n;
        if (bVar != null) {
            bVar.a(aHERootView);
        }
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final boolean j0(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554491447")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1554491447", new Object[]{this, dVar, Integer.valueOf(i)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        ez.b bVar = this.n;
        if (bVar == null) {
            return false;
        }
        bVar.d(this.l, dVar, i);
        return bVar.b();
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void k0(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760005920")) {
            iSurgeon.surgeon$dispatch("760005920", new Object[]{this, dVar, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        kotlin.jvm.internal.i.f(jSONObject, "initData");
        super.k0(jSONObject, dVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1642773735")) {
            iSurgeon2.surgeon$dispatch("1642773735", new Object[]{this, jSONObject, "rec"});
        } else {
            xx.b.a.b(this, jSONObject, "rec");
        }
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public final void onAttachedStateChange(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726327201")) {
            iSurgeon.surgeon$dispatch("-1726327201", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public final void onVisibleChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243583106")) {
            iSurgeon.surgeon$dispatch("-1243583106", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onVisibleChanged(z);
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a(BaseViewHolder.TAG));
            sb.append(": ");
            sb.append("onVisibleChanged: show = " + z + " ,getSectionPosition = " + getSectionPosition());
            System.out.println((Object) sb.toString());
        }
        if (z) {
            n0();
        } else {
            o0();
        }
    }
}
