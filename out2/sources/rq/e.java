package rq;

import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.prerender.f;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.prefetch.html.j;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.placeorder.types.DialogData;
import dr.g;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHomeTabSceneHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeTabSceneHelper.kt\ncom/aliexpress/adc/module/biz/HomeTabSceneHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1855#2,2:113\n*S KotlinDebug\n*F\n+ 1 HomeTabSceneHelper.kt\ncom/aliexpress/adc/module/biz/HomeTabSceneHelper\n*L\n51#1:113,2\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<a> a = r.g(new a[]{new c(), new b()});

    public interface a {
        void a(@NotNull g gVar);

        boolean b(@NotNull g gVar);
    }

    public static final class b implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void c(b bVar, g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2041491479")) {
                iSurgeon.surgeon$dispatch("2041491479", new Object[]{bVar, gVar});
                return;
            }
            i.f(bVar, "this$0");
            i.f(gVar, "$url");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-813803086")) {
                iSurgeon2.surgeon$dispatch("-813803086", new Object[]{bVar, gVar});
                return;
            }
            cr.e eVarC = ir.c.a().c();
            if (eVarC != null) {
                eVarC.c(3600L, gVar.f());
            }
        }

        @Override // rq.e.a
        public final void a(@NotNull g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-484361259")) {
                iSurgeon.surgeon$dispatch("-484361259", new Object[]{this, gVar});
            } else {
                i.f(gVar, DialogData.ActionBtn.ACTION_URL);
                TaskUtil.n("HomeTabSceneManager", new z0(this, gVar, 3), 1000L);
            }
        }

        @Override // rq.e.a
        public final boolean b(@NotNull g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "100005091")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("100005091", new Object[]{this, gVar})).booleanValue();
            }
            i.f(gVar, DialogData.ActionBtn.ACTION_URL);
            return AdcConfigManager.a.e("enable_tab_preload", true) && er.a.a.s(gVar.f());
        }
    }

    public static final class c implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // rq.e.a
        public final void a(@NotNull g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1752579664")) {
                iSurgeon.surgeon$dispatch("-1752579664", new Object[]{this, gVar});
            } else {
                i.f(gVar, DialogData.ActionBtn.ACTION_URL);
                f.a.f(gVar.f());
            }
        }

        @Override // rq.e.a
        public final boolean b(@NotNull g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-560059800")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-560059800", new Object[]{this, gVar})).booleanValue();
            }
            i.f(gVar, DialogData.ActionBtn.ACTION_URL);
            return f.a.c(gVar.a());
        }
    }

    public static void a(String str, e eVar, String str2) {
        g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930474664")) {
            iSurgeon.surgeon$dispatch("1930474664", new Object[]{str, eVar, str2});
            return;
        }
        i.f(eVar, "this$0");
        pp.d.a.f();
        Uri uri = Uri.parse(str);
        i.e(uri, "uri");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1629676573")) {
            gVarB = (g) iSurgeon2.surgeon$dispatch("-1629676573", new Object[]{eVar, uri, str2});
        } else {
            if (TextUtils.isEmpty(str2)) {
                str2 = "tabBar";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sceneType", str2);
            gVarB = dr.a.a.b(uri, jSONObject);
        }
        for (a aVar : eVar.a) {
            if (aVar.b(gVarB)) {
                aVar.a(gVarB);
                return;
            }
        }
        j.a.k(gVarB.e());
    }

    public final void b(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287205691")) {
            iSurgeon.surgeon$dispatch("-287205691", new Object[]{this, str, bool, str2});
        } else {
            if (str == null || TextUtils.isEmpty(str) || bool.equals(Boolean.TRUE) || !er.a.q(x.b(str))) {
                return;
            }
            TaskUtil.h(new com.google.firebase.concurrent.g(1, str, this, str2), "homeTab_init");
        }
    }
}
