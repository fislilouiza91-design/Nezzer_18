package com.aliexpress.module.global.payment.front;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.p004lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final /* synthetic */ class a implements f0, kotlin.jvm.internal.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Lambda f30741a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(l lVar) {
            this.f30741a = (Lambda) lVar;
        }

        @Override // kotlin.jvm.internal.f
        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-516029677") ? (kotlin.c) iSurgeon.surgeon$dispatch("-516029677", new Object[]{this}) : this.f30741a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-654735440")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-654735440", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof kotlin.jvm.internal.f)) {
                return i.a(b(), ((kotlin.jvm.internal.f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "627759975") ? ((Integer) iSurgeon.surgeon$dispatch("627759975", new Object[]{this})).intValue() : b().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.Lambda, kv1.l] */
        @Override // androidx.p004lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f30741a.invoke(obj);
        }
    }

    public static final void a(@NotNull LinearLayout linearLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381159671")) {
            iSurgeon.surgeon$dispatch("381159671", new Object[]{linearLayout});
            return;
        }
        i.f(linearLayout, "<this>");
        ViewParent parent = linearLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(linearLayout);
        }
    }
}
