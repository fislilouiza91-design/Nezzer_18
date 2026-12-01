package aa0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p implements qr0.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final p a = new p();

    public final void a(@Nullable Application application, @Nullable HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293667387")) {
            iSurgeon.surgeon$dispatch("293667387", new Object[]{this, application, map});
            return;
        }
        if (!dh0.p.h()) {
            try {
                boolean z = com.aliexpress.module.navigation.c.a;
            } catch (Exception unused) {
            }
        }
        Nav.s(new u90.i());
        Nav.r(new u90.f(application));
        Nav.n(new u90.h());
        Nav.n(new u90.j());
        Nav.n(new u90.l());
        Nav.n(new u90.a());
        Nav.q(new s90.a());
        Nav.t(new s90.i());
        com.aliexpress.module.navigation.t.h().a();
        com.aliexpress.module.navigation.t.h().b("^/(s/|)item/[0-9]+\\.html$");
        com.aliexpress.module.navigation.t.h().b("^/(s/|)s/aidetail/[0-9]+\\.html$");
        if (application != null) {
            com.alibaba.aliexpress.featuremanager.p pVarA = com.alibaba.aliexpress.featuremanager.p.n.a(application);
            String string = application.getString(2131887874);
            kotlin.jvm.internal.i.e(string, "getString(...)");
            com.alibaba.aliexpress.featuremanager.f fVar = new com.alibaba.aliexpress.featuremanager.f("spain", string);
            LinkedHashMap linkedHashMap = pVarA.g;
            linkedHashMap.put("spain", fVar);
            String string2 = application.getString(2131887871);
            kotlin.jvm.internal.i.e(string2, "getString(...)");
            linkedHashMap.put("korea", new com.alibaba.aliexpress.featuremanager.f("korea", string2));
            String string3 = application.getString(2131887872);
            kotlin.jvm.internal.i.e(string3, "getString(...)");
            linkedHashMap.put("middleeast", new com.alibaba.aliexpress.featuremanager.f("middleeast", string3));
        }
    }
}
