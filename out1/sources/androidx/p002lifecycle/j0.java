package androidx.p002lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.transition.Slide;
import androidx.transition.e;
import com.aidc.immortal.a;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.framework.manager.CountryManagerUtil;
import com.aliexpress.module.view.im.card.FullStoreInfoCardView;
import i41.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j0 implements x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final j0 f2916i = new j0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2918b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Handler f2921e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final i0 f2923g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2919c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2920d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final z f2922f = new z(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final b f2924h = new b();

    @RequiresApi(29)
    public static final class a {
        @JvmStatic
        @DoNotInline
        public static final void a(@NotNull Activity activity, @NotNull Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            i.f(activity, "activity");
            i.f(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static final class b {
        public b() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.i0] */
    public j0() {
        final int i10 = 0;
        this.f2923g = new Runnable() { // from class: androidx.lifecycle.i0
            @Override // java.lang.Runnable
            public final void run() {
                Object obj = this;
                switch (i10) {
                    case 0:
                        j0 j0Var = (j0) obj;
                        i.f(j0Var, "this$0");
                        int i11 = j0Var.f2918b;
                        z zVar = j0Var.f2922f;
                        if (i11 == 0) {
                            j0Var.f2919c = true;
                            zVar.f(Lifecycle.Event.ON_PAUSE);
                        }
                        if (j0Var.f2917a == 0 && j0Var.f2919c) {
                            zVar.f(Lifecycle.Event.ON_STOP);
                            j0Var.f2920d = true;
                            break;
                        }
                        break;
                    case 1:
                        PlaceOrderViewModel.O0((PlaceOrderViewModel) obj);
                        break;
                    case 2:
                        String str = FullStoreInfoCardView.STORE_INFO_TYPE_FOLLOW;
                        FullStoreInfoCardView fullStoreInfoCardView = (FullStoreInfoCardView) obj;
                        fullStoreInfoCardView.getClass();
                        Slide slide = new Slide();
                        slide.f3486c = 500L;
                        fullStoreInfoCardView.postDelayed(new b(fullStoreInfoCardView), 500L);
                        if (fullStoreInfoCardView.t) {
                            e.b((ViewGroup) fullStoreInfoCardView.o.getParent());
                            e.a((ViewGroup) fullStoreInfoCardView.o.getParent(), slide);
                            fullStoreInfoCardView.o.setVisibility(0);
                        }
                        break;
                    default:
                        tg0.e eVar = (tg0.e) obj;
                        String strF = CountryManagerUtil.j.f(eVar.g());
                        if (!TextUtils.isEmpty(strF)) {
                            eVar.H(strF);
                            eVar.M(eVar.n(a.f6247a, strF));
                        }
                        break;
                }
            }
        };
    }

    public final void a() {
        int i10 = this.f2918b + 1;
        this.f2918b = i10;
        if (i10 == 1) {
            if (this.f2919c) {
                this.f2922f.f(Lifecycle.Event.ON_RESUME);
                this.f2919c = false;
            } else {
                Handler handler = this.f2921e;
                i.c(handler);
                handler.removeCallbacks(this.f2923g);
            }
        }
    }

    @Override // androidx.p002lifecycle.x
    @NotNull
    public final Lifecycle getLifecycle() {
        return this.f2922f;
    }
}
