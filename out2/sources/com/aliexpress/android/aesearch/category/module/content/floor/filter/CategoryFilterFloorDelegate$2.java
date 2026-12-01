package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {InitSecurityBridge.BLANK_STRING, "<anonymous parameter 0>", "<anonymous parameter 1>", "Lcom/alibaba/fastjson/JSONObject;", "<anonymous parameter 2>", "Lkotlin/l;", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CategoryFilterFloorDelegate$2 extends Lambda implements q<String, String, JSONObject, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CategoryFilterFloorDelegate$2 INSTANCE = new CategoryFilterFloorDelegate$2();

    public CategoryFilterFloorDelegate$2() {
        super(3);
    }

    public final void invoke(@NotNull String str, @NotNull String str2, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462666240")) {
            iSurgeon.surgeon$dispatch("-462666240", new Object[]{this, str, str2, jSONObject});
        } else {
            i.f(str, "<anonymous parameter 0>");
            i.f(str2, "<anonymous parameter 1>");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((String) obj, (String) obj2, (JSONObject) obj3);
        return l.a;
    }
}
