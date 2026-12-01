package com.aliexpress.android.aesearch.srp.module.buildin;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.common.util.s;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final FrameLayout b;

    @NotNull
    public final BuildInFilterModule$onCreate$view$1 c;

    @NotNull
    public final BuildInFilterPanelView$ensurePanelInflated$3 d;

    public static final class a implements AEPopLayerPureViewCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback
        public final void onPopLayerPureViewCreateFailed(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1670357653")) {
                iSurgeon.surgeon$dispatch("-1670357653", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "errorMsg");
                invoke();
            }
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback
        public final void onPopLayerPureViewCreated(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-710889270")) {
                iSurgeon.surgeon$dispatch("-710889270", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            h hVar = h.this;
            if (((Boolean) hVar.c.invoke()).booleanValue()) {
                hVar.c(view);
            }
        }
    }

    public h(@NotNull Context context, @NotNull FrameLayout frameLayout, @NotNull BuildInFilterModule$onCreate$view$1 buildInFilterModule$onCreate$view$1, @NotNull BuildInFilterPanelView$ensurePanelInflated$3 buildInFilterPanelView$ensurePanelInflated$3) {
        this.a = context;
        this.b = frameLayout;
        this.c = buildInFilterModule$onCreate$view$1;
        this.d = buildInFilterPanelView$ensurePanelInflated$3;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364478408")) {
            iSurgeon.surgeon$dispatch("-364478408", new Object[]{this});
        } else {
            this.b.removeAllViews();
        }
    }

    public final void b(int i, int i2, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819314701")) {
            iSurgeon.surgeon$dispatch("-1819314701", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        Context context = this.a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        BuildInFilterPanelView$ensurePanelInflated$3 buildInFilterPanelView$ensurePanelInflated$3 = this.d;
        if (activity == null) {
            buildInFilterPanelView$ensurePanelInflated$3.invoke();
            return;
        }
        IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
        if (iGlobalHouyiFacadeService == null) {
            buildInFilterPanelView$ensurePanelInflated$3.invoke();
            return;
        }
        HashMap map = new HashMap();
        if (dh0.f.d()) {
            str = s.b(str, "dark_mode", "true");
        }
        kotlin.jvm.internal.i.e(str, "if (DarkModeUtil.isDarkM…            url\n        }");
        map.put(DialogData.ActionBtn.ACTION_URL, str);
        iGlobalHouyiFacadeService.getPopPureView(activity, IGlobalHouyiService.Constant.TYPE_WEBVIEW, 0.8d, map, new a());
    }

    public final void c(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812396368")) {
            iSurgeon.surgeon$dispatch("-1812396368", new Object[]{this, view});
            return;
        }
        FrameLayout frameLayout = this.b;
        frameLayout.removeAllViews();
        frameLayout.addView(view, -1, -1);
    }
}
