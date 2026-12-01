package com.lazada.msg.ui.data.model.req;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lazada/msg/ui/data/model/req/ButtonsReq;", "Lcom/lazada/msg/ui/data/model/req/TargetAccountIdReq;", "fromCode", "", "accountId", "(Ljava/lang/String;Ljava/lang/String;)V", "getParams", "", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ButtonsReq extends TargetAccountIdReq {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    @Nullable
    public final String fromCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonsReq(@Nullable String str, @NotNull String str2) {
        super(str2);
        i.f(str2, "accountId");
        this.fromCode = str;
    }

    @Override // com.lazada.msg.ui.data.model.req.TargetAccountIdReq, com.lazada.msg.ui.data.model.req.I18NReq, nm1.b
    @NotNull
    public Map<String, String> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847317424")) {
            return (Map) iSurgeon.surgeon$dispatch("-1847317424", new Object[]{this});
        }
        Map<String, String> params = super.getParams();
        String str = this.fromCode;
        if (str != null) {
            params.put("fromCode", str);
        }
        return params;
    }
}
