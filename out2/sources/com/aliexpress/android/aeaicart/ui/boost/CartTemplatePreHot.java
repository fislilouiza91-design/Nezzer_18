package com.aliexpress.android.aeaicart.ui.boost;

import com.ahe.android.hybridengine.b;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHEAddOnProgressBarWidgetNode;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartAddOnTrackEventHandler;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartContextGetDataParser;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartGlobalEventHandler;
import com.lazada.msg.ui.component.translationpanel.i;
import java.lang.ref.WeakReference;
import kotlin.e;
import kotlin.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartTemplatePreHot implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final e<x0> b = f.b(new kv1.a<x0>() { // from class: com.aliexpress.android.aeaicart.ui.boost.CartTemplatePreHot$Companion$preHotEngine$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x0 m111invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1370703896")) {
                return (x0) iSurgeon.surgeon$dispatch("1370703896", new Object[]{this});
            }
            x0 x0Var = new x0(i.a("carts", true));
            x0Var.n(AHECartAddOnTrackEventHandler.AHE_EVENT_CART_ADDON_TRACK, new AHECartAddOnTrackEventHandler());
            x0Var.n(AHECartGlobalEventHandler.DX_EVENT_CART_GLOBAL_EVENT, new AHECartGlobalEventHandler());
            x0Var.m(AHECartContextGetDataParser.DX_EVENT_CART_CONTEXT_GET, new AHECartContextGetDataParser(new WeakReference(null)));
            x0Var.q(AHEAddOnProgressBarWidgetNode.AHE_ADDON_WIDGET_NODE_ID, new AHEAddOnProgressBarWidgetNode.Builder());
            return x0Var;
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final x0 a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "674926094") ? (x0) iSurgeon.surgeon$dispatch("674926094", new Object[]{this}) : (x0) CartTemplatePreHot.b.getValue();
        }
    }

    @NotNull
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-192432867") ? (x0) iSurgeon.surgeon$dispatch("-192432867", new Object[]{this}) : a.a();
    }

    @NotNull
    public final String[] b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1757785906") ? (String[]) iSurgeon.surgeon$dispatch("-1757785906", new Object[]{this}) : new String[]{"ae_trade_services_banner", "cart_expired_items_title", "cart_group_shop_header", "cart_head_filter_tab", "po_delivery_service_guarantee", "po_security_announcement_kr", "cart_empty_component", "cart_expired_product_component", "cart_group_title", "cart_product", "po_security_announcement", "po_services_announcement"};
    }
}
