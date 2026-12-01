package te;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import com.taobao.accs.utl.BaseMonitor;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile g f69128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile h f69129c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f69130a;

    public static g h(Context context) throws NullPointerException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1611378866") ? (g) iSurgeon.surgeon$dispatch("-1611378866", new Object[]{context}) : i(context, null, null);
    }

    public static g i(Context context, com.aliexpress.framework.init.image.a aVar, OkHttpClient3Factory okHttpClient3Factory) throws NullPointerException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189564964")) {
            return (g) iSurgeon.surgeon$dispatch("189564964", new Object[]{context, aVar, okHttpClient3Factory});
        }
        if (context == null) {
            throw new NullPointerException("Context can't be null!");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1018691791")) {
            iSurgeon2.surgeon$dispatch("-1018691791", new Object[]{context, aVar, okHttpClient3Factory});
        } else if (f69128b == null) {
            synchronized (g.class) {
                try {
                    if (f69128b == null) {
                        com.alibaba.aliexpress.painter.util.c.h(context);
                        g gVar = new g();
                        gVar.f69130a = context;
                        f69129c = h.j(context, aVar, okHttpClient3Factory);
                        f69128b = gVar;
                        f69129c.d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f69128b;
    }

    public static int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1934881665") ? ((Integer) iSurgeon.surgeon$dispatch("-1934881665", new Object[0])).intValue() : h.n();
    }

    public static int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2077693718") ? ((Integer) iSurgeon.surgeon$dispatch("-2077693718", new Object[0])).intValue() : h.o();
    }

    public static g n() throws IllegalArgumentException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206853573")) {
            return (g) iSurgeon.surgeon$dispatch("-1206853573", new Object[0]);
        }
        if (f69128b == null && f69129c != null) {
            throw new IllegalArgumentException("Please call get() first");
        }
        if (f69129c.m() == null) {
            Process.killProcess(Process.myPid());
        }
        if (f69129c.q() != null) {
            return f69128b;
        }
        throw new IllegalArgumentException("Please call get() first,sInstance.imageLoaderEngineFactory is null");
    }

    public final void A(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2010477577")) {
            iSurgeon.surgeon$dispatch("2010477577", new Object[]{this, context});
            return;
        }
        try {
            f69129c.G(context);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void B(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779314690")) {
            iSurgeon.surgeon$dispatch("-779314690", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            f69129c.H(z12);
        }
    }

    public final void C(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513527595")) {
            iSurgeon.surgeon$dispatch("-1513527595", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            f69129c.I(z12);
        }
    }

    public final void D(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229300514")) {
            iSurgeon.surgeon$dispatch("-229300514", new Object[]{this, Integer.valueOf(i12)});
        } else {
            f69129c.J(i12);
        }
    }

    public final void E(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385010824")) {
            iSurgeon.surgeon$dispatch("-1385010824", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            f69129c.K(z12);
        }
    }

    public final void F(ef.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723369313")) {
            iSurgeon.surgeon$dispatch("723369313", new Object[]{this, aVar});
        } else {
            f69129c.L(aVar);
        }
    }

    @Deprecated
    public final void G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038180096")) {
            iSurgeon.surgeon$dispatch("-1038180096", new Object[]{this, Bitmap.Config.RGB_565});
        } else {
            f69129c.M();
        }
    }

    public final g H(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568226364")) {
            return (g) iSurgeon.surgeon$dispatch("568226364", new Object[]{this, Boolean.valueOf(z12)});
        }
        f69129c.N(z12);
        return this;
    }

    public final void I(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666606443")) {
            iSurgeon.surgeon$dispatch("-666606443", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            f69129c.O(z12);
        }
    }

    public final void a(qe.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102505759")) {
            iSurgeon.surgeon$dispatch("-1102505759", new Object[]{this, eVar});
            return;
        }
        try {
            f69129c.b(eVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676507962")) {
            iSurgeon.surgeon$dispatch("676507962", new Object[]{this, context});
            return;
        }
        try {
            f69129c.c(context);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void c(ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2119035691")) {
            iSurgeon.surgeon$dispatch("2119035691", new Object[]{this, imageView});
            return;
        }
        try {
            f69129c.e(imageView);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952854488")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1952854488", new Object[]{this})).booleanValue();
        }
        try {
            return f69129c.f();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    public final String e(String str, int i12, int i13, com.alibaba.aliexpress.painter.util.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865491345")) {
            return (String) iSurgeon.surgeon$dispatch("-1865491345", new Object[]{this, str, Integer.valueOf(i12), Integer.valueOf(i13), fVar});
        }
        try {
            return f69129c.g(str, i12, i13, fVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return str;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564007270")) {
            iSurgeon.surgeon$dispatch("1564007270", new Object[]{this});
        } else {
            f69129c.h();
        }
    }

    public final boolean g(File file, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145903667")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-145903667", new Object[]{this, str, file})).booleanValue();
        }
        try {
            return f69129c.i(file, str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    public final double j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1759685271") ? ((Double) iSurgeon.surgeon$dispatch("-1759685271", new Object[]{this})).doubleValue() : f69129c.k();
    }

    public final a k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641597993")) {
            return (a) iSurgeon.surgeon$dispatch("-1641597993", new Object[]{this});
        }
        if (f69129c != null) {
            return f69129c.l();
        }
        return null;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-708416873") ? ((Integer) iSurgeon.surgeon$dispatch("-708416873", new Object[]{this})).intValue() : f69129c.s();
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-549756137") ? ((Boolean) iSurgeon.surgeon$dispatch("-549756137", new Object[]{this})).booleanValue() : f69129c.u();
    }

    public final void q(Object obj, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388506852")) {
            iSurgeon.surgeon$dispatch("-388506852", new Object[]{this, obj, requestParams});
            return;
        }
        try {
            if (ImageRateUtil.b(ImageRateUtil.Rate.RATE_100) && requestParams != null && !TextUtils.isEmpty(requestParams.L())) {
                HashMap map = new HashMap();
                map.put("source_url", requestParams.L());
                map.put("page", TextUtils.isEmpty(requestParams.j0()) ? "null" : requestParams.j0());
                r("LOAD_SOURCE_IMAGE_URL", map);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            f69129c.w(obj, requestParams);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public final void r(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104249503")) {
            iSurgeon.surgeon$dispatch("-2104249503", new Object[]{this, str, map});
            return;
        }
        try {
            f69129c.x(str, map);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void s(@NonNull HashMap map, @NonNull HashMap map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059325134")) {
            iSurgeon.surgeon$dispatch("2059325134", new Object[]{this, "painter", BaseMonitor.COUNT_POINT_DNS, map, map2});
            return;
        }
        try {
            f69129c.y(map, map2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529335480")) {
            iSurgeon.surgeon$dispatch("-529335480", new Object[]{this});
            return;
        }
        try {
            f69129c.z();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Deprecated
    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288810904")) {
            iSurgeon.surgeon$dispatch("-1288810904", new Object[]{this});
            return;
        }
        try {
            f69129c.A();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void v(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383631968")) {
            iSurgeon.surgeon$dispatch("383631968", new Object[]{this, context});
            return;
        }
        try {
            f69129c.B(context);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void w(Context context, @NonNull @Size(min = 1) List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566674644")) {
            iSurgeon.surgeon$dispatch("1566674644", new Object[]{this, list, context});
            return;
        }
        try {
            f69129c.C(context, list);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void x(qe.e eVar, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1523596734")) {
            iSurgeon.surgeon$dispatch("1523596734", new Object[]{this, eVar, requestParams});
            return;
        }
        try {
            f69129c.D(eVar, requestParams);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305320902")) {
            iSurgeon.surgeon$dispatch("1305320902", new Object[]{this});
        } else {
            f69129c.E();
        }
    }

    @Deprecated
    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349354143")) {
            iSurgeon.surgeon$dispatch("349354143", new Object[]{this});
            return;
        }
        try {
            f69129c.F();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
