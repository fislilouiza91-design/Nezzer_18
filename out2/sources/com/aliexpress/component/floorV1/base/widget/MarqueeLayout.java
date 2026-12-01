package com.aliexpress.component.floorV1.base.widget;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MarqueeLayout extends FrameLayout {
    public static final int AUTOSWITCH_MSG = 5000;
    public View a;
    public d b;
    public e c;
    public boolean d;
    public long e;
    public long f;
    public final c g;
    public Animation h;
    public Animation i;
    boolean isPause;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            MarqueeLayout marqueeLayout = MarqueeLayout.this;
            if (marqueeLayout.c == null || marqueeLayout.isPause) {
                return;
            }
            marqueeLayout.prepare();
            marqueeLayout.a.startAnimation(marqueeLayout.i);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public static class b implements Application.ActivityLifecycleCallbacks {
        public Activity a;
        public MarqueeLayout b;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (activity == this.a) {
                com.aidc.immortal.a.a.unregisterActivityLifecycleCallbacks(this);
                this.a = null;
                this.b = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (activity == this.a) {
                this.b.onResume();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            if (activity == this.a) {
                this.b.onPause();
            }
        }
    }

    public static class c extends Handler {
        public final WeakReference<MarqueeLayout> a;

        public c(MarqueeLayout marqueeLayout) {
            this.a = new WeakReference<>(marqueeLayout);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            MarqueeLayout marqueeLayout = this.a.get();
            if (marqueeLayout != null && message.what == 5000) {
                MarqueeLayout.access$300(marqueeLayout);
            }
        }
    }

    public static abstract class d {
    }

    public interface e {
        void a(long j, d dVar);
    }

    public MarqueeLayout(Context context) {
        super(context);
        this.d = true;
        this.e = 6000L;
        this.f = 0L;
        this.g = new c(this);
        this.isPause = false;
        init(context);
    }

    public static void access$300(MarqueeLayout marqueeLayout) {
        marqueeLayout.f++;
        marqueeLayout.setData(true);
        Message messageObtain = Message.obtain();
        messageObtain.what = AUTOSWITCH_MSG;
        marqueeLayout.g.sendMessageDelayed(messageObtain, marqueeLayout.e);
    }

    private void setData(boolean z) {
        if (!z) {
            prepare();
            return;
        }
        a aVar = new a();
        Animation animation = this.h;
        if (animation != null) {
            animation.setAnimationListener(aVar);
            View view = this.a;
            if (view != null) {
                view.startAnimation(this.h);
            }
        }
    }

    public void init(Context context) {
        this.h = AnimationUtils.loadAnimation(context, 2130772143);
        this.i = AnimationUtils.loadAnimation(context, 2130772140);
        if (context instanceof Activity) {
            b bVar = new b();
            bVar.a = (Activity) context;
            bVar.b = this;
            com.aidc.immortal.a.a.registerActivityLifecycleCallbacks(bVar);
        }
    }

    public boolean isAutoSwitchNow() {
        return this.d;
    }

    public void onPause() {
        this.isPause = true;
    }

    public void onResume() {
        this.isPause = false;
    }

    public void prepare() {
        e eVar = this.c;
        if (eVar == null || this.isPause) {
            return;
        }
        eVar.a(this.f, this.b);
    }

    public void setAutoSwitch(boolean z) {
        setData(false);
        this.d = z;
        c cVar = this.g;
        if (!z) {
            cVar.removeMessages(AUTOSWITCH_MSG);
        } else {
            if (cVar.hasMessages(AUTOSWITCH_MSG)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = AUTOSWITCH_MSG;
            cVar.sendMessageDelayed(messageObtain, this.e);
        }
    }

    public void setup(View view, FrameLayout.LayoutParams layoutParams, d dVar, int i, e eVar) {
        this.a = view;
        this.b = dVar;
        if (i > 0) {
            this.e = i;
        }
        this.c = eVar;
        removeAllViews();
        View view2 = this.a;
        if (view2 != null) {
            addView(view2, layoutParams);
        }
    }

    public MarqueeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
        this.e = 6000L;
        this.f = 0L;
        this.g = new c(this);
        this.isPause = false;
        init(context);
    }

    public MarqueeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        this.e = 6000L;
        this.f = 0L;
        this.g = new c(this);
        this.isPause = false;
        init(context);
    }
}
