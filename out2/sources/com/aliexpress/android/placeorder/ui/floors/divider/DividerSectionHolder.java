package com.aliexpress.android.placeorder.ui.floors.divider;

import android.graphics.Color;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.viewmodel.g;
import java.util.Map;
import jt.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/divider/DividerSectionHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Ljt/b;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DividerSectionHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lambda a;

    @NotNull
    public final View b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DividerSectionHolder(@NotNull View view, @NotNull a<? extends g> aVar) {
        super(view);
        i.f(aVar, "contextProvider");
        this.a = (Lambda) aVar;
        View viewFindViewById = view.findViewById(2131363147);
        i.e(viewFindViewById, "itemView.findViewById(R.id.divider_section_view)");
        this.b = viewFindViewById;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        IGalaxyComponent data;
        JSONObject fields;
        Map<String, Object> localParams;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068159554")) {
            iSurgeon.surgeon$dispatch("-1068159554", new Object[]{this, bVar});
            return;
        }
        g gVar = (g) this.a.invoke();
        PageConfig pageConfigC = gVar != null ? gVar.c() : null;
        Object obj = (pageConfigC == null || (localParams = pageConfigC.getLocalParams()) == null) ? null : localParams.get("skipNoDefaultPaymentInHalfScreen");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String string = (bVar == null || (data = bVar.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString("beforeTag");
        View view = this.b;
        if (zBooleanValue && i.a(string, "aeg_payment_checkout_std")) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        String sectionColor = pageConfigC != null ? pageConfigC.getSectionColor() : null;
        if (sectionColor == null || sectionColor.length() == 0) {
            view.setBackgroundColor(Color.parseColor("#F5F5F5"));
            return;
        }
        try {
            view.setBackgroundColor(Color.parseColor(sectionColor));
        } catch (IllegalArgumentException unused) {
            view.setBackgroundColor(Color.parseColor("#F5F5F5"));
        }
    }
}
