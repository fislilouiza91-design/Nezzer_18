package jn1;

import android.os.Bundle;
import com.ahe.android.hybridengine.animation.o0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kn1.c;
import kn1.d;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements kn1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // kn1.a
    public final void a(@NotNull c cVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893244832")) {
            iSurgeon.surgeon$dispatch("-1893244832", new Object[]{this, cVar});
            return;
        }
        d dVarC = cVar.c();
        i.e(dVarC, "chain.request()");
        if (i.a(dVarC.b().getPath(), "/app/pic_view.html")) {
            Bundle bundleA = dVarC.a();
            i.e(bundleA, "request.extras()");
            String string = bundleA.getString("images");
            if (string != null) {
                try {
                    bundleA.remove("images");
                    JSONArray array = JSON.parseArray(string);
                    obj = Result.constructor-impl(array != null ? o0.c(array) : null);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                String[] strArr = (String[]) (Result.isFailure-impl(obj) ? null : obj);
                if (strArr != null) {
                    bundleA.putStringArray("imgUrls", strArr);
                }
            }
        }
        cVar.b(dVarC);
    }
}
