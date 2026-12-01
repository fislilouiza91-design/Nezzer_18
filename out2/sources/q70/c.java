package q70;

import androidx.lifecycle.LiveData;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.p000repo.AISkuRepoImpl;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AISkuRepoImpl a;

    public static final class a extends LiveData<i<? extends JSONObject>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicBoolean l = new AtomicBoolean(false);
        public final /* synthetic */ String n;

        public a(String str) {
            this.n = str;
            new AtomicBoolean(false);
        }

        public static void n(a aVar, BusinessResult businessResult) {
            i iVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1519220053")) {
                iSurgeon.surgeon$dispatch("-1519220053", new Object[]{aVar, businessResult});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "this$0");
            Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                Object data = businessResult.getData();
                iVar = new i(com.alibaba.arch.h.d, data instanceof JSONObject ? (JSONObject) data : null);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                Object data2 = businessResult.getData();
                GdmBaseException gdmBaseException = data2 instanceof AkException ? (AkException) data2 : null;
                String resultMsg = businessResult.getResultMsg();
                if (resultMsg == null) {
                    resultMsg = gdmBaseException != null ? gdmBaseException.getLocalizedMessage() : null;
                }
                com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                iVar = new i(com.alibaba.arch.h.a.a(resultMsg, gdmBaseException), (Object) null);
            } else {
                com.alibaba.arch.h hVar2 = com.alibaba.arch.h.d;
                iVar = new i(com.alibaba.arch.h.a.a("response null", (Throwable) null), (Object) null);
            }
            aVar.m(iVar);
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-81951678")) {
                iSurgeon.surgeon$dispatch("-81951678", new Object[]{this});
            } else if (this.l.compareAndSet(false, true)) {
                c.this.a.d(this.n, new com.aliexpress.w.library.page.bonus.source.a(this, 2));
            }
        }
    }

    public c(@NotNull AISkuRepoImpl aISkuRepoImpl) {
        kotlin.jvm.internal.i.f(aISkuRepoImpl, "repo");
        this.a = aISkuRepoImpl;
    }

    @NotNull
    public final LiveData<i<JSONObject>> a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1751189434")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1751189434", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "couponList");
        return new a(str);
    }
}
