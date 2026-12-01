package com.aliexpress.android.aesearch.srp.module.popx;

import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService;
import j00.c;
import j00.d;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wx.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class POPxModule extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "popx";

    @Nullable
    public com.aliexpress.android.aesearch.srp.module.popx.a d;

    @Nullable
    public IGlobalHouyiFacadeService e;

    public static final class a implements ISearchService.IAddonViewListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService.IAddonViewListener
        public final void onAddView(@Nullable View view, @Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-111546660")) {
                iSurgeon.surgeon$dispatch("-111546660", new Object[]{this, view, bool});
            }
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService.IAddonViewListener
        public final void onRemoveView(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "382233048")) {
                iSurgeon.surgeon$dispatch("382233048", new Object[]{this, view});
            }
        }
    }

    public static final void p(POPxModule pOPxModule) {
        pOPxModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220418825")) {
            iSurgeon.surgeon$dispatch("-220418825", new Object[]{pOPxModule});
            return;
        }
        com.aliexpress.android.aesearch.srp.module.popx.a aVar = pOPxModule.d;
        if (aVar != null && aVar.S0()) {
            pOPxModule.r(aVar.P0());
        }
    }

    public static final void q(POPxModule pOPxModule) {
        pOPxModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766847223")) {
            iSurgeon.surgeon$dispatch("1766847223", new Object[]{pOPxModule});
            return;
        }
        com.aliexpress.android.aesearch.srp.module.popx.a aVar = pOPxModule.d;
        if (aVar != null && aVar.T0()) {
            pOPxModule.r(aVar.W0());
        }
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-383535071") ? (String) iSurgeon.surgeon$dispatch("-383535071", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152500139")) {
            iSurgeon.surgeon$dispatch("1152500139", new Object[]{this, dVar});
        } else {
            n("event_first_render_complete", new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.popx.POPxModule$onCreate$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m545invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m545invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1374938857")) {
                        iSurgeon2.surgeon$dispatch("1374938857", new Object[]{this});
                    } else {
                        POPxModule.p(this.this$0);
                    }
                }
            });
            o("event_list_last_visible_position", new kv1.l<Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.popx.POPxModule$onCreate$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Integer) obj);
                    return l.a;
                }

                public final void invoke(@Nullable Integer num) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1701390033")) {
                        iSurgeon2.surgeon$dispatch("-1701390033", new Object[]{this, num});
                        return;
                    }
                    if ((num != null ? num.intValue() : -1) >= 19) {
                        POPxModule.q(this.this$0);
                    }
                }
            });
        }
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1650724692")) {
            iSurgeon.surgeon$dispatch("1650724692", new Object[]{this});
            return;
        }
        IGlobalHouyiFacadeService iGlobalHouyiFacadeService = this.e;
        if (iGlobalHouyiFacadeService != null) {
            iGlobalHouyiFacadeService.onSearchDestroyed();
        }
        com.aliexpress.android.aesearch.srp.module.popx.a aVar = this.d;
        if (aVar != null) {
            aVar.V0();
        }
        this.d = null;
        this.e = null;
    }

    @Override // j00.c
    public final void m(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864179934")) {
            iSurgeon.surgeon$dispatch("-1864179934", new Object[]{this, bVar});
        } else {
            this.d = bVar instanceof com.aliexpress.android.aesearch.srp.module.popx.a ? (com.aliexpress.android.aesearch.srp.module.popx.a) bVar : null;
        }
    }

    public final void r(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968322671")) {
            iSurgeon.surgeon$dispatch("1968322671", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        IGlobalHouyiFacadeService iGlobalHouyiFacadeService = this.e;
        if (iGlobalHouyiFacadeService == null) {
            iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
            this.e = iGlobalHouyiFacadeService;
        }
        if (iGlobalHouyiFacadeService == null) {
            return;
        }
        iGlobalHouyiFacadeService.processIncrementActivitiesAndTriggerImmediatelyForSearch(jSONObject, new a());
    }
}
