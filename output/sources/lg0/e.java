package lg0;

import android.app.Application;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.u;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile e f60738c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f60739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f60740b;

    public e() {
        ArrayList arrayList = new ArrayList();
        this.f60739a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f60740b = arrayList2;
        arrayList.add("com.alibaba.aliexpresshd");
        arrayList2.add("com.alibaba.aliexpresshd:wml\\d+");
    }

    public static e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949762680")) {
            return (e) iSurgeon.surgeon$dispatch("-1949762680", new Object[0]);
        }
        if (f60738c == null) {
            synchronized (e.class) {
                try {
                    if (f60738c == null) {
                        f60738c = new e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f60738c;
    }

    public final boolean b(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "590737714")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("590737714", new Object[]{this, application})).booleanValue();
        }
        if (!u.a(application)) {
            String strC = u.c(application);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-48350625")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("-48350625", new Object[]{this, strC})).booleanValue();
            }
            if (TextUtils.isEmpty(strC)) {
                return false;
            }
            int i12 = 0;
            while (true) {
                ArrayList arrayList = this.f60739a;
                if (i12 >= arrayList.size()) {
                    int i13 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.f60740b;
                        if (i13 >= arrayList2.size()) {
                            return false;
                        }
                        try {
                            if (Pattern.compile((String) arrayList2.get(i13)).matcher(strC).find()) {
                                return true;
                            }
                            i13++;
                        } catch (Throwable unused) {
                        }
                    }
                } else if (!strC.equals((String) arrayList.get(i12))) {
                    i12++;
                }
            }
        }
        return true;
    }
}
