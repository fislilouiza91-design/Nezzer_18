package com.aliexpress.alg.uniapi.animation;

import aj1.j;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.aliexpress.module.windvane.plugin.AEUGLottie;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qs.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/alg/uniapi/animation/AnimationFragment;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "a", "alg-uniapi_release"}, k = 1, mv = {1, 4, 2})
public final class AnimationFragment extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();
    public ImageView g;
    public AEUGLottie.b h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AnimationFragment a(@Nullable String str, @Nullable Float f, @Nullable AEUGLottie.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-236347333")) {
                return (AnimationFragment) iSurgeon.surgeon$dispatch("-236347333", new Object[]{this, str, f, bVar});
            }
            AnimationFragment animationFragment = new AnimationFragment();
            animationFragment.h = bVar;
            Bundle bundleA = androidx.recyclerview.widget.c.a("animationUrl", str);
            bundleA.putFloat("duration", f.floatValue());
            l lVar = l.a;
            animationFragment.setArguments(bundleA);
            return animationFragment;
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HashMap b;

        public b(HashMap map) {
            this.b = map;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-176554601")) {
                iSurgeon.surgeon$dispatch("-176554601", new Object[]{this, animator});
            } else {
                i.f(animator, "animation");
                AnimationFragment.E2(AnimationFragment.this, this.b);
            }
        }
    }

    public static final class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HashMap b;

        public c(HashMap map) {
            this.b = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1726509072")) {
                iSurgeon.surgeon$dispatch("-1726509072", new Object[]{this});
            } else {
                AnimationFragment.E2(AnimationFragment.this, this.b);
            }
        }
    }

    public static final void E2(AnimationFragment animationFragment, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118554298")) {
            iSurgeon.surgeon$dispatch("2118554298", new Object[]{animationFragment, map});
            return;
        }
        map.put("closeType", "endByDuration");
        map.put("result", "false");
        try {
            if (animationFragment.isAdded() && !animationFragment.isDetached() && !animationFragment.isRemoving() && animationFragment.getActivity() != null) {
                FragmentActivity activity = animationFragment.getActivity();
                i.c(activity);
                if (!activity.isFinishing()) {
                    FragmentActivity activity2 = animationFragment.getActivity();
                    i.c(activity2);
                    if (!activity2.isDestroyed()) {
                        animationFragment.dismissAllowingStateLoss();
                        map.put("result", "true");
                    }
                }
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.a("AnimationFragment", e.getMessage(), new Object[0]);
            j.g("AnimationFragment_close", (Map) null);
        }
        j.e("AEUGLottie_close", map);
    }

    @Nullable
    public final String F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-377368268")) {
            return (String) iSurgeon.surgeon$dispatch("-377368268", new Object[]{this});
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("animationUrl");
        }
        return null;
    }

    public final int getTheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305092451")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1305092451", new Object[]{this})).intValue();
        }
        return 2131951698;
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530370450")) {
            iSurgeon.surgeon$dispatch("530370450", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setCancelable(false);
        if (bundle != null) {
            try {
                dismissAllowingStateLoss();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.a("AnimationFragment", th2.getMessage(), new Object[0]);
            }
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "559145138")) {
            return (View) iSurgeon.surgeon$dispatch("559145138", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131558763, viewGroup, false);
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.n*/.onDestroyView();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "694101102")) {
            iSurgeon.surgeon$dispatch("694101102", new Object[]{this});
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Float fValueOf;
        String strValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284697771")) {
            iSurgeon.surgeon$dispatch("284697771", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (bundle != null) {
            return;
        }
        this.g = (ImageView) view.findViewById(2131362236);
        String strF2 = F2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1445069492")) {
            fValueOf = (Float) iSurgeon2.surgeon$dispatch("-1445069492", new Object[]{this});
        } else {
            Bundle arguments = getArguments();
            fValueOf = (arguments == null || !arguments.containsKey("duration")) ? null : Float.valueOf(arguments.getFloat("duration"));
        }
        Drawable drawableB = e.c.b(strF2);
        HashMap map = new HashMap();
        String str = InitSecurityBridge.BLANK_STRING;
        if (strF2 == null) {
            strF2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put("resourceUrl", strF2);
        if (fValueOf != null && (strValueOf = String.valueOf(fValueOf.floatValue())) != null) {
            str = strValueOf;
        }
        map.put("duration", str);
        if (drawableB != null) {
            drawableB.setCallback(this.g);
            ((LottieDrawable) drawableB).c.addListener(new b(map));
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setImageDrawable(drawableB);
            }
            drawableB.i();
            float fFloatValue = (fValueOf == null || fValueOf.floatValue() <= ((float) 0) || fValueOf.floatValue() > ((float) 5)) ? 5.0f : fValueOf.floatValue();
            new Handler(Looper.getMainLooper()).postDelayed(new c(map), (long) (SecExceptionCode.SEC_ERROR_ATLAS_ENC * fFloatValue));
            AEUGLottie.b bVar = this.h;
            if (bVar != null) {
                bVar.b((Object) null);
            }
            map.put("duration", String.valueOf(fFloatValue));
            map.put("orignduration", String.valueOf(fValueOf));
            j.e("AEUGLottie_show_start", map);
            return;
        }
        try {
            if (isAdded() && !isDetached() && !isRemoving() && getActivity() != null) {
                FragmentActivity activity = getActivity();
                i.c(activity);
                if (!activity.isFinishing()) {
                    FragmentActivity activity2 = getActivity();
                    i.c(activity2);
                    if (!activity2.isDestroyed()) {
                        dismissAllowingStateLoss();
                    }
                }
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.a("AnimationFragment", e.getMessage(), new Object[0]);
            j.g("AnimationFragment_close", (Map) null);
        }
        AEUGLottie.b bVar2 = this.h;
        if (bVar2 != null) {
            bVar2.a("resource_empty");
        }
        map.put("error", "resource_empty");
        j.e("AEUGLottie_show_failed", map);
    }
}
