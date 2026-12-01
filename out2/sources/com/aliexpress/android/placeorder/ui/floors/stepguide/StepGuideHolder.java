package com.aliexpress.android.placeorder.ui.floors.stepguide;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView;
import com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsViewNew;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.types.WithUtParams;
import dt.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import t80.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/stepguide/StepGuideHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lt80/c;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StepGuideHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Context a;
    public boolean b;

    public StepGuideHolder(@NotNull FrameLayout frameLayout) {
        super(frameLayout);
        this.a = frameLayout.getContext();
    }

    public final int S(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1964708854") ? ((Integer) iSurgeon.surgeon$dispatch("1964708854", new Object[]{this, Float.valueOf(f)})).intValue() : (int) o.b(this.a, 1, f);
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363434842")) {
            iSurgeon.surgeon$dispatch("-363434842", new Object[]{this, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        View view = ((RecyclerView.ViewHolder) this).itemView;
        i.d(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        this.b = false;
        int iA1 = cVar.a1();
        Context context = this.a;
        if (iA1 == 2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2103188966")) {
                iSurgeon2.surgeon$dispatch("2103188966", new Object[]{this, frameLayout});
            } else {
                int iS = S(47.0f);
                frameLayout.setBackgroundColor(Color.parseColor("#FEF5F2"));
                i.e(context, "context");
                PlaceOrderStepsViewNew placeOrderStepsViewNew = new PlaceOrderStepsViewNew(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                placeOrderStepsViewNew.setLayoutParams(new FrameLayout.LayoutParams(-1, iS));
                placeOrderStepsViewNew.setStep(PlaceOrderStepsViewNew.StepMode.STEP_MODE_TWO, PlaceOrderStepsViewNew.Step.STEP_CONFIRM_ORDER);
                frameLayout.addView(placeOrderStepsViewNew);
            }
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1877059628")) {
                iSurgeon3.surgeon$dispatch("-1877059628", new Object[]{this, frameLayout});
            } else {
                int iS2 = S(15.0f);
                int iS3 = S(8.0f);
                frameLayout.setBackgroundColor(Color.parseColor("#F5F5F5"));
                frameLayout.setPadding(0, iS2, 0, iS3);
                i.e(context, "context");
                PlaceOrderStepsView placeOrderStepsView = new PlaceOrderStepsView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                placeOrderStepsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                placeOrderStepsView.setStep(PlaceOrderStepsView.StepMode.STEP_MODE_THREE, PlaceOrderStepsView.Step.STEP_CONFIRM_ORDER);
                frameLayout.addView(placeOrderStepsView);
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2064176231")) {
            iSurgeon4.surgeon$dispatch("2064176231", new Object[]{this, cVar});
            return;
        }
        WithUtParams.UtParams utParamsB1 = cVar.b1();
        String str = utParamsB1 != null ? utParamsB1.expName : null;
        if (this.b || utParamsB1 == null || str == null) {
            return;
        }
        this.b = true;
        ke.i.f("Page_PlaceOrder", str, utParamsB1.args);
    }
}
