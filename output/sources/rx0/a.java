package rx0;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import ge0.b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f67726a;

    /* JADX INFO: renamed from: rx0.a$a, reason: collision with other inner class name */
    public class RunnableC0912a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f67727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f67728b;

        public RunnableC0912a(View view, Activity activity) {
            this.f67727a = view;
            this.f67728b = activity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-110192040")) {
                iSurgeon.surgeon$dispatch("-110192040", new Object[]{this});
            } else {
                a.a(a.this, this.f67727a, this.f67728b);
            }
        }
    }

    public static void a(a aVar, View view, Context context) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962716787")) {
            iSurgeon.surgeon$dispatch("962716787", new Object[]{aVar, view, context});
            return;
        }
        int iA = com.aliexpress.service.utils.a.a(context, 15.0f);
        int iA2 = com.aliexpress.service.utils.a.a(context, 20.0f);
        if (com.aliexpress.service.utils.a.p(context)) {
            view.setPivotX(iA2);
        } else {
            view.setPivotX(view.getWidth() - iA2);
        }
        view.setPivotY(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "translationY", iA, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat2.setDuration(500L);
        objectAnimatorOfFloat3.setDuration(500L);
        objectAnimatorOfFloat4.setDuration(500L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.start();
    }

    public final boolean b() {
        boolean zEquals;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2039125647")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2039125647", new Object[]{this})).booleanValue();
        }
        long jI = ib0.a.c().i("QRCodeImageSearchActivity.tipShowTime", 0L);
        if (jI > 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2068230921")) {
                zEquals = ((Boolean) iSurgeon2.surgeon$dispatch("2068230921", new Object[]{this, Long.valueOf(jI)})).booleanValue();
            } else {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
                    zEquals = simpleDateFormat.format(new Date()).equals(simpleDateFormat.format(new Date(jI)));
                } catch (Exception e12) {
                    l.d("NewUserGuide", e12, new Object[0]);
                    zEquals = true;
                }
            }
            if (zEquals) {
                return false;
            }
        }
        return true;
    }

    public final void c(Activity activity, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360041078")) {
            iSurgeon.surgeon$dispatch("-1360041078", new Object[]{this, activity, Boolean.valueOf(z12)});
            return;
        }
        View viewFindViewById = activity.findViewById(2131363728);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-635121332")) {
            iSurgeon2.surgeon$dispatch("-635121332", new Object[]{this, viewFindViewById, activity});
        } else {
            int iA = com.aliexpress.service.utils.a.a(activity, 15.0f);
            int iA2 = com.aliexpress.service.utils.a.a(activity, 20.0f);
            if (com.aliexpress.service.utils.a.p(activity)) {
                viewFindViewById.setPivotX(iA2);
            } else {
                viewFindViewById.setPivotX(viewFindViewById.getWidth() - iA2);
            }
            viewFindViewById.setPivotY(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById, "scaleX", 0.5f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewFindViewById, "scaleY", 0.5f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewFindViewById, "translationY", 0.0f, iA);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat2.setDuration(500L);
            objectAnimatorOfFloat3.setDuration(500L);
            objectAnimatorOfFloat4.setDuration(500L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet.start();
        }
        viewFindViewById.setVisibility(0);
        this.f67726a.postDelayed(new RunnableC0912a(viewFindViewById, activity), 5000L);
        if (z12) {
            ib0.a.c().x("QRCodeImageSearchActivity.tipShowTime", System.currentTimeMillis());
        }
        b.b("CameraScan", "photosearch_tipsbubble_exp", null);
    }
}
