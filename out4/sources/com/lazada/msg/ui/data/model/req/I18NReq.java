package com.lazada.msg.ui.data.model.req;

import androidx.collection.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.message.kit.provider.Language;
import com.taobao.message.kit.util.I18NUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import nm1.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/lazada/msg/ui/data/model/req/I18NReq;", "Lnm1/b;", "<init>", "()V", "", "", "getParams", "()Ljava/util/Map;", CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, "Ljava/lang/String;", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class I18NReq implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    @NotNull
    public final String lang;

    public I18NReq() {
        Language currentLanguage = I18NUtil.getCurrentLanguage();
        String code = currentLanguage != null ? currentLanguage.getCode() : null;
        if (code == null) {
            code = Language.EN.getCode();
            i.e(code, "EN.code");
        }
        this.lang = code;
    }

    @Override // nm1.b
    @NotNull
    public Map<String, String> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315258507")) {
            return (Map) iSurgeon.surgeon$dispatch("315258507", new Object[]{this});
        }
        a aVar = new a();
        aVar.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, this.lang);
        return aVar;
    }
}
