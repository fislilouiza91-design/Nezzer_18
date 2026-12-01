package zy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.common.floor.product.d;
import com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel;
import kotlin.jvm.internal.i;
import ly.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sy.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends ly.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageViewModel b;

    @Nullable
    public JarvisOverlayRenderer c;

    public a(@NotNull RcmdTabPageViewModel rcmdTabPageViewModel) {
        i.f(rcmdTabPageViewModel, "viewModel");
        this.b = rcmdTabPageViewModel;
    }

    @Override // ly.a
    public final void d(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1160264080")) {
            iSurgeon.surgeon$dispatch("1160264080", new Object[]{this, bVar});
        } else {
            this.c = new JarvisOverlayRenderer(bVar.a());
        }
    }

    @Override // ly.a
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140438029")) {
            iSurgeon.surgeon$dispatch("1140438029", new Object[]{this});
            return;
        }
        JarvisOverlayRenderer jarvisOverlayRenderer = this.c;
        if (jarvisOverlayRenderer != null) {
            jarvisOverlayRenderer.clear();
        }
        this.c = null;
    }

    @Override // ly.a
    public final void g() {
        JarvisOverlayRenderer jarvisOverlayRenderer;
        b bVarC;
        RecyclerView recyclerViewD;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView recyclerViewD2;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802960150")) {
            iSurgeon.surgeon$dispatch("802960150", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1773616067")) {
            iSurgeon2.surgeon$dispatch("-1773616067", new Object[]{this});
            return;
        }
        c cVarQ1 = this.b.Q1();
        if (cVarQ1 == null || (jarvisOverlayRenderer = this.c) == null || (bVarC = c()) == null || (recyclerViewD = bVarC.d()) == null || (viewHolderFindViewHolderForAdapterPosition = recyclerViewD.findViewHolderForAdapterPosition(cVarQ1.e())) == null) {
            return;
        }
        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
        i.e(view, "holder.itemView");
        if (view.isShown()) {
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            if (!cVarQ1.a()) {
                jarvisOverlayRenderer.a(viewGroup, view, cVarQ1);
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1241030070")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1241030070", new Object[]{this})).booleanValue();
            } else {
                b bVarC2 = c();
                if (bVarC2 != null && (recyclerViewD2 = bVarC2.d()) != null && recyclerViewD2.getLayoutDirection() == 1) {
                    zBooleanValue = true;
                }
            }
            jarvisOverlayRenderer.b(viewGroup, view, cVarQ1, zBooleanValue);
        }
    }

    public final void j(@NotNull JSONObject jSONObject, @NotNull d dVar) {
        b bVarC;
        ANCContainerView aNCContainerViewB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948564759")) {
            iSurgeon.surgeon$dispatch("948564759", new Object[]{this, dVar, jSONObject});
            return;
        }
        JSONObject jSONObjectY0 = dVar.y0();
        if (jSONObjectY0 == null) {
            return;
        }
        String strH1 = dVar.h1();
        if (strH1.length() == 0 || (bVarC = c()) == null || (aNCContainerViewB = bVarC.b()) == null) {
            return;
        }
        int dataPositionByModel = aNCContainerViewB.getDataPositionByModel(dVar);
        RecyclerView.ViewHolder viewHolderByModel = aNCContainerViewB.getViewHolderByModel(dVar);
        BaseViewHolder baseViewHolder = viewHolderByModel instanceof BaseViewHolder ? (BaseViewHolder) viewHolderByModel : null;
        if (baseViewHolder != null) {
            this.b.w2(strH1, baseViewHolder.getSectionPosition(), dataPositionByModel, jSONObjectY0, this.b.p1(), jSONObject.getJSONObject("utLogMap"), jSONObject.getJSONObject("cardStatus"));
        }
    }
}
