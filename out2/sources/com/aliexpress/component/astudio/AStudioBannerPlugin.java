package com.aliexpress.component.astudio;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0014¨\u0006\n"}, d2 = {"Lcom/aliexpress/component/astudio/AStudioBannerPlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "execute", InitSecurityBridge.BLANK_STRING, "action", InitSecurityBridge.BLANK_STRING, "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
public final class AStudioBannerPlugin extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public boolean execute(@Nullable String action, @Nullable String params, @NotNull WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "343358533")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("343358533", new Object[]{this, action, params, callback})).booleanValue();
        }
        i.f(callback, "callback");
        callback.success();
        return true;
    }
}
