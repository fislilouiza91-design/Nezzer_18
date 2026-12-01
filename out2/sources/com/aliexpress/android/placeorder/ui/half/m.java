package com.aliexpress.android.placeorder.ui.half;

import android.widget.LinearLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m extends com.aliexpress.android.placeorder.viewmodel.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();

    @Nullable
    public final SemiSummaryData d;

    @NotNull
    public final r e;

    @NotNull
    public final SemiSummaryPageFragment$renderLines$1 f;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final GalaxyComponent a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-408761040")) {
                return (GalaxyComponent) iSurgeon.surgeon$dispatch("-408761040", new Object[]{m.g});
            }
            JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b("id", "semi_summary_content", "tag", "semi_summary_content");
            jSONObjectB.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, com.aliexpress.framework.pojo.b.a("type", "semi_summary_content", "compName", "semi_summary_content", jSONObjectB));
            return new GalaxyComponent(jSONObjectB, "native", null, null);
        }
    }

    public m(@Nullable SemiSummaryData semiSummaryData, @NotNull r rVar, @NotNull SemiSummaryPageFragment$renderLines$1 semiSummaryPageFragment$renderLines$1) {
        super(a.a());
        this.d = semiSummaryData;
        this.e = rVar;
        this.f = semiSummaryPageFragment$renderLines$1;
    }

    @NotNull
    public final kv1.l<LinearLayout, kotlin.l> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1377578177") ? (kv1.l) iSurgeon.surgeon$dispatch("-1377578177", new Object[]{this}) : this.f;
    }

    @NotNull
    public final r b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1600800576") ? (r) iSurgeon.surgeon$dispatch("-1600800576", new Object[]{this}) : this.e;
    }

    @Nullable
    public final SemiSummaryData c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1108034095") ? (SemiSummaryData) iSurgeon.surgeon$dispatch("1108034095", new Object[]{this}) : this.d;
    }
}
