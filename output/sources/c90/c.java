package c90;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends Toast {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Context f6569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f6570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f6571c;

        @Nullable
        public final Toast a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1438025643")) {
                return (Toast) iSurgeon.surgeon$dispatch("-1438025643", new Object[]{this});
            }
            Context context = this.f6569a;
            if (context == null) {
                return null;
            }
            c cVar = new c(context);
            View viewInflate = LayoutInflater.from(context).inflate(2131559431, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(2131368062);
            if (textView != null) {
                textView.setText(this.f6570b);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(2131367211);
            if (textView2 != null) {
                textView2.setText(this.f6571c);
            }
            cVar.setView(viewInflate);
            cVar.setGravity(0, 0, 0);
            cVar.setDuration(1);
            return cVar;
        }

        @NotNull
        public final a b(@Nullable Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1643869602")) {
                return (a) iSurgeon.surgeon$dispatch("1643869602", new Object[]{this, context});
            }
            this.f6569a = context;
            return this;
        }

        @NotNull
        public final a c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1540051150")) {
                return (a) iSurgeon.surgeon$dispatch("-1540051150", new Object[]{this, str});
            }
            this.f6571c = str;
            return this;
        }

        @NotNull
        public final a d(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1961718513")) {
                return (a) iSurgeon.surgeon$dispatch("1961718513", new Object[]{this, str});
            }
            this.f6570b = str;
            return this;
        }
    }

    @Override // android.widget.Toast
    public final void show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726777758")) {
            iSurgeon.surgeon$dispatch("-726777758", new Object[]{this});
            return;
        }
        try {
            super.show();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }
}
