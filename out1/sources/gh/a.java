package gh;

import android.text.TextUtils;
import androidx.fragment.app.h0;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.config.timestamp.TimeStampEntity;
import fh.c;
import hh.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f13607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<String, String> f13608d = h0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ScheduledFuture f13609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RunnableC0127a f13610b = new RunnableC0127a();

    /* JADX INFO: renamed from: gh.a$a, reason: collision with other inner class name */
    public class RunnableC0127a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            if (c.E.f13359b == null) {
                e.m("storeTask.run()", "context", null);
                return;
            }
            Map<String, String> map = a.f13608d;
            ArrayList arrayList = new ArrayList(map.size());
            for (String str : map.keySet()) {
                arrayList.add(new TimeStampEntity(str, a.f13608d.get(str)));
            }
            c cVar = c.E;
            cVar.f13375r.b(TimeStampEntity.class);
            cVar.f13375r.k(arrayList);
        }
    }

    public a() {
        List<? extends b> listG;
        c cVar = c.E;
        if (cVar.f13359b == null || (listG = cVar.f13375r.g(TimeStampEntity.class, null, null, -1)) == null) {
            return;
        }
        for (int i10 = 0; i10 < listG.size(); i10++) {
            f13608d.put(((TimeStampEntity) listG.get(i10)).namespace, ((TimeStampEntity) listG.get(i10)).timestamp);
        }
    }

    public static String a(String str) {
        String str2 = f13608d.get(str);
        return TextUtils.isEmpty(str2) ? SplashScreen.track.spmD : str2;
    }

    public static synchronized a b() {
        try {
            if (f13607c == null) {
                f13607c = new a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13607c;
    }
}
