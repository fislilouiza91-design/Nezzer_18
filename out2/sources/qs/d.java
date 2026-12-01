package qs;

import aj1.j;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.alg.uniapi.animation.AnimationFragment;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.windvane.plugin.AEUGLottie;
import com.aliexpress.service.app.BaseApplication;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AEUGLottie.b a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Float d;

    public d(AEUGLottie.b bVar, HashMap map, String str, Float f) {
        this.a = bVar;
        this.b = map;
        this.c = str;
        this.d = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943647149")) {
            iSurgeon.surgeon$dispatch("943647149", new Object[]{this});
            return;
        }
        AEBasicActivity aEBasicActivity = (FragmentActivity) BaseApplication.getTopActivity();
        AEUGLottie.b bVar = this.a;
        HashMap map = this.b;
        if (aEBasicActivity == null) {
            bVar.a("activity_null");
            map.put("error", "activity_null");
            j.e("AEUGLottie_show_failed", map);
            return;
        }
        AnimationFragment animationFragmentA = AnimationFragment.i.a(this.c, this.d, bVar);
        if (!aEBasicActivity.isFinishing() && !aEBasicActivity.isDestroyed()) {
            AEBasicActivity aEBasicActivity2 = aEBasicActivity;
            if (aEBasicActivity2.isActivityResumed()) {
                HashMap<String, LottieDrawable> map2 = e.a;
                e.b = new WeakReference<>(animationFragmentA);
                animationFragmentA.show(aEBasicActivity2.getSupportFragmentManager(), "AnimationFragment");
                return;
            }
        }
        bVar.a("activity_destroyed");
        map.put("error", "activity_destroyed");
        j.e("AEUGLottie_show_failed", map);
    }
}
