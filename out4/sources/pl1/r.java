package pl1;

import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.common.data.ApiException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class r<TResult> {
    public a0<TResult> a;
    public final m0 b = new m0();
    public RequestHeader c;

    public abstract void a(ApiException apiException, Object obj);
}
