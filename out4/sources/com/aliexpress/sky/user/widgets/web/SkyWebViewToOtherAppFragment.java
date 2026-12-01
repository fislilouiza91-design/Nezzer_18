package com.aliexpress.sky.user.widgets.web;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.aliexpress.component.webview.e;
import d71.a;
import kotlin.Metadata;
import me.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/sky/user/widgets/web/SkyWebViewToOtherAppFragment;", "Lcom/aliexpress/component/webview/SimpleWebViewFragment;", "<init>", "()V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyWebViewToOtherAppFragment extends SimpleWebViewFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341275790")) {
            return (e) iSurgeon.surgeon$dispatch("341275790", new Object[]{this});
        }
        a aVar = new a(this);
        ((f) aVar).b = this;
        return aVar;
    }
}
