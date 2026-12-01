package t60;

import android.app.Activity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.task.task.BusinessResult;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w50.f a;

    /* JADX INFO: renamed from: t60.a$a, reason: collision with other inner class name */
    public static final class C0205a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WeakReference<e0<i<AddToShopcartResult>>> a;

        public C0205a(@NotNull WeakReference<e0<i<AddToShopcartResult>>> weakReference) {
            this.a = weakReference;
        }

        public final AddToShopcartResult a(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1691214524")) {
                return (AddToShopcartResult) iSurgeon.surgeon$dispatch("-1691214524", new Object[]{this, obj});
            }
            if (obj instanceof JSONObject) {
                return (AddToShopcartResult) JSON.toJavaObject((JSON) obj, AddToShopcartResult.class);
            }
            if (obj instanceof AddToShopcartResult) {
                return (AddToShopcartResult) obj;
            }
            return null;
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            i iVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2106145047")) {
                iSurgeon.surgeon$dispatch("2106145047", new Object[]{this, businessResult});
                return;
            }
            e0<i<AddToShopcartResult>> e0Var = this.a.get();
            if (e0Var == null) {
                return;
            }
            String localizedMessage = null;
            Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                try {
                    ke.i.u("GOPDetailCompClk", i0.i(new Pair[]{new Pair("actionName", "EDG_Addtocart_Success"), new Pair("harness_detail", "true")}));
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                iVar = new i(h.d, a(businessResult.getData()));
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                try {
                    ke.i.u("GOPDetailCompClk", i0.i(new Pair[]{new Pair("actionName", "EDG_Addtocart_Fail"), new Pair("harness_detail", "true")}));
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
                Object data = businessResult.getData();
                GdmBaseException gdmBaseException = data instanceof AkException ? (AkException) data : null;
                AddToShopcartResult addToShopcartResultA = a(businessResult.getData());
                String resultMsg = businessResult.getResultMsg();
                if (resultMsg != null) {
                    localizedMessage = resultMsg;
                } else if (gdmBaseException != null) {
                    localizedMessage = gdmBaseException.getLocalizedMessage();
                }
                h hVar = h.d;
                iVar = new i(h.a.a(localizedMessage, gdmBaseException), addToShopcartResultA);
            } else {
                AddToShopcartResult addToShopcartResultA2 = a(businessResult != null ? businessResult.getData() : null);
                h hVar2 = h.d;
                iVar = new i(h.a.a("response null", (Throwable) null), addToShopcartResultA2);
            }
            e0Var.m(iVar);
        }
    }

    public static final class b extends e0<i<? extends AddToShopcartResult>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicBoolean l = new AtomicBoolean(false);

        @NotNull
        public final C0205a m = new C0205a(new WeakReference(this));
        public final /* synthetic */ String o;
        public final /* synthetic */ String p;
        public final /* synthetic */ long q;
        public final /* synthetic */ String r;
        public final /* synthetic */ String s;
        public final /* synthetic */ Map<String, String> t;
        public final /* synthetic */ String u;
        public final /* synthetic */ String v;
        public final /* synthetic */ Activity w;

        public b(String str, String str2, long j, String str3, String str4, Map<String, String> map, String str5, String str6, Activity activity) {
            this.o = str;
            this.p = str2;
            this.q = j;
            this.r = str3;
            this.s = str4;
            this.t = map;
            this.u = str5;
            this.v = str6;
            this.w = activity;
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1988805741")) {
                iSurgeon.surgeon$dispatch("1988805741", new Object[]{this});
                return;
            }
            if (this.l.compareAndSet(false, true)) {
                IShoppingCartDIService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
                if (serviceInstance == null || !serviceInstance.addToCartNeedLogin() || j61.a.b().k()) {
                    a.this.a.a(this.o, this.p, this.q, this.r, this.s, this.t, this.m, this.u, this.v, this.w);
                    return;
                }
                GdmBaseException aeNeedLoginException = new AeNeedLoginException("NeedLogin");
                h hVar = h.d;
                m(new i(h.a.a("NotLogin", aeNeedLoginException), (Object) null));
            }
        }
    }

    public a(@NotNull w50.f fVar) {
        this.a = fVar;
    }

    @NotNull
    public final LiveData<i<AddToShopcartResult>> a(@Nullable String str, @NotNull String str2, long j, @Nullable String str3, @NotNull String str4, @Nullable Map<String, String> map, @Nullable String str5, @Nullable String str6, @Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870149044")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-870149044", new Object[]{this, str, str2, Long.valueOf(j), str3, str4, map, str5, str6, activity});
        }
        kotlin.jvm.internal.i.f(str2, "productCount");
        kotlin.jvm.internal.i.f(str4, "carrierId");
        return new b(str, str2, j, str3, str4, map, str5, str6, activity);
    }
}
