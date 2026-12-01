package hy1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import mtopsdk.ssrcore.callback.SsrCallbackImpl;
import mtopsdk.ssrcore.callback.SsrFinishEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements iy1.a {
    @Override // iy1.a
    public final String c(gy1.g gVar) {
        gy1.b bVar = gVar.d;
        SsrResponse ssrResponse = gVar.f;
        bVar.E = System.currentTimeMillis();
        gy1.h.a(bVar.P, "bizRspCbDispatch", "");
        String str = gVar.b;
        SsrFinishEvent ssrFinishEvent = new SsrFinishEvent(ssrResponse);
        ssrFinishEvent.seqNo = str;
        ssrFinishEvent.statistics = bVar;
        bVar.M = fx1.a.a("x-s-traceid", ssrResponse.headers);
        bVar.N = fx1.a.a("eagleeye-traceid", ssrResponse.headers);
        if (TextUtils.isEmpty(ssrResponse.retCode)) {
            String strA = fx1.a.a("x-sec-reason", ssrResponse.headers);
            if (!TextUtils.isEmpty(strA)) {
                bVar.s = strA;
            }
        } else {
            bVar.s = ssrResponse.retCode;
        }
        bVar.q = ssrResponse.code;
        bVar.r = ssrResponse.netErrorCode;
        bVar.f();
        SsrCallbackImpl ssrCallbackImpl = gVar.k;
        if (ssrCallbackImpl == null) {
            return "CONTINUE";
        }
        ssrCallbackImpl.onFinish(ssrFinishEvent);
        return "CONTINUE";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "ssr.SsrExecuteCallbackAfterFilter";
    }
}
