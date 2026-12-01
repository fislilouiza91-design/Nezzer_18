package com.aliexpress.android.order.ui;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.aliexpress.module.addon.service.IAddOnService;
import com.aliexpress.module.addon.service.floor.ICardFloorContainer;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/CollectOrderHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/order/viewmodel/b;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CollectOrderHolder extends ANCHolder<com.aliexpress.android.order.viewmodel.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @Nullable
    public ICardFloorContainer b;

    public CollectOrderHolder(@NotNull View view) {
        super(view);
        this.a = (FrameLayout) view;
    }

    public static void S(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618927561")) {
            iSurgeon.surgeon$dispatch("-618927561", new Object[]{str});
        } else {
            if (str == null || str.length() == 0) {
                return;
            }
            ib0.a.e("lastCloseTime").x(str, System.currentTimeMillis());
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        Object obj;
        ICardFloorContainer cardFloorContainer;
        View dXView;
        boolean zBooleanValue = true;
        final int i = 0;
        com.aliexpress.android.order.viewmodel.b bVar = (com.aliexpress.android.order.viewmodel.b) aVar;
        FrameLayout frameLayout = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393425826")) {
            iSurgeon.surgeon$dispatch("-393425826", new Object[]{this, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1148653395")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1148653395", new Object[]{this, bVar})).booleanValue();
        } else {
            String strN0 = bVar.N0();
            long jO0 = bVar.O0();
            if (strN0 == null || strN0.length() == 0 || jO0 <= 0) {
                zBooleanValue = false;
            } else {
                long jI = ib0.a.e("lastCloseTime").i(strN0, 0L);
                if (jI <= 0 || System.currentTimeMillis() >= (jO0 * 1000) + jI) {
                    zBooleanValue = false;
                }
            }
        }
        if (zBooleanValue) {
            return;
        }
        try {
            IAddOnService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IAddOnService.class);
            if (serviceInstance != null && (cardFloorContainer = serviceInstance.getCardFloorContainer(((RecyclerView.ViewHolder) this).itemView.getContext())) != null) {
                this.b = cardFloorContainer;
                ke.f context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                ke.f fVar = context instanceof ke.f ? context : null;
                if (fVar != null) {
                    cardFloorContainer.setSpmPageTrack(fVar);
                }
                final String strN1 = bVar.N0();
                cardFloorContainer.bindCloseAction(new Runnable() { // from class: com.aliexpress.android.order.ui.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                CollectOrderHolder.S((String) strN1);
                                break;
                            case 1:
                                ((SimpleWebViewFragment) strN1).J2(false);
                                break;
                            case 2:
                                com.aliexpress.sky.user.ui.e.c((SkyCreatePasskeyActivity) strN1);
                                break;
                            default:
                                zl0.e.c((ValueAnimator) strN1);
                                break;
                        }
                    }
                });
                JSONObject jSONObjectP0 = bVar.P0();
                if (jSONObjectP0 != null && (dXView = cardFloorContainer.getDXView(jSONObjectP0)) != null) {
                    frameLayout.removeAllViews();
                    frameLayout.addView(dXView);
                }
                obj = Result.constructor-impl(kotlin.l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    try {
                        com.aliexpress.service.utils.l.c("CollectOrderHolder", "bind collect order floor failed: " + th.getMessage(), new Object[0]);
                        HashMap map = new HashMap();
                        map.put("print", th.toString());
                        map.put("tag", "CollectOrderHolder_onBind");
                        ke.i.u("OrderJSONParseError", map);
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                }
            }
        } catch (Throwable th3) {
            obj = Result.constructor-impl(kotlin.g.a(th3));
        }
    }
}
