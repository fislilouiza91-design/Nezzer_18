package lx1;

import androidx.annotation.NonNull;
import com.braintreepayments.api.c3;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.InteractOption;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements ix1.b, ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        MtopBuilder mtopBuilder = aVar.n;
        if (!(mtopBuilder instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
        MtopRequest mtopRequest = aVar.b;
        Mtop mtop = aVar.a;
        MtopResponse mtopResponse = aVar.c;
        mtop.d.getClass();
        boolean zIsSessionInvalid = mtopResponse.isSessionInvalid();
        if (!tx1.c.r.H) {
            zIsSessionInvalid = zIsSessionInvalid && mtopRequest.isNeedEcode();
        }
        if (!zIsSessionInvalid || mtopBusiness.getRetryTime() != 0) {
            return "CONTINUE";
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
            TBSdkLog.d("mtopsdk.CheckSessionDuplexFilter", aVar.h, "execute CheckSessionAfterFilter.");
        }
        String str = mtopBusiness.mtopProp.userInfo;
        RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str, mtopBusiness);
        if (mtopBusiness.isShowLoginUI()) {
            mtopsdk.mtop.common.b bVar = mtopBusiness.listener;
            if (bVar instanceof IInteractingListener) {
                ((IInteractingListener) bVar).onInteract(InteractOption.LOGIN);
            }
        }
        RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopResponse);
        return "STOP";
    }

    @Override // ix1.b
    public final String b(hx1.a aVar) {
        MtopBuilder mtopBuilder = aVar.n;
        if (mtopBuilder instanceof MtopBusiness) {
            MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
            MtopRequest mtopRequest = aVar.b;
            Mtop mtop = aVar.a;
            boolean zIsNeedEcode = mtopRequest.isNeedEcode();
            try {
                String str = mtopBusiness.mtopProp.userInfo;
                if (zIsNeedEcode && !RemoteLogin.isSessionValid(mtop, str)) {
                    if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                        TBSdkLog.d("mtopsdk.CheckSessionDuplexFilter", aVar.h, "execute CheckSessionBeforeFilter.isSessionInvalid = false");
                    }
                    RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str, mtopBusiness);
                    if (mtopBusiness.isShowLoginUI()) {
                        mtopsdk.mtop.common.b bVar = mtopBusiness.listener;
                        if (bVar instanceof IInteractingListener) {
                            ((IInteractingListener) bVar).onInteract(InteractOption.LOGIN);
                        }
                    }
                    RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopRequest);
                    return "STOP";
                }
                if (zIsNeedEcode && c3.c(mtop.h(str))) {
                    LoginContext loginContext = RemoteLogin.getLoginContext(mtop, str);
                    if (loginContext != null && !c3.c(loginContext.sid)) {
                        if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                            TBSdkLog.d("mtopsdk.CheckSessionDuplexFilter", aVar.h, "session in loginContext is valid but mtopInstance's sid is null");
                        }
                        mtop.l(str, loginContext.sid, loginContext.userId, null);
                        return "CONTINUE";
                    }
                    if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                        TBSdkLog.d("mtopsdk.CheckSessionDuplexFilter", aVar.h, "execute CheckSessionBeforeFilter.isSessionInvalid = true,getLoginContext = null");
                    }
                    RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str, mtopBusiness);
                    if (mtopBusiness.isShowLoginUI()) {
                        mtopsdk.mtop.common.b bVar2 = mtopBusiness.listener;
                        if (bVar2 instanceof IInteractingListener) {
                            ((IInteractingListener) bVar2).onInteract(InteractOption.LOGIN);
                        }
                    }
                    RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopRequest);
                    return "STOP";
                }
            } catch (Exception e) {
                TBSdkLog.e("mtopsdk.CheckSessionDuplexFilter", aVar.h, " execute CheckSessionBeforeFilter error.", e);
            }
        }
        return "CONTINUE";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "mtopsdk.CheckSessionDuplexFilter";
    }
}
