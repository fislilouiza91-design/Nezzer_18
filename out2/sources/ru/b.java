package ru;

import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @NotNull
    public final x0 b;

    @Nullable
    public AHERootView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull FrameLayout frameLayout, @NotNull x0 x0Var) {
        super(frameLayout);
        i.f(x0Var, "viewEngine");
        this.a = frameLayout;
        this.b = x0Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public static void U(b bVar) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115607340")) {
            iSurgeon.surgeon$dispatch("115607340", new Object[]{bVar, null, null, null});
            return;
        }
        AHERootView aHERootView = bVar.c;
        if (aHERootView == null) {
            return;
        }
        FrameLayout frameLayout = bVar.a;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWindowVisibility() == 0) {
            WeakHashMap weakHashMap = ViewCompat.a;
            if (ViewCompat.g.b(frameLayout)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1381463223")) {
            iSurgeon2.surgeon$dispatch("1381463223", new Object[]{bVar, aHERootView, Boolean.valueOf(z)});
            return;
        }
        x0 x0Var = bVar.b;
        if (z) {
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH != null) {
                aHEngineH.F(aHERootView);
                return;
            }
            return;
        }
        AHEngine aHEngineH2 = x0Var.h();
        if (aHEngineH2 != null) {
            aHEngineH2.H(aHERootView);
        }
    }

    @Nullable
    public final AHERootView S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1316413662") ? (AHERootView) iSurgeon.surgeon$dispatch("-1316413662", new Object[]{this}) : this.c;
    }

    public final void T(@NotNull AHETemplateItem aHETemplateItem) {
        Object obj;
        x0 x0Var = this.b;
        FrameLayout frameLayout = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959881655")) {
            iSurgeon.surgeon$dispatch("1959881655", new Object[]{this, aHETemplateItem});
            return;
        }
        i.f(aHETemplateItem, AHEWrapperView.TEMPLATE);
        try {
            f0 f0VarD = x0Var.d(frameLayout.getContext(), frameLayout, aHETemplateItem);
            obj = Result.constructor-impl(!f0VarD.c() ? (AHERootView) f0VarD.a : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        AHERootView aHERootView = (AHERootView) obj;
        if (aHERootView != null) {
            AHERootView aHERootView2 = this.c;
            if (aHERootView2 != null) {
                frameLayout.removeView(aHERootView2);
                AHEngine aHEngineH = x0Var.h();
                if (aHEngineH != null) {
                    aHEngineH.R(aHERootView2, (AHERootView.a) null);
                }
            }
            aHERootView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            ISurgeon iSurgeon2 = $surgeonFlag;
            frameLayout.setLayoutParams(InstrumentAPI.support(iSurgeon2, "-790113775") ? (LinearLayout.LayoutParams) iSurgeon2.surgeon$dispatch("-790113775", new Object[]{this}) : new LinearLayout.LayoutParams(-1, -2));
            frameLayout.addView(aHERootView);
            this.c = aHERootView;
        }
    }
}
