package s71;

import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.credentials.e;
import com.aliexpress.service.utils.l;
import com.aliexpress.turtle.perf.pojo.ActivityOnceTime;
import com.aliexpress.turtle.perf.pojo.ApplicationOnceTime;
import com.aliexpress.turtle.perf.pojo.OnceTime;
import com.aliexpress.turtle.perf.pojo.ProcessOnceTime;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import dh0.v;
import java.util.HashMap;
import java.util.LinkedHashMap;
import q71.f;
import q71.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final LinkedHashMap h;
    public static volatile a i;
    public String a;
    public boolean b;
    public String c;
    public boolean d;
    public int e;
    public float f;
    public boolean g;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        h = linkedHashMap;
        linkedHashMap.put("processStartTime", new ProcessOnceTime("processStartTime"));
        linkedHashMap.put("applicationInitTime", new ApplicationOnceTime("applicationInitTime"));
        linkedHashMap.put("applicationAttachContextStartTime", new ApplicationOnceTime("applicationAttachContextStartTime"));
        linkedHashMap.put("applicationAttachContextEndTime", new ApplicationOnceTime("applicationAttachContextEndTime"));
        linkedHashMap.put("applicationOnCreateStartTime", new ApplicationOnceTime("applicationOnCreateStartTime"));
        linkedHashMap.put("applicationOnCreateEndTime", new ApplicationOnceTime("applicationOnCreateEndTime"));
        linkedHashMap.put("activityInitTime", new ActivityOnceTime("activityInitTime"));
        linkedHashMap.put("activityOnCreateStartTime", new ActivityOnceTime("activityOnCreateStartTime"));
        linkedHashMap.put("activityOnCreateTime", new ActivityOnceTime("activityOnCreateTime"));
        linkedHashMap.put("activityOnCreateEndTime", new ActivityOnceTime("activityOnCreateEndTime"));
        linkedHashMap.put("activityOnStartStartTime", new ActivityOnceTime("activityOnStartStartTime"));
        linkedHashMap.put("activityOnStartTime", new ActivityOnceTime("activityOnStartTime"));
        linkedHashMap.put("activityOnStartEndTime", new ActivityOnceTime("activityOnStartEndTime"));
        linkedHashMap.put("activityOnResumeStartTime", new ActivityOnceTime("activityOnResumeStartTime"));
        linkedHashMap.put("activityOnResumeTime", new ActivityOnceTime("activityOnResumeTime"));
        linkedHashMap.put("activityOnDrawTime", new ActivityOnceTime("activityOnDrawTime"));
        linkedHashMap.put("activityOnResumeEndTime", new ActivityOnceTime("activityOnResumeEndTime"));
        linkedHashMap.put("activityOnVisibleTime", new ActivityOnceTime("activityOnVisibleTime"));
        linkedHashMap.put("activityOnInteractiveTime", new ActivityOnceTime("activityOnInteractiveTime"));
        a aVar = new a();
        aVar.a = "";
        aVar.b = false;
        new Handler(Looper.getMainLooper());
        aVar.g = false;
        f.f().getClass();
        aVar.e = v.a();
        f.f().getClass();
        aVar.f = v.b();
        i = aVar;
    }

    public static String a() {
        Application application = g.a().a;
        return application != null ? application.getClass().getName() : "";
    }

    public static long c(String str, String str2) {
        OnceTime onceTime = !TextUtils.isEmpty(str) ? (OnceTime) h.get(str) : null;
        OnceTime onceTime2 = TextUtils.isEmpty(str2) ? null : (OnceTime) h.get(str2);
        if (onceTime2 == null || onceTime == null) {
            return -1L;
        }
        return onceTime2.getTime() - onceTime.getTime();
    }

    public final HashMap<String, String> b() {
        HashMap<String, String> map = new HashMap<>();
        map.put(HianalyticsBaseData.SDK_VERSION, Build.VERSION.SDK_INT + "");
        map.put("activity", this.a);
        map.put("targetPage", this.a);
        map.put("isFirstLaunch", this.d + "");
        map.put("launchType", this.c);
        map.put("deviceLevel", this.e + "");
        map.put("deviceScore", this.f + "");
        map.put("statType", t71.a.d() ? "hookStat" : "normalStat");
        return map;
    }

    public final void d(String str) {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.b) {
                    this.b = true;
                    this.a = str;
                    l.e("GlobalLperfStats", "setLaunchActivity activity:".concat(str), new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(long j) {
        l.e("GlobalLperfStats", e.b(j, "setProcessStartTime time:"), new Object[0]);
        f(j, "Process", "processStartTime");
    }

    public final void f(long j, String str, String str2) {
        OnceTime onceTime;
        if (TextUtils.isEmpty(str2) || (onceTime = (OnceTime) h.get(str2)) == null || onceTime.isHasSet()) {
            return;
        }
        synchronized (this) {
            try {
                if (!onceTime.isHasSet()) {
                    onceTime.setHasSet(true);
                    onceTime.setTime(j);
                    onceTime.setComponentName(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
