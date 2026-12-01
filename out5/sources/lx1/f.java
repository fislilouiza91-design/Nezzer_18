package lx1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.fc.FCAction;
import com.alibaba.wireless.security.open.middletier.fc.IFCActionCallback;
import com.alibaba.wireless.security.open.middletier.fc.IFCComponent;
import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.InteractOption;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements ix1.b, ix1.a {
    public g a;
    public jx1.a b;

    public class a implements IFCActionCallback {
        public final /* synthetic */ hx1.a a;
        public final /* synthetic */ MtopBuilder b;
        public final /* synthetic */ Mtop c;
        public final /* synthetic */ MtopResponse d;

        /* JADX INFO: renamed from: lx1.f$a$a, reason: collision with other inner class name */
        public class RunnableC0123a implements Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ FCAction.FCMainAction b;
            public final /* synthetic */ long c;
            public final /* synthetic */ HashMap d;

            public RunnableC0123a(long j, FCAction.FCMainAction fCMainAction, long j2, HashMap map) {
                this.a = j;
                this.b = fCMainAction;
                this.c = j2;
                this.d = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = new StringBuilder("--->###sessionId = ");
                sb.append(this.a);
                sb.append(", MainAction = ");
                FCAction.FCMainAction fCMainAction = this.b;
                sb.append(fCMainAction);
                sb.append(", subAction = ");
                long j = this.c;
                sb.append(j);
                sb.append(", extraInfo = ");
                HashMap map = this.d;
                sb.append(map.toString());
                sb.append("### ");
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder(" [IFCActionCallback] onAction: ");
                sb2.append(string);
                a aVar = a.this;
                hx1.a aVar2 = aVar.a;
                sb2.append(aVar2.h);
                TBSdkLog.d("mtopsdk.FCDuplexFilter", null, sb2.toString());
                mtopsdk.mtop.util.f fVar = aVar2.g;
                fVar.getClass();
                fVar.J1 = mtopsdk.mtop.util.f.e();
                aVar2.g.C1 = fCMainAction.ordinal();
                mtopsdk.mtop.util.f fVar2 = aVar2.g;
                fVar2.D1 = j;
                FCAction.FCMainAction fCMainAction2 = FCAction.FCMainAction.RETRY;
                Mtop mtop = aVar.c;
                MtopBuilder mtopBuilder = aVar.b;
                if (fCMainAction == fCMainAction2) {
                    fVar2.E1 = 1;
                    String str = (String) map.get("x-bx-resend");
                    if (c3.e(str)) {
                        HashMap map2 = new HashMap();
                        try {
                            map2.put("x-bx-resend", URLEncoder.encode(str, OConstant.UTF_8));
                            mtopBuilder.headers(map2);
                        } catch (UnsupportedEncodingException unused) {
                            TBSdkLog.d("mtopsdk.FCDuplexFilter", null, "[IFCActionCallback]urlEncode x-bx-resend=" + str + "error");
                        }
                    }
                    if ((FCAction.FCSubAction.LOGIN.getValue() & j) > 0) {
                        RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                        String str2 = mtopBuilder.mtopProp.userInfo;
                        RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str2, (MtopBusiness) mtopBuilder);
                        if (mtopBuilder instanceof MtopBusiness) {
                            mtopsdk.mtop.common.b bVar = ((MtopBusiness) mtopBuilder).listener;
                            if (bVar instanceof IInteractingListener) {
                                ((IInteractingListener) bVar).onInteract(InteractOption.LOGIN);
                            }
                        }
                        RemoteLogin.login(mtop, str2, true, mtopBuilder);
                        return;
                    }
                    if ((FCAction.FCSubAction.WUA.getValue() & j) <= 0) {
                        if (mtopBuilder instanceof MtopBusiness) {
                            mtopsdk.mtop.common.b bVar2 = ((MtopBusiness) mtopBuilder).listener;
                            if (bVar2 instanceof IInteractingListener) {
                                ((IInteractingListener) bVar2).onInteract(InteractOption.ACTION_RETRY);
                            }
                        }
                        RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).retryRequest(mtop, "", (MtopBusiness) mtopBuilder);
                        return;
                    }
                    aVar2.d.wuaRetry = true;
                    if (mtopBuilder instanceof MtopBusiness) {
                        mtopsdk.mtop.common.b bVar3 = ((MtopBusiness) mtopBuilder).listener;
                        if (bVar3 instanceof IInteractingListener) {
                            ((IInteractingListener) bVar3).onInteract(InteractOption.ACTION_RETRY);
                        }
                    }
                    RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).retryRequest(mtop, "", (MtopBusiness) mtopBuilder);
                    return;
                }
                if (fCMainAction != FCAction.FCMainAction.FAIL) {
                    RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                        TBSdkLog.i("mtopsdk.FCDuplexFilter", aVar2.h, "[IFCActionCallback][SUCCESS/CANCEL/TIMEOUT] execute FCDuplexFilter apiKey=" + aVar2.b.getKey());
                    }
                    aVar2.c.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
                    aVar2.c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
                    nx1.a.b(aVar2);
                    return;
                }
                long value = j & FCAction.FCSubAction.LOGIN.getValue();
                MtopResponse mtopResponse = aVar.d;
                if (value > 0) {
                    String str3 = mtopBuilder.mtopProp.userInfo;
                    if (mtopBuilder instanceof MtopBusiness) {
                        mtopsdk.mtop.common.b bVar4 = ((MtopBusiness) mtopBuilder).listener;
                        if (bVar4 instanceof IInteractingListener) {
                            ((IInteractingListener) bVar4).onInteract(InteractOption.LOGIN);
                        }
                    }
                    RemoteLogin.login(mtop, str3, true, mtopBuilder);
                    RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                    mtopResponse.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
                    mtopResponse.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
                    if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                        TBSdkLog.i("mtopsdk.FCDuplexFilter", aVar2.h, "[IFCActionCallback] execute FCDuplexFilter apiKey=" + aVar2.b.getKey());
                    }
                    nx1.a.b(aVar2);
                    return;
                }
                if ((j & FCAction.FCSubAction.FL.getValue()) <= 0) {
                    RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                    aVar2.c.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
                    aVar2.c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
                    if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                        TBSdkLog.i("mtopsdk.FCDuplexFilter", aVar2.h, "[IFCActionCallback][FAIL] execute FCDuplexFilter apiKey=" + aVar2.b.getKey());
                    }
                    nx1.a.b(aVar2);
                    return;
                }
                RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                String key = aVar2.b.getKey();
                long jLongValue = ((Long) map.get("bx-sleep")).longValue();
                ox1.b.a(tx1.b.a(), jLongValue, key);
                aVar2.g.F1 = jLongValue;
                nx1.a.c(mtopResponse);
                if (c3.c(mtopResponse.getRetCode())) {
                    aVar2.c.setRetCode("ANDROID_SYS_API_FLOW_LIMIT_LOCKED");
                    aVar2.c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(420)");
                }
                if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                    String str4 = aVar2.h;
                    StringBuilder sbA = androidx.appcompat.view.a.a("[IFCActionCallback] doAfter execute FlowLimitDuplexFilter apiKey=", key, " ,retCode=");
                    sbA.append(mtopResponse.getRetCode());
                    TBSdkLog.i("mtopsdk.FCDuplexFilter", str4, sbA.toString());
                }
                nx1.a.b(aVar2);
            }
        }

        public a(hx1.a aVar, MtopBuilder mtopBuilder, Mtop mtop, MtopResponse mtopResponse) {
            this.a = aVar;
            this.b = mtopBuilder;
            this.c = mtop;
            this.d = mtopResponse;
        }

        public final void onAction(long j, FCAction.FCMainAction fCMainAction, long j2, HashMap map) {
            String str = this.a.h;
            mtopsdk.mtop.util.e.i(str != null ? str.hashCode() : hashCode(), new RunnableC0123a(j, fCMainAction, j2, map));
        }

        public final void onPreAction(long j, boolean z) {
            hx1.a aVar = this.a;
            aVar.g.A1 = String.valueOf(j);
            aVar.g.B1 = z;
        }
    }

    @Override // ix1.a
    public final String a(hx1.a aVar) {
        if ((tx1.c.r.y & 2) != 2) {
            aVar.g.b2 = 1;
            return e(aVar);
        }
        MtopResponse mtopResponse = aVar.c;
        int responseCode = mtopResponse.getResponseCode();
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.FCDuplexFilter", null, " [doAfter]response code " + responseCode);
        }
        Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
        String strA = fx1.a.a("bx-usesg", headerFields);
        if (c3.e(strA) && !Boolean.parseBoolean(strA)) {
            aVar.g.b2 = 2;
            return e(aVar);
        }
        if (!(aVar.n instanceof MtopBusiness)) {
            aVar.g.b2 = 3;
            return e(aVar);
        }
        if (headerFields == null) {
            return "CONTINUE";
        }
        try {
            HashMap map = new HashMap(headerFields);
            map.put("requestId", Arrays.asList(aVar.n.requestId));
            IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(aVar.a.d.e).getInterface(IFCComponent.class);
            mtopsdk.mtop.util.f fVar = aVar.g;
            fVar.getClass();
            fVar.G1 = mtopsdk.mtop.util.f.e();
            if (iFCComponent != null) {
                IFCComponent.ResponseHeaderType responseHeaderType = IFCComponent.ResponseHeaderType.KVL;
                if (iFCComponent.needFCProcessOrNot(responseCode, map, responseHeaderType)) {
                    mtopsdk.mtop.util.f fVar2 = aVar.g;
                    fVar2.getClass();
                    fVar2.H1 = mtopsdk.mtop.util.f.e();
                    MtopBuilder mtopBuilder = aVar.n;
                    Mtop mtop = aVar.a;
                    RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).addToRequestPool(mtop, "", (MtopBusiness) mtopBuilder);
                    a aVar2 = new a(aVar, mtopBuilder, mtop, mtopResponse);
                    mtopsdk.mtop.util.f fVar3 = aVar.g;
                    fVar3.getClass();
                    fVar3.I1 = mtopsdk.mtop.util.f.e();
                    TBSdkLog.d("mtopsdk.FCDuplexFilter", "[IFCActionCallback]start process fc ", aVar.h);
                    iFCComponent.processFCContent(responseCode, map, aVar2, responseHeaderType);
                    return "STOP";
                }
            }
            mtopsdk.mtop.util.f fVar4 = aVar.g;
            fVar4.getClass();
            fVar4.H1 = mtopsdk.mtop.util.f.e();
            return "CONTINUE";
        } catch (SecException e) {
            TBSdkLog.d("mtopsdk.FCDuplexFilter", null, "[IFCActionCallback] fc component exception , err code = " + e.getErrorCode());
            return "CONTINUE";
        } catch (Throwable th) {
            TBSdkLog.d("mtopsdk.FCDuplexFilter", null, "[IFCActionCallback] fc component exception , msg = " + th.getMessage());
            return "CONTINUE";
        }
    }

    @Override // ix1.b
    public final String b(hx1.a aVar) {
        g gVar = this.a;
        return gVar != null ? gVar.b(aVar) : "CONTINUE";
    }

    public final String e(hx1.a aVar) {
        jx1.a aVar2;
        g gVar = this.a;
        if (gVar == null || (aVar2 = this.b) == null) {
            TBSdkLog.g("mtopsdk.FCDuplexFilter", null, " [doAfter]flowLimitDuplexFilter or antiAttackAfterFilter create fail ");
            return "STOP";
        }
        MtopResponse mtopResponse = aVar.c;
        if (mtopResponse != null) {
            Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
            String strA = fx1.a.a("Bx-action", headerFields);
            String strA2 = fx1.a.a("location", headerFields);
            if (!TextUtils.isEmpty(strA)) {
                aVar.g.c2 = strA;
            }
            if (!TextUtils.isEmpty(strA2)) {
                aVar.g.d2 = strA2;
            }
        }
        TBSdkLog.d("mtopsdk.FCDuplexFilter", null, " [doOldFCAndAntiFilter] use old to do flow control, " + aVar.h);
        String strA3 = aVar2.a(aVar);
        return "STOP".equals(strA3) ? strA3 : gVar.a(aVar);
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "mtopsdk.FCDuplexFilter";
    }
}
