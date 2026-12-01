package com.aliexpress.adc.dev.devtools.pannel;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;
    public int b;

    @NotNull
    public final Handler c;

    @NotNull
    public final b9.a d;

    public e(@NotNull Context context) {
        i.f(context, "context");
        this.a = context;
        this.c = new Handler(Looper.getMainLooper());
        this.d = new b9.a(this, 2);
    }

    public static void a(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-108875182")) {
            iSurgeon.surgeon$dispatch("-108875182", new Object[]{eVar});
        } else {
            i.f(eVar, "this$0");
            eVar.b = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    public final void b(@NotNull MotionEvent motionEvent) {
        FragmentActivity fragmentActivity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561429255")) {
            iSurgeon.surgeon$dispatch("561429255", new Object[]{this, motionEvent});
            return;
        }
        i.f(motionEvent, "event");
        if (motionEvent.getAction() == 0) {
            Handler handler = this.c;
            b9.a aVar = this.d;
            handler.removeCallbacks(aVar);
            int i = this.b + 1;
            this.b = i;
            if (i < 5) {
                handler.postDelayed(aVar, 300L);
                return;
            }
            this.b = 0;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-687925684")) {
                iSurgeon2.surgeon$dispatch("-687925684", new Object[]{this});
                return;
            }
            FragmentActivity fragmentActivity2 = this.a;
            if (fragmentActivity2 instanceof FragmentActivity) {
                fragmentActivity = fragmentActivity2;
            } else if (fragmentActivity2 instanceof MutableContextWrapper) {
                MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) fragmentActivity2;
                if (mutableContextWrapper.getBaseContext() instanceof FragmentActivity) {
                    Context baseContext = mutableContextWrapper.getBaseContext();
                    i.d(baseContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    fragmentActivity = (FragmentActivity) baseContext;
                } else {
                    fragmentActivity = null;
                }
            } else {
                fragmentActivity = null;
            }
            if (fragmentActivity != null) {
                new ADCDevFragment.b().show(fragmentActivity.getSupportFragmentManager(), "dev_mock");
            }
        }
    }
}
