package xa;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f72911a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f72912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f72913b;
    }

    static {
        HashMap map = new HashMap();
        f72911a = map;
        map.put(OrderSearchActivity.CLICK_CONTROL, new ArrayList());
    }

    public static void a(String str, String str2) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990905647")) {
            iSurgeon.surgeon$dispatch("990905647", new Object[]{str, str2});
            return;
        }
        if (av0.b.a() && (list = (List) f72911a.get(str)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a aVar = new a();
            aVar.f72912a = str2;
            aVar.f72913b = jCurrentTimeMillis;
            list.add(aVar);
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833214757")) {
            iSurgeon.surgeon$dispatch("1833214757", new Object[]{"ImageSearch"});
            return;
        }
        List list = (List) f72911a.get("ImageSearch");
        if (list == null) {
            return;
        }
        if (!av0.b.a()) {
            list.clear();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "303848101")) {
            iSurgeon2.surgeon$dispatch("303848101", new Object[]{"Finish"});
        } else {
            a(OrderSearchActivity.CLICK_CONTROL, "Finish");
        }
        for (int i12 = 1; i12 < list.size(); i12++) {
            a aVar = (a) list.get(i12);
            a aVar2 = (a) list.get(i12 - 1);
            if (aVar != null && aVar2 != null) {
                c(aVar.f72912a + " - " + aVar2.f72912a + " = " + (aVar.f72913b - aVar2.f72913b));
            }
        }
        if (list.size() >= 2) {
            a aVar3 = (a) list.get(0);
            a aVar4 = (a) androidx.appcompat.view.menu.a.a(1, list);
            if (aVar3 != null && aVar4 != null) {
                c("total = " + (aVar4.f72913b - aVar3.f72913b));
            }
        }
        list.clear();
    }

    public static void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235616419")) {
            iSurgeon.surgeon$dispatch("-235616419", new Object[]{"ImageSearch", str});
        } else {
            ph.e.j("SearchTimeTraceUtil", android.taobao.windvane.embed.a.c("ImageSearch = ", str));
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984198503")) {
            iSurgeon.surgeon$dispatch("1984198503", new Object[0]);
        } else {
            e(OrderSearchActivity.CLICK_CONTROL);
        }
    }

    public static void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661416817")) {
            iSurgeon.surgeon$dispatch("1661416817", new Object[]{str});
            return;
        }
        if (av0.b.a()) {
            HashMap map = f72911a;
            List arrayList = (List) map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(str, arrayList);
            }
            arrayList.clear();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "303848101")) {
                iSurgeon2.surgeon$dispatch("303848101", new Object[]{"Start"});
            } else {
                a(OrderSearchActivity.CLICK_CONTROL, "Start");
            }
        }
    }
}
