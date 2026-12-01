package com.lazada.msg.ui.component.messageflow.message.ahe.jsbridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import ln1.a;
import ln1.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR0\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/jsbridge/MessageJsBride;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "", "action", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "Ljava/util/HashMap;", "Lln1/b;", "Lkotlin/collections/HashMap;", "mHandlers", "Ljava/util/HashMap;", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MessageJsBride extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final HashMap<String, b> mHandlers;

    public MessageJsBride() {
        HashMap<String, b> map = new HashMap<>();
        map.put("getMessage", new a());
        this.mHandlers = map;
    }

    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255634362")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-255634362", new Object[]{this, action, params, callback})).booleanValue();
        }
        b bVar = this.mHandlers.get(action);
        if (bVar != null) {
            return bVar.a(callback, params);
        }
        return false;
    }
}
