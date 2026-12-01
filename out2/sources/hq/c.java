package hq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.h;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String g;

    @NotNull
    public final com.aliexpress.adc.manifest.provider.c.a.C0020a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull String str, @NotNull CopyOnWriteArrayList copyOnWriteArrayList, @NotNull CopyOnWriteArrayList copyOnWriteArrayList2, @NotNull h hVar, @NotNull com.aliexpress.adc.manifest.provider.c.a.C0020a c0020a) {
        super(str, "adc-upr", hVar, copyOnWriteArrayList, copyOnWriteArrayList2);
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        i.f(copyOnWriteArrayList, "errorTaskList");
        i.f(copyOnWriteArrayList2, "pendingTaskList");
        i.f(hVar, "resourceCache");
        this.g = str;
        this.h = c0020a;
    }

    @Override // hq.a
    public final void e() {
        Object obj;
        String str = this.g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114144484")) {
            iSurgeon.surgeon$dispatch("-114144484", new Object[]{this});
            return;
        }
        try {
            com.aliexpress.adc.utils.d.w("[JsServiceUrlTask]: start download " + str);
            boolean zF = f(str);
            com.aliexpress.adc.manifest.provider.c.a.C0020a c0020a = this.h;
            if (zF) {
                byte[] bArrG = g(str);
                String str2 = bArrG != null ? new String(bArrG, kotlin.text.d.b) : null;
                if (str2 == null || !fq.d.b(str2)) {
                    com.aliexpress.adc.utils.d.w("[JsServiceUrlTask]: js cache not valid");
                    c(str);
                    d();
                } else {
                    c0020a.a(str2);
                    com.aliexpress.adc.utils.d.w("[JsServiceUrlTask]: js service has already download");
                }
            } else {
                String strH = or.c.h(6, str, null);
                if (strH == null || !b(strH)) {
                    com.aliexpress.adc.utils.d.w("[JsServiceUrlTask]: downLoadFail: " + str);
                    d();
                } else {
                    com.aliexpress.adc.utils.d.w("[JsServiceUrlTask]: download success " + str);
                    c0020a.a(strH);
                    h(str, strH);
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("UPRManager", String.valueOf(th2), new Object[0]);
        }
    }
}
