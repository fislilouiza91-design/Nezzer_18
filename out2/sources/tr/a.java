package tr;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final HandlerThread b;

    @Nullable
    public static Handler c;

    @NotNull
    public static final ConcurrentHashMap<String, Long> d;

    @NotNull
    public static final ArrayList<Long> e;

    static {
        HandlerThread handlerThread = new HandlerThread("AdcImageCost");
        b = handlerThread;
        try {
            handlerThread.start();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        d = new ConcurrentHashMap<>();
        e = new ArrayList<>();
    }

    public final long a() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-497036333")) {
            return ((Long) iSurgeon.surgeon$dispatch("-497036333", new Object[]{this})).longValue();
        }
        ArrayList<Long> arrayList = e;
        i.f(arrayList, "<this>");
        Iterator<T> it = arrayList.iterator();
        double dLongValue = 0.0d;
        while (it.hasNext()) {
            dLongValue += ((Number) it.next()).longValue();
            i++;
            if (i < 0) {
                r.k();
                throw null;
            }
        }
        long j = (long) (i == 0 ? Double.NaN : dLongValue / ((double) i));
        arrayList.clear();
        d.clear();
        return j;
    }

    public final void b(@Nullable String str, @Nullable String str2, boolean z, boolean z2, @NotNull LinkedHashMap linkedHashMap) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530968892")) {
            iSurgeon.surgeon$dispatch("-530968892", new Object[]{this, str, str2, Boolean.valueOf(z), Boolean.valueOf(z2), linkedHashMap});
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        Long lRemove = d.remove(str2);
        if (lRemove == null) {
            lRemove = 0L;
        }
        long jLongValue = lRemove.longValue();
        if (jLongValue > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair(DialogData.ActionBtn.ACTION_URL, str), new Pair("originUrl", str2), new Pair("source", z ? "native" : "h5"), new Pair("referer", linkedHashMap.remove("Referer")), new Pair("cost", String.valueOf(jCurrentTimeMillis)), new Pair("success", z2 ? "true" : "false")});
            if (z2) {
                try {
                    String str3 = (String) linkedHashMap.get("size");
                    if (str3 == null) {
                        str3 = (String) linkedHashMap.get("content-length");
                    }
                    obj = Result.constructor-impl(str3 != null ? Integer.valueOf(Integer.parseInt(str3)) : null);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                Integer num = (Integer) (Result.isFailure-impl(obj) ? null : obj);
                linkedHashMapK.put("size", com.alibaba.aliexpress.painter.util.l.b((num != null ? num.intValue() : 0) / 1024.0f));
                String str4 = (String) linkedHashMap.get("imageType");
                if (str4 == null) {
                    str4 = (String) linkedHashMap.get("content-type");
                }
                linkedHashMapK.put("type", str4);
                linkedHashMapK.put("cacheType", linkedHashMap.get("cacheType"));
                if (z) {
                    linkedHashMapK.put("trackInfo", JSON.toJSONString(linkedHashMap));
                } else {
                    linkedHashMapK.put("networkHeaderFields", JSON.toJSONString(linkedHashMap));
                }
            } else {
                linkedHashMapK.put(INoCaptchaComponent.errorCode, linkedHashMap.get("httpCode"));
                linkedHashMapK.put("errorMsg", linkedHashMap.get("desc"));
            }
            ke.i.t("AdcLoadImage", "ADCImageLoadTask", linkedHashMapK);
            e.add(Long.valueOf(jCurrentTimeMillis));
        }
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452920206")) {
            iSurgeon.surgeon$dispatch("-1452920206", new Object[]{this, str});
        } else {
            if (str == null || str.length() == 0) {
                return;
            }
            d.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void d(@NotNull Runnable runnable) {
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912777392")) {
            iSurgeon.surgeon$dispatch("-1912777392", new Object[]{this, runnable});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "818987743")) {
            handler = (Handler) iSurgeon2.surgeon$dispatch("818987743", new Object[]{this});
        } else {
            handler = c;
            if (handler == null) {
                handler = null;
                try {
                    Looper looper = b.getLooper();
                    if (looper != null) {
                        Handler handler2 = new Handler(looper);
                        c = handler2;
                        handler = handler2;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        if (handler != null) {
            handler.post(new g(runnable));
        } else {
            TaskUtil.h(runnable, "image-cost");
        }
    }
}
