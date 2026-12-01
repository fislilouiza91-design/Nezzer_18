package q70;

import androidx.lifecycle.LiveData;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f a;

    public static final class a extends LiveData<i<? extends Boolean>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicBoolean l = new AtomicBoolean(false);
        public final /* synthetic */ ProductUltronDetail.AppRemindMeInfo m;
        public final /* synthetic */ h n;
        public final /* synthetic */ String o;

        public a(ProductUltronDetail.AppRemindMeInfo appRemindMeInfo, h hVar, String str) {
            this.m = appRemindMeInfo;
            this.n = hVar;
            this.o = str;
        }

        public static void n(a aVar, BusinessResult businessResult) {
            i iVar;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "670547468")) {
                iSurgeon.surgeon$dispatch("670547468", new Object[]{aVar, businessResult});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "this$0");
            String localizedMessage = null;
            Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                try {
                    Object data = businessResult.getData();
                    JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
                    obj = Result.constructor-impl(jSONObject != null ? jSONObject.getString(AHEWrapperView.DATA) : null);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                String str = (String) obj;
                if (str == null || str.length() <= 0) {
                    Boolean bool = Boolean.TRUE;
                    com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                    iVar = new i(com.alibaba.arch.h.a.a("failed by server response", (Throwable) null), bool);
                } else {
                    iVar = new i(com.alibaba.arch.h.d, Boolean.TRUE);
                }
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                Object data2 = businessResult.getData();
                GdmBaseException gdmBaseException = data2 instanceof AkException ? (AkException) data2 : null;
                String resultMsg = businessResult.getResultMsg();
                if (resultMsg != null) {
                    localizedMessage = resultMsg;
                } else if (gdmBaseException != null) {
                    localizedMessage = gdmBaseException.getLocalizedMessage();
                }
                Boolean bool2 = Boolean.FALSE;
                com.alibaba.arch.h hVar2 = com.alibaba.arch.h.d;
                iVar = new i(com.alibaba.arch.h.a.a(localizedMessage, gdmBaseException), bool2);
            } else {
                Boolean bool3 = Boolean.TRUE;
                com.alibaba.arch.h hVar3 = com.alibaba.arch.h.d;
                iVar = new i(com.alibaba.arch.h.a.a("response null", (Throwable) null), bool3);
            }
            aVar.m(iVar);
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-326836661")) {
                iSurgeon.surgeon$dispatch("-326836661", new Object[]{this});
                return;
            }
            ProductUltronDetail.AppRemindMeInfo appRemindMeInfo = this.m;
            if (appRemindMeInfo != null && this.l.compareAndSet(false, true)) {
                this.n.a.a(this.o, appRemindMeInfo, new com.aliexpress.w.library.page.bonus.source.c(this, 1));
            }
        }
    }

    public h(@NotNull f fVar) {
        kotlin.jvm.internal.i.f(fVar, "repo");
        this.a = fVar;
    }

    @NotNull
    public final LiveData<i<Boolean>> a(@Nullable String str, @Nullable ProductUltronDetail.AppRemindMeInfo appRemindMeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1142664191") ? (LiveData) iSurgeon.surgeon$dispatch("-1142664191", new Object[]{this, str, appRemindMeInfo}) : new a(appRemindMeInfo, this, str);
    }
}
