package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.app.Activity;
import android.content.Context;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NegativeFeedBackManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f7116a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<Context> f7118c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.aliexpress.service.task.task.async.a f7117b = new com.aliexpress.service.task.task.async.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f7119d = new a();

    public static class FeedBackItem implements Serializable {
        public String action;
        public String appId;
        public String title;
        public Map<String, String> trace;
    }

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            AeResultException aeResultException;
            b bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1932606732")) {
                iSurgeon.surgeon$dispatch("1932606732", new Object[]{this, businessResult});
                return;
            }
            NegativeFeedBackManager negativeFeedBackManager = NegativeFeedBackManager.this;
            negativeFeedBackManager.d();
            if (businessResult != null) {
                int i10 = businessResult.mResultCode;
                if (i10 == 0) {
                    String msg = ((RecommendFeedBackData) businessResult.getData()).getMsg();
                    b bVar2 = negativeFeedBackManager.f7116a;
                    if (bVar2 != null) {
                        bVar2.b(msg);
                        return;
                    }
                    return;
                }
                if (i10 != 1 || (aeResultException = (AkException) businessResult.getData()) == null) {
                    return;
                }
                WeakReference<Context> weakReference = negativeFeedBackManager.f7118c;
                if (weakReference != null && weakReference.get() != null) {
                    ug0.i.c(aeResultException, (Activity) negativeFeedBackManager.f7118c.get());
                }
                if (aeResultException instanceof AeResultException) {
                    String message = aeResultException.getMessage();
                    if (!x.f(message) || (bVar = negativeFeedBackManager.f7116a) == null) {
                        return;
                    }
                    bVar.a(message);
                }
            }
        }
    }

    public interface b {
        void a(String str);

        void b(String str);

        void onDelete();
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NegativeFeedBackManager f7121a = new NegativeFeedBackManager();
    }

    public static NegativeFeedBackManager b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "596721900") ? (NegativeFeedBackManager) iSurgeon.surgeon$dispatch("596721900", new Object[0]) : c.f7121a;
    }

    public final void a(b bVar, Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992837052")) {
            iSurgeon.surgeon$dispatch("992837052", new Object[]{this, bVar, context, str, str2});
            return;
        }
        this.f7116a = bVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-207010743")) {
            iSurgeon2.surgeon$dispatch("-207010743", new Object[]{this, context, str, str2});
            return;
        }
        va0.a tVar = new t("home_qp_feed_back", "mtop.relationrecommend.AliexpressRecommend.recommend", "1.0", "POST");
        tVar.putRequest("appId", str2);
        HashMap map = new HashMap();
        if (x.f(str)) {
            map.put("trace", str);
        }
        try {
            tVar.putRequest("params", ((JSON) JSON.toJSON(map)).toJSONString());
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.d("NSRecommendFeedBack error", e10, new Object[0]);
        }
        this.f7118c = new WeakReference<>(context);
        b bVar2 = this.f7116a;
        if (bVar2 != null) {
            bVar2.onDelete();
        }
        fb0.a.a().executeTask(hc.f.e(AHECallBackContext.STATUS_FAIL_USER).l(this.f7117b).k(tVar).j(true).g(this.f7119d).f());
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880606269")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("880606269", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671582735")) {
            iSurgeon.surgeon$dispatch("1671582735", new Object[]{this});
        }
    }
}
