package s50;

import android.os.Handler;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.e;
import com.aliexpress.service.task.task.BusinessResult;
import hc.f;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import ok0.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a = new Handler();
    public boolean b;
    public boolean c;

    public static void a(a aVar, t50.a aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191780323")) {
            iSurgeon.surgeon$dispatch("-1191780323", new Object[]{aVar, aVar2});
            return;
        }
        i.f(aVar, "this$0");
        aVar.b = true;
        if (aVar.c) {
            return;
        }
        aVar2.onBusinessResult(new BusinessResult(1));
    }

    public static void b(a aVar, t50.a aVar2, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328454717")) {
            iSurgeon.surgeon$dispatch("1328454717", new Object[]{aVar, aVar2, businessResult});
            return;
        }
        i.f(aVar, "this$0");
        aVar.c = true;
        if (!aVar.b) {
            aVar.a.removeCallbacksAndMessages(null);
            aVar2.onBusinessResult(businessResult);
        }
        ke.i.s((LinkedHashMap) null, businessResult);
    }

    public final void c(@NotNull String str, @NotNull t50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197933456")) {
            iSurgeon.surgeon$dispatch("1197933456", new Object[]{this, str, 5000L, aVar});
            return;
        }
        i.f(str, "couponMetaList");
        c cVar = new c(str);
        this.b = false;
        this.c = false;
        b bVar = new b(this, aVar, 1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1081553846")) {
            iSurgeon2.surgeon$dispatch("-1081553846", new Object[]{this, cVar, bVar});
        } else {
            f.d().k(cVar).j(true).h(bVar, true).f().u();
        }
        Handler handler = this.a;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new e(this, aVar, 1), 5000L);
    }

    public final void d(@Nullable String str, @NotNull t50.c cVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202022365")) {
            iSurgeon.surgeon$dispatch("-202022365", new Object[]{this, str, cVar});
            return;
        }
        try {
            obj = Result.constructor-impl(JSON.toJSONString(q.b(JSON.parseObject(str))));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        f.d().k(new r50.a(str2)).j(true).h(cVar, true).f().u();
    }
}
