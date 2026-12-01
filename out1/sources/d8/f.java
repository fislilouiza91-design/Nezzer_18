package d8;

import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Glide;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Html.ImageGetter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TextView f12865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12867c;

    public final class a extends BitmapDrawable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Drawable f12868a;

        @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
        public final void draw(@NotNull Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1513637821")) {
                iSurgeon.surgeon$dispatch("-1513637821", new Object[]{this, canvas});
                return;
            }
            kotlin.jvm.internal.i.f(canvas, "canvas");
            Drawable drawable = this.f12868a;
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void setBounds(int i10, int i11, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-158940275")) {
                iSurgeon.surgeon$dispatch("-158940275", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            super.setBounds(i10, i11, i12, i13);
            Drawable drawable = this.f12868a;
            if (drawable != null) {
                drawable.setBounds(i10, i11, i12, i13);
            }
        }

        public final void setDrawable(@NotNull Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "993592488")) {
                iSurgeon.surgeon$dispatch("993592488", new Object[]{this, drawable});
            } else {
                kotlin.jvm.internal.i.f(drawable, "drawable");
                this.f12868a = drawable;
            }
        }
    }

    public static final class b extends rf1.d<Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f12869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f12870e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ a f12871f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ TextView f12872g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11, a aVar, TextView textView) {
            super(0);
            this.f12869d = i10;
            this.f12870e = i11;
            this.f12871f = aVar;
            this.f12872g = textView;
        }

        public static void a(TextView textView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1058060403")) {
                iSurgeon.surgeon$dispatch("-1058060403", new Object[]{textView});
            } else {
                textView.setText(textView.getText());
            }
        }

        public final void d(Object obj, sf1.f fVar) {
            Drawable drawable = (Drawable) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2145055713")) {
                iSurgeon.surgeon$dispatch("-2145055713", new Object[]{this, drawable, fVar});
                return;
            }
            int i10 = this.f12869d;
            int i11 = this.f12870e;
            drawable.setBounds(0, 0, i10, i11);
            a aVar = this.f12871f;
            aVar.setDrawable(drawable);
            aVar.setBounds(0, 0, i10, i11);
            TextView textView = this.f12872g;
            textView.post(new com.alibaba.global.payment.ui.viewmodel.l(textView, 5));
        }

        public final void h(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2094621551")) {
                iSurgeon.surgeon$dispatch("2094621551", new Object[]{this, drawable});
            }
        }
    }

    public f(@NotNull TextView textView, int i10, int i11) {
        this.f12865a = textView;
        this.f12866b = i10;
        this.f12867c = i11;
    }

    public final void a(String str, TextView textView, int i10, int i11, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2072828526")) {
            iSurgeon.surgeon$dispatch("2072828526", new Object[]{this, str, textView, Integer.valueOf(i10), Integer.valueOf(i11), aVar});
        } else {
            com.bumptech.glide.i iVarW = Glide.with(textView.getContext()).k().a0(str).w(i10, i11);
            iVarW.V(new b(i10, i11, aVar, textView), (com.bumptech.glide.request.e) null, iVarW, uf1.e.a);
        }
    }

    @Override // android.text.Html.ImageGetter
    @Nullable
    public final Drawable getDrawable(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767733527")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-767733527", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "source");
        try {
            if (!t.t(str, "http", false)) {
                return null;
            }
            a aVar = new a();
            try {
                a(str, this.f12865a, this.f12866b, this.f12867c, aVar);
                aVar.setBounds(0, 0, this.f12866b, this.f12867c);
                return aVar;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        e.printStackTrace();
        return null;
    }
}
