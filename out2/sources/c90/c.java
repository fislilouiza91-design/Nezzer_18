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

        @Nullable
        public Context a;

        @Nullable
        public String b;

        @Nullable
        public String c;

        @Nullable
        public final Toast a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1438025643")) {
                return (Toast) iSurgeon.surgeon$dispatch("-1438025643", new Object[]{this});
            }
            Context context = this.a;
            if (context == null) {
                return null;
            }
            c cVar = new c(context);
            View viewInflate = LayoutInflater.from(context).inflate(2131559431, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(2131368062);
            if (textView != null) {
                textView.setText(this.b);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(2131367211);
            if (textView2 != null) {
                textView2.setText(this.c);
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
            this.a = context;
            return this;
        }

        @NotNull
        public final a c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1540051150")) {
                return (a) iSurgeon.surgeon$dispatch("-1540051150", new Object[]{this, str});
            }
            this.c = str;
            return this;
        }

        @NotNull
        public final a d(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1961718513")) {
                return (a) iSurgeon.surgeon$dispatch("1961718513", new Object[]{this, str});
            }
            this.b = str;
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
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
