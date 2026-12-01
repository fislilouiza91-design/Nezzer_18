package com.braintreepayments.api;

import com.huawei.agconnect.exception.AGCServerException;
import com.taobao.accs.flowcontrol.FlowControl;
import java.net.HttpURLConnection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 implements g1 {

    @NotNull
    public final g1 a = new q();

    @Override // com.braintreepayments.api.g1
    @NotNull
    public final String a(int i, @NotNull HttpURLConnection httpURLConnection) throws Exception {
        try {
            String strA = this.a.a(i, httpURLConnection);
            kotlin.jvm.internal.i.e(strA, "{\n        baseParser.par…seCode, connection)\n    }");
            return strA;
        } catch (AuthorizationException e) {
            throw new AuthorizationException(new ErrorWithResponse(AGCServerException.AUTHENTICATION_FAILED, e.getMessage()).get_message());
        } catch (UnprocessableEntityException e2) {
            throw new ErrorWithResponse(FlowControl.STATUS_FLOW_CTRL_BRUSH, e2.getMessage());
        }
    }
}
