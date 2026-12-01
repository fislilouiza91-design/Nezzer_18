package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class BuildInFilterModule$onCreate$jsBridge$2 extends FunctionReferenceImpl implements l<JSONObject, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BuildInFilterModule$onCreate$jsBridge$2(Object obj) {
        super(1, obj, BuildInFilterModule.class, "requestSearchFromJson", "requestSearchFromJson(Lcom/alibaba/fastjson/JSONObject;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((JSONObject) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196214476")) {
            iSurgeon.surgeon$dispatch("-1196214476", new Object[]{this, jSONObject});
        } else {
            ((BuildInFilterModule) ((CallableReference) this).receiver).w(jSONObject);
        }
    }
}
