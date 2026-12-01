package y80;

import a90.g;
import b90.f;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.repo.o;
import d80.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final jt.a a(@NotNull i iVar, @NotNull o oVar, @NotNull e eVar) {
        List listG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021133447")) {
            return (jt.a) iSurgeon.surgeon$dispatch("2021133447", new Object[]{this, iVar, oVar, eVar});
        }
        ArrayList arrayList = new ArrayList();
        jt.a aVar = new jt.a(EmptyList.INSTANCE, arrayList, new ArrayList(), null);
        if (kotlin.jvm.internal.i.a(iVar.d(), "pdp")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "296949943")) {
                listG = (List) iSurgeon2.surgeon$dispatch("296949943", new Object[]{this, iVar, oVar, eVar});
            } else {
                listG = iVar.g() ? r.g(new z80.a[]{new b90.e(eVar.s(), eVar.k()), new f(eVar.n(), 3, eVar.i(), eVar.f(), eVar.g(), eVar.p()), new b90.a(oVar, eVar.a(), eVar.d(), eVar.c()), new b90.b(eVar.l()), new b90.d(eVar.r(), eVar.j(), eVar.h(), eVar.q(), eVar.m(), eVar.e(), eVar.o(), eVar.b(), eVar.o())}) : r.g(new z80.a[]{new b90.e(eVar.s(), eVar.k()), new b90.a(oVar, eVar.a(), eVar.d(), eVar.c()), new b90.c(), new f(eVar.n(), 4, eVar.i(), eVar.f(), eVar.g(), eVar.p()), new b90.d(eVar.r(), eVar.j(), eVar.h(), eVar.q(), eVar.m(), eVar.e(), eVar.o(), eVar.b(), eVar.o())});
            }
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "347338803")) {
                listG = (List) iSurgeon3.surgeon$dispatch("347338803", new Object[]{this, iVar, oVar, eVar});
            } else {
                listG = iVar.g() ? r.g(new z80.a[]{new a90.i(5, eVar.r(), eVar.j(), eVar.h(), eVar.q(), eVar.m(), eVar.e(), eVar.o(), eVar.b(), eVar.o(), eVar.s(), eVar.k()), new a90.a(oVar, eVar.a(), eVar.d(), eVar.c()), new a90.b(eVar.l(), eVar.n(), eVar.i(), eVar.f(), eVar.g(), eVar.p())}) : r.g(new z80.a[]{new a90.i(100, eVar.r(), eVar.j(), eVar.h(), eVar.q(), eVar.m(), eVar.e(), eVar.o(), eVar.b(), eVar.o(), eVar.s(), eVar.k()), new a90.a(oVar, eVar.a(), eVar.d(), eVar.c()), new g(eVar.n(), eVar.i(), eVar.f(), eVar.g(), eVar.p())});
            }
        }
        JSONObject jSONObjectB = iVar.b();
        if (jSONObjectB == null) {
            jSONObjectB = new JSONObject();
        }
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            try {
                ((z80.a) it.next()).a(jSONObjectB, iVar, aVar);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (arrayList.size() > 1) {
            v.x(arrayList, new a());
        }
        return aVar;
    }
}
