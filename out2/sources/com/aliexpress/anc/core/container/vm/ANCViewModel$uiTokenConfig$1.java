package com.aliexpress.anc.core.container.vm;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00060\u0006 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00052&\u0010\u0004\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001 \u0003*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lpt/g;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "kotlin.jvm.PlatformType", "it", "Landroidx/lifecycle/LiveData;", "Lcom/alibaba/fastjson/JSONObject;", "<anonymous>", "(Lpt/g;)Landroidx/lifecycle/LiveData;"}, k = 3, mv = {1, 5, 1})
public final class ANCViewModel$uiTokenConfig$1 extends Lambda implements kv1.l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ANCViewModel$uiTokenConfig$1 INSTANCE = new ANCViewModel$uiTokenConfig$1();

    public ANCViewModel$uiTokenConfig$1() {
        super(1);
    }

    public final LiveData<JSONObject> invoke(pt.g<List<IAncItemModel>> gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1130832923") ? (LiveData) iSurgeon.surgeon$dispatch("-1130832923", new Object[]{this, gVar}) : gVar.i();
    }
}
