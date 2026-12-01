package xa;

import com.alibaba.aliexpress.android.search.recommend.RcmdController;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.ae_dai_wrapper.service.UserTrackActionType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Object obj, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145776033")) {
            iSurgeon.surgeon$dispatch("1145776033", new Object[]{"Page_Home", str, obj, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null || !d()) {
            return;
        }
        ph.e.j("JarvisUtil", "commitEnter success scene = Page_Home");
        bVarA.trackUserAction(new du.f.a().i("Page_Home").d(str).c(strArr).e(obj).j(UserTrackActionType.COMMIT_ENTER).a());
        ph.e.j("JarvisUtil", "Page_Home");
    }

    public static void b(String str, RcmdController rcmdController, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331748608")) {
            iSurgeon.surgeon$dispatch("-1331748608", new Object[]{"Page_Home", str, rcmdController, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null || !d()) {
            return;
        }
        bVarA.trackUserAction(new du.f.a().i("Page_Home").d(str).c(strArr).e(rcmdController).j(UserTrackActionType.COMMIT_LEAVE).a());
        ph.e.j("JarvisUtil", "commitLeave");
    }

    public static void c(String str, String str2, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1410928768")) {
            iSurgeon.surgeon$dispatch("1410928768", new Object[]{"Page_Home", str, str2, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null || !d()) {
            return;
        }
        bVarA.trackUserAction(new du.f.a().i("Page_Home").b(str).d(str2).c(strArr).j(UserTrackActionType.COMMIT_NEW_TAP).a());
        ph.e.j("JarvisUtil", "commitNewTap");
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861919889")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("861919889", new Object[0])).booleanValue();
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null) {
            return false;
        }
        return bVarA.isBXEnable();
    }

    public static void e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811976565")) {
            iSurgeon.surgeon$dispatch("811976565", new Object[]{"Page_Home", "Product_Scroll_Event", 0, Integer.valueOf(i10)});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null || !d()) {
            return;
        }
        bVarA.trackUserAction(new du.f.a().i("Page_Home").b("Product_Scroll_Event").f().j(UserTrackActionType.SCROLL_END).g(i10).a());
        ph.e.j("JarvisUtil", "scrollEnd");
    }

    public static void f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170433038")) {
            iSurgeon.surgeon$dispatch("170433038", new Object[]{"Page_Home", "Product_Scroll_Event", 0, Integer.valueOf(i10)});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null || !d()) {
            return;
        }
        bVarA.trackUserAction(new du.f.a().i("Page_Home").b("Product_Scroll_Event").f().j(UserTrackActionType.SCROLL_START).g(i10).a());
        ph.e.j("JarvisUtil", "scrollStart");
    }

    public static void g(String str, String str2, String str3, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-216553990")) {
            iSurgeon.surgeon$dispatch("-216553990", new Object[]{str, str2, str3, null, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null || !d()) {
            return;
        }
        bVarA.trackUserAction(new du.f.a().i(str).b(str2).d(str3).h().c(strArr).j(UserTrackActionType.APPEAR).a());
        ph.e.j("JarvisUtil", "trackAppear");
    }

    public static void h(String str, String str2, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444733426")) {
            iSurgeon.surgeon$dispatch("-444733426", new Object[]{"Page_Home", str, str2, null, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA == null || !d()) {
            return;
        }
        bVarA.trackUserAction(new du.f.a().i("Page_Home").b(str).d(str2).h().c(strArr).j(UserTrackActionType.DISAPPEAR).a());
        ph.e.j("JarvisUtil", "trackDisAppear");
    }
}
