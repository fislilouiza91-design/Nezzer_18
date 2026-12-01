package qj0;

import ag0.i;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.monitor.procedure.ViewToken;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f66553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f66554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ViewGroup f66555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final a f66556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66558f;

    public interface a {
        void onRefresh();
    }

    public static final class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-731985935")) {
                iSurgeon.surgeon$dispatch("-731985935", new Object[]{this, view});
            } else {
                f.this.a().onRefresh();
            }
        }
    }

    public f(@NotNull ViewGroup viewGroup, @NotNull a aVar, int i12, boolean z12) {
        this.f66555c = viewGroup;
        this.f66556d = aVar;
        this.f66557e = i12;
        this.f66558f = z12;
        this.f66553a = viewGroup.findViewById(2131365274);
    }

    @NotNull
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-894502289") ? (a) iSurgeon.surgeon$dispatch("-894502289", new Object[]{this}) : this.f66556d;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342967997")) {
            iSurgeon.surgeon$dispatch("-342967997", new Object[]{this});
            return;
        }
        View view = this.f66554b;
        if (view != null) {
            if (view != null) {
                this.f66555c.removeView(view);
            }
            this.f66554b = null;
        }
    }

    public final void c() {
        View viewFindViewById;
        View viewFindViewById2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350740117")) {
            iSurgeon.surgeon$dispatch("-1350740117", new Object[]{this});
            return;
        }
        View view = this.f66553a;
        if (view != null) {
            view.setVisibility(0);
        }
        b();
        if (view != null && (viewFindViewById2 = view.findViewById(2131362539)) != null) {
            viewFindViewById2.setOnClickListener(new b());
        }
        if (view == null || (viewFindViewById = view.findViewById(2131362480)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public final void d() {
        View viewA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138817591")) {
            iSurgeon.surgeon$dispatch("2138817591", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2020061258")) {
            iSurgeon2.surgeon$dispatch("2020061258", new Object[]{this});
        } else if (this.f66558f && this.f66554b == null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1390372013")) {
                viewA = (View) iSurgeon3.surgeon$dispatch("1390372013", new Object[]{this});
            } else {
                ViewGroup viewGroup = this.f66555c;
                viewA = i.a(viewGroup, 2131558960, viewGroup, false);
                ImageView imageView = (ImageView) viewA.findViewById(2131364154);
                if (imageView != null) {
                    imageView.setImageResource(this.f66557e);
                }
                viewA.setTag(ViewToken.APM_VIEW_TOKEN, ViewToken.APM_VIEW_INVALID);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(9, -1);
                layoutParams.addRule(10, -1);
                layoutParams.topMargin = com.aliexpress.service.utils.a.a(viewGroup.getContext(), 44.0f);
                if (viewGroup.getChildCount() > 0) {
                    viewGroup.addView(viewA, 1, layoutParams);
                }
            }
            this.f66554b = viewA;
        }
        View view = this.f66553a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997006352")) {
            iSurgeon.surgeon$dispatch("997006352", new Object[]{this});
            return;
        }
        View view = this.f66553a;
        if (view != null) {
            view.setVisibility(8);
        }
        b();
    }
}
