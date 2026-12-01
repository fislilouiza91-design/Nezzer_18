package com.aliexpress.android.moduleaidetail.ahe.event;

import android.content.Context;
import android.text.TextUtils;
import b50.a;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.searchframework.rcmd.database.DetailIPVVIewModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.o;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ahe/event/DetailAHEEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DetailAHEEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722187470")) {
            iSurgeon.surgeon$dispatch("-722187470", new Object[]{this, event, args, runtimeContext});
            return;
        }
        Object objL = runtimeContext != null ? runtimeContext.l() : null;
        qe0.c cVar = objL instanceof qe0.c ? (qe0.c) objL : null;
        if (cVar != null) {
            HashMap map = cVar.a;
            if (map == null || !map.isEmpty()) {
                Object obj2 = map != null ? map.get("DinamicXComponent") : null;
                if (obj2 instanceof IDMComponent) {
                    IDMComponent iDMComponent = (IDMComponent) obj2;
                    if (iDMComponent.getEventMap() == null || event == null) {
                        return;
                    }
                    if (args == null) {
                        obj = null;
                    } else {
                        if (!(args.length == 0)) {
                            obj = args[0];
                        } else {
                            obj = null;
                        }
                    }
                    if (!(obj instanceof String) || TextUtils.isEmpty((CharSequence) obj)) {
                        return;
                    }
                    DetailIPVVIewModel.g.c(runtimeContext.K().getContext(), iDMComponent.getType());
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("runtimeContext", runtimeContext);
                    Object objP = args != null ? o.p(1, args) : null;
                    linkedHashMap.put("strArgs", objP instanceof String ? (String) objP : null);
                    pe0.c cVar2 = pe0.c.a;
                    String str = (String) obj;
                    Context context = runtimeContext.K().getContext();
                    a aVar = new a();
                    Object objP2 = args != null ? o.p(1, args) : null;
                    cVar2.c(str, context, aVar, iDMComponent, linkedHashMap, objP2 instanceof String ? (String) objP2 : null);
                }
            }
        }
    }
}
