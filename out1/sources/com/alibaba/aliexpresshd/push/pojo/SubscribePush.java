package com.alibaba.aliexpresshd.push.pojo;

import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/alibaba/aliexpresshd/push/pojo/SubscribePush;", "Lva0/a;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "code", "Lkotlin/l;", "setCode", "(Ljava/lang/String;)V", "groupCode", "setGroupCode", CodeInputView.EMPTY_TEXT, "context", "setContext", "(Ljava/util/Map;)V", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SubscribePush extends a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public SubscribePush() {
        super("mtop.global.ug.grouppush.subscription.addSubscribe", "mtop.global.ug.grouppush.subscription.addSubscribe", "1.0", "POST");
    }

    public final void setCode(@NotNull String code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529358958")) {
            iSurgeon.surgeon$dispatch("529358958", new Object[]{this, code});
        } else {
            i.f(code, "code");
            putRequest("subCode", code);
        }
    }

    public final void setContext(@Nullable Map<String, String> context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690597989")) {
            iSurgeon.surgeon$dispatch("-1690597989", new Object[]{this, context});
            return;
        }
        if (context == null) {
            return;
        }
        try {
            putRequest("context", JSON.toJSONString(context));
        } catch (Exception e10) {
            eu0.i.a("SubscribePush_setContext", e10);
            e10.printStackTrace();
        }
    }

    public final void setGroupCode(@NotNull String groupCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295133111")) {
            iSurgeon.surgeon$dispatch("295133111", new Object[]{this, groupCode});
        } else {
            i.f(groupCode, "groupCode");
            putRequest("groupCode", groupCode);
        }
    }
}
