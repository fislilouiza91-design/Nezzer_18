package qs;

import aj1.j;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.k;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.alg.uniapi.animation.AnimationFragment;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.update.service.IUpdateService;
import com.aliexpress.module.windvane.plugin.AEUGLottie;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static WeakReference<AnimationFragment> b;

    @NotNull
    public static final e c = new e();
    public static final HashMap<String, LottieDrawable> a = new HashMap<>();

    public final void a() {
        String strF2;
        Object obj;
        AnimationFragment animationFragment;
        AnimationFragment animationFragment2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1540010870")) {
            iSurgeon.surgeon$dispatch("1540010870", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        WeakReference<AnimationFragment> weakReference = b;
        if (weakReference == null || (animationFragment2 = weakReference.get()) == null || (strF2 = animationFragment2.F2()) == null) {
            strF2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put("resourceUrl", strF2);
        map.put("closeType", "endByCall");
        try {
            WeakReference<AnimationFragment> weakReference2 = b;
            if (weakReference2 != null && (animationFragment = weakReference2.get()) != null) {
                animationFragment.dismissAllowingStateLoss();
            }
            b = null;
            map.put("result", "true");
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            map.put("error", th2.toString());
            map.put("result", "false");
        }
        j.e("AEUGLottie_close", map);
    }

    @Nullable
    public final LottieDrawable b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877551947")) {
            return (LottieDrawable) iSurgeon.surgeon$dispatch("-1877551947", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        HashMap<String, LottieDrawable> map = a;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final void c(@NotNull String str, @Nullable AEUGLottie.a aVar) {
        p pVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784934604")) {
            iSurgeon.surgeon$dispatch("1784934604", new Object[]{this, str, aVar});
            return;
        }
        c cVar = new c(k.b(DialogData.ActionBtn.ACTION_URL, str), System.currentTimeMillis(), aVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1583902262")) {
            iSurgeon2.surgeon$dispatch("-1583902262", new Object[]{this, str, cVar});
            return;
        }
        if (str.length() == 0) {
            cVar.a("url_empty");
            return;
        }
        HashMap<String, LottieDrawable> map = a;
        if (map.containsKey(str)) {
            cVar.b(map.get(str), true);
            return;
        }
        try {
            LottieDrawable lottieDrawable = new LottieDrawable();
            if (t.t(str, "assets://", false)) {
                pVarE = com.airbnb.lottie.e.b(com.aidc.immortal.a.a, w.I(str, "assets://"));
                i.e(pVarE, "LottieCompositionFactory….getContext(), assetsUrl)");
            } else {
                if (!t.t(str, "http://", false) && !t.t(str, "https://", false)) {
                    cVar.a("url_error");
                    return;
                }
                pVarE = com.airbnb.lottie.e.e(com.aidc.immortal.a.a, str);
                i.e(pVarE, "LottieCompositionFactory…ontext.getContext(), url)");
            }
            pVarE.c(new a(lottieDrawable, str, cVar));
            pVarE.b(new b(cVar));
        } catch (Exception e) {
            cVar.a(e.toString());
        }
    }

    public final void d(@Nullable String str, @Nullable Float f, @Nullable AEUGLottie.b bVar) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732860721")) {
            iSurgeon.surgeon$dispatch("732860721", new Object[]{this, str, f, bVar});
            return;
        }
        HashMap map = new HashMap();
        if (str == null || str.length() == 0) {
            bVar.a("url_empty");
            map.put("error", "url_empty");
            j.e("AEUGLottie_show_failed", map);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "198879099")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("198879099", new Object[]{this, map})).booleanValue();
        } else {
            IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
            if (serviceInstance != null) {
                int deviceScore = serviceInstance.getDeviceScore();
                map.put("deviceScore", String.valueOf(deviceScore));
                if (deviceScore >= 60) {
                    zBooleanValue = false;
                }
            }
        }
        if (!zBooleanValue) {
            map.put("resourceUrl", str);
            new Handler(Looper.getMainLooper()).postDelayed(new d(bVar, map, str, f), 200L);
        } else {
            bVar.a("downgrade");
            map.put("error", "downgrade");
            j.e("AEUGLottie_show_failed", map);
        }
    }
}
