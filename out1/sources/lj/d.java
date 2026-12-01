package lj;

import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.share.ui.ShareDialogFragmentV3;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAEVerifyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEVerifyHelper.kt\ncom/alibaba/global/aeverify/AEVerifyHelper$initPerhaps$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,153:1\n215#2,2:154\n*S KotlinDebug\n*F\n+ 1 AEVerifyHelper.kt\ncom/alibaba/global/aeverify/AEVerifyHelper$initPerhaps$1\n*L\n47#1:154,2\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(com.alibaba.global.verifysdk.base.d.a aVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310713864")) {
            iSurgeon.surgeon$dispatch("-1310713864", new Object[]{aVar, businessResult});
            return;
        }
        if (businessResult != null && businessResult.isSuccessful() && (businessResult.getData() instanceof JSONObject)) {
            Object data = businessResult.getData();
            i.d(data, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            aVar.b((JSONObject) data);
        } else {
            if (!(businessResult.getData() instanceof Exception)) {
                aVar.a(new Exception("unknown error"));
                return;
            }
            Object data2 = businessResult.getData();
            i.d(data2, "null cannot be cast to non-null type java.lang.Exception{ kotlin.TypeAliasesKt.Exception }");
            aVar.a((Exception) data2);
        }
    }

    public final void b(@NotNull String str, @Nullable Map map, @NotNull final com.alibaba.global.verifysdk.base.d.a aVar) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407076028")) {
            iSurgeon.surgeon$dispatch("-407076028", new Object[]{this, str, "1.0", map, aVar});
            return;
        }
        hc.f fVarD = hc.f.d();
        c cVar = new c(str, str, "1.0", "POST");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                cVar.putRequest((String) entry.getKey(), (String) entry.getValue());
            }
        }
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        if (aEApp != null) {
            cVar.putRequest("umidToken", h.f(aEApp));
        }
        fVarD.k(cVar).h(new b61.b() { // from class: lj.b
            public final void onBusinessResult(BusinessResult businessResult) {
                switch (i10) {
                    case 0:
                        d.a((com.alibaba.global.verifysdk.base.d.a) aVar, businessResult);
                        break;
                    default:
                        ShareDialogFragmentV3.H2((ShareDialogFragmentV3) aVar, businessResult);
                        break;
                }
            }
        }, true).f().u();
    }
}
