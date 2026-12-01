package ay;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase$handleP4PClick$1;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase$handleP4PClick$2;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase$handleTroiClick$1;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase$handleTroiClick$2;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.BusinessResult;
import ec.g;
import hc.f;
import java.util.HashMap;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.service.task.task.async.a a = new com.aliexpress.service.task.task.async.a();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lay/c$a;", "Lva0/a;", "Lkotlin/l;", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends va0.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g getExtraHeaders() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-353251091")) {
                return (g) iSurgeon.surgeon$dispatch("-353251091", new Object[]{this});
            }
            g gVarF = g.f(new String[]{"ali_did", Uri.encode(ne.a.c(com.aidc.immortal.a.a))});
            i.e(gVarF, "of(\"ali_did\", didEncode)");
            return gVarF;
        }

        public final Object parseResponse(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2055526735")) {
                iSurgeon.surgeon$dispatch("-2055526735", new Object[]{this, str});
            } else {
                i.f(str, "response");
            }
            return l.a;
        }
    }

    public static void a(String str, Properties properties, kv1.a aVar, String str2, kv1.l lVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935860093")) {
            iSurgeon.surgeon$dispatch("1935860093", new Object[]{str, properties, aVar, str2, lVar, businessResult});
            return;
        }
        i.f(aVar, "$onSuccess");
        i.f(lVar, "$onError");
        if (businessResult != null && businessResult.mResultCode == 0) {
            ke.i.d(str, properties);
            aVar.invoke();
            return;
        }
        String message = null;
        if (businessResult != null) {
            try {
                Exception exception = businessResult.getException();
                if (exception != null) {
                    message = exception.getMessage();
                }
            } catch (Exception unused) {
            }
        }
        if (message != null) {
            properties.put("error", message);
        }
        ke.i.d(str2, properties);
        lVar.invoke(message);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070458780")) {
            iSurgeon.surgeon$dispatch("1070458780", new Object[]{this});
        } else {
            this.a.b();
        }
    }

    public final void c(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185791926")) {
            iSurgeon.surgeon$dispatch("185791926", new Object[]{this, str, str2, str3});
            return;
        }
        i.f(str3, InitSecurityBridge.ARGS_UTDID);
        try {
            HashMap map = new HashMap();
            map.put("session_id", str);
            map.put("item_id", str2);
            map.put(InitSecurityBridge.ARGS_UTDID, str3);
            ke.i.g("Product_P4P_Exposure_Event", map);
        } catch (Exception unused) {
        }
    }

    public final void d(String str, String str2, String str3, final String str4, final String str5, final kv1.a<l> aVar, final kv1.l<? super String, l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615585478")) {
            iSurgeon.surgeon$dispatch("-615585478", new Object[]{this, str, str2, str3, str4, str5, aVar, lVar});
            return;
        }
        try {
            final Properties properties = new Properties();
            properties.put(DialogData.ActionBtn.ACTION_URL, str);
            properties.put("did", str2);
            ke.i.d(str3, properties);
            i.f(str, "clickUrl");
            a aVar2 = new a(null);
            if (t.t(str, "//", false)) {
                str = "https:".concat(str);
            }
            aVar2.setCustomUrl(str);
            fb0.a.a().executeTask(f.e(INoCaptchaComponent.SG_NC_SERVER_RETURN_ERROR).l(this.a).k(aVar2).j(true).g(new b61.b(str4, properties, aVar, str5, lVar) { // from class: ay.b
                public final /* synthetic */ String a;
                public final /* synthetic */ Properties b;
                public final /* synthetic */ Lambda c;
                public final /* synthetic */ String d;
                public final /* synthetic */ Lambda e;

                {
                    this.c = (Lambda) aVar;
                    this.d = str5;
                    this.e = (Lambda) lVar;
                }

                public final void onBusinessResult(BusinessResult businessResult) {
                    c.a(this.a, this.b, this.c, this.d, this.e, businessResult);
                }
            }).f());
        } catch (Exception e) {
            lVar.invoke(e.getMessage());
        }
    }

    public final void e(@NotNull String str, @NotNull String str2, @NotNull P4PUseCase$handleP4PClick$1 p4PUseCase$handleP4PClick$1, @NotNull P4PUseCase$handleP4PClick$2 p4PUseCase$handleP4PClick$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422408144")) {
            iSurgeon.surgeon$dispatch("1422408144", new Object[]{this, str, str2, p4PUseCase$handleP4PClick$1, p4PUseCase$handleP4PClick$2});
            return;
        }
        i.f(str, "clickUrl");
        i.f(str2, "did");
        i.f(p4PUseCase$handleP4PClick$1, "onSuccess");
        i.f(p4PUseCase$handleP4PClick$2, "onError");
        d(str, str2, "p4pClick", "p4pClickSuccess", "p4pClickFail", p4PUseCase$handleP4PClick$1, p4PUseCase$handleP4PClick$2);
    }

    public final void f(@NotNull String str, @NotNull String str2, @NotNull P4PUseCase$handleTroiClick$1 p4PUseCase$handleTroiClick$1, @NotNull P4PUseCase$handleTroiClick$2 p4PUseCase$handleTroiClick$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093317008")) {
            iSurgeon.surgeon$dispatch("-2093317008", new Object[]{this, str, str2, p4PUseCase$handleTroiClick$1, p4PUseCase$handleTroiClick$2});
            return;
        }
        i.f(str, "clickUrl");
        i.f(str2, "did");
        i.f(p4PUseCase$handleTroiClick$1, "onSuccess");
        i.f(p4PUseCase$handleTroiClick$2, "onError");
        d(str, str2, "troiClick", "troiClickSuccess", "troiClickFail", p4PUseCase$handleTroiClick$1, p4PUseCase$handleTroiClick$2);
    }
}
