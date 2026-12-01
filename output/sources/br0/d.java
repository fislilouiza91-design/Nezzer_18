package br0;

import android.R;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.imagesearch.irp.IrpActivity;
import com.etao.feimagesearch.model.IrpParamModel;
import com.etao.feimagesearch.result.IrpJsBridge;
import com.twitter.sdk.android.core.models.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6110a = false;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(IrpActivity irpActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-65816633")) {
                iSurgeon.surgeon$dispatch("-65816633", new Object[]{this, irpActivity, Boolean.TRUE, Boolean.FALSE});
            } else {
                irpActivity.overridePendingTransition(0, R.anim.fade_out);
            }
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1220841597")) {
            iSurgeon.surgeon$dispatch("-1220841597", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1372906976")) {
            iSurgeon2.surgeon$dispatch("-1372906976", new Object[0]);
            return;
        }
        if (f6110a) {
            return;
        }
        xf1.b.f72966a = new b();
        WVPluginManager.registerPlugin(IrpJsBridge.NAME, (Class<? extends WVApiPlugin>) IrpJsBridge.class, true);
        IrpParamModel.sActivityClass = IrpActivity.class;
        IrpParamModel.DEFAULT_JS_URL = "https://sale.aliexpress.com/__mobile/weex/s-ae/ae-imagesearch/index/index.htm?wh_weex=true";
        IrpParamModel.DEFAULT_H5_URL = "https://sale.aliexpress.com/__mobile/weex/s-ae/ae-imagesearch/index/index.htm";
        IrpParamModel.WEEX_BUNDLE = "https://sale.aliexpress.com/__mobile/weex/s-ae/ae-imagesearch/index/index.htm?";
        h.f49123a = new a();
        xf1.a.f72965a = new c();
        f6110a = true;
    }
}
