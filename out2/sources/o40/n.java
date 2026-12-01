package o40;

import android.taobao.windvane.extra.uc.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Properties;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;
    public static boolean g;

    @NotNull
    public static final n a = new n();
    public static final boolean h = x40.c.a.i("searchFlowTrackV2", false);

    public static void h() {
        n nVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508694590")) {
            iSurgeon.surgeon$dispatch("508694590", new Object[]{nVar, null});
        } else {
            if (d) {
                return;
            }
            nVar.e("data_ready_error_init_default", null);
            d = true;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522830164")) {
            iSurgeon.surgeon$dispatch("-1522830164", new Object[]{this, Boolean.TRUE});
        } else {
            b = true;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190085687")) {
            iSurgeon.surgeon$dispatch("-1190085687", new Object[]{this});
        } else {
            e("vp_fragment_create", null);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687438584")) {
            iSurgeon.surgeon$dispatch("687438584", new Object[]{this});
        } else {
            e("home_fragment_resume", null);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635575420")) {
            iSurgeon.surgeon$dispatch("-635575420", new Object[]{this, IGlobalHouyiService.Constant.TYPE_AHE});
        } else {
            e(kotlin.jvm.internal.i.l(IGlobalHouyiService.Constant.TYPE_AHE, "init_searchbar_"), null);
        }
    }

    public final void e(@Nullable String str, @Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313334266")) {
            iSurgeon.surgeon$dispatch("1313334266", new Object[]{this, str, map});
            return;
        }
        String strL = kotlin.jvm.internal.i.l(str, "home_perf_search_");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1472471504")) {
            iSurgeon2.surgeon$dispatch("-1472471504", new Object[]{this, strL, InitSecurityBridge.BLANK_STRING, map});
        } else {
            ph.e.f("perf_search_monitor", new Object[]{((Object) strL) + " "});
            try {
                if (!b && h) {
                    Properties properties = new Properties();
                    x40.e eVar = x40.e.a;
                    properties.put("isHitPerfBeyondAB", String.valueOf(eVar.d0()));
                    properties.put("isEnablePainterStrategy", String.valueOf(eVar.a0()));
                    properties.put("isEnableDXAsyncRender", String.valueOf(eVar.V()));
                    properties.put("asyncRenderRatio", String.valueOf(e.a.b()));
                    properties.put("isEnableAsyncInflate", String.valueOf(eVar.k()));
                    properties.put("isAsyncInflateMainXmlHit", String.valueOf(eVar.M()));
                    properties.put("isAsyncInflateBottomBarHit", String.valueOf(eVar.L()));
                    properties.put("isAsyncInflateTabLayoutHit", String.valueOf(eVar.N()));
                    properties.put("launchType", eVar.O() ? "1" : "2");
                    properties.put("renderType", eVar.G());
                    if (map != null) {
                        properties.putAll(map);
                    }
                    properties.put("isFromSnapshot", eVar.k0() ? "true" : "false");
                    ke.i.d(strL, properties);
                }
            } catch (Throwable unused) {
            }
        }
        h hVar = h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) androidx.room.j.e(v.b(strC0, ": "), str, InitSecurityBridge.BLANK_STRING));
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(InitSecurityBridge.BLANK_STRING, str));
            }
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464876684")) {
            iSurgeon.surgeon$dispatch("1464876684", new Object[]{this});
        } else {
            if (f) {
                return;
            }
            e("cache_render_end", null);
            f = true;
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358539483")) {
            iSurgeon.surgeon$dispatch("-1358539483", new Object[]{this});
        } else {
            if (f) {
                return;
            }
            e("cache_render_start", null);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331745410")) {
            iSurgeon.surgeon$dispatch("331745410", new Object[]{this});
        } else {
            if (d) {
                return;
            }
            e("data_ready", null);
            d = true;
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876191399")) {
            iSurgeon.surgeon$dispatch("876191399", new Object[]{this});
        } else {
            if (g) {
                return;
            }
            e("net_render_end", null);
            g = true;
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149415296")) {
            iSurgeon.surgeon$dispatch("-149415296", new Object[]{this});
        } else {
            if (g) {
                return;
            }
            e("net_render_start", null);
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76819481")) {
            iSurgeon.surgeon$dispatch("76819481", new Object[]{this});
        } else {
            if (e) {
                return;
            }
            e("render_start", null);
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135382633")) {
            iSurgeon.surgeon$dispatch("135382633", new Object[]{this});
        } else {
            if (e) {
                return;
            }
            e("render_error", null);
            e = true;
        }
    }

    public final void n(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913202843")) {
            iSurgeon.surgeon$dispatch("-1913202843", new Object[]{this, map});
        } else {
            if (e) {
                return;
            }
            e("render_success", map);
            e = true;
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814067865")) {
            iSurgeon.surgeon$dispatch("1814067865", new Object[]{this});
        } else {
            e("main_activity_create", null);
        }
    }

    public final void p(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117373454")) {
            iSurgeon.surgeon$dispatch("2117373454", new Object[]{this, map});
        } else {
            if (c) {
                return;
            }
            e("template_not_ready", map);
            c = true;
        }
    }
}
