package on1;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a implements Html.ImageGetter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;

    @JvmField
    public int b;

    @NotNull
    public final WeakReference<HtmlTextView> d;
    public int f;

    @JvmField
    public boolean c = false;

    @NotNull
    public final ColorDrawable e = new ColorDrawable(0);

    @JvmOverloads
    public a(@NotNull HtmlTextView htmlTextView, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.d = new WeakReference<>(htmlTextView);
    }

    public abstract void a(@NotNull HtmlTextView htmlTextView, @NotNull String str, @NotNull c cVar);

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-209967539")) {
            iSurgeon.surgeon$dispatch("-209967539", new Object[]{this});
        } else {
            this.f = 0;
        }
    }

    public final void c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136875589")) {
            iSurgeon.surgeon$dispatch("-136875589", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.b = i;
        }
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008383953")) {
            iSurgeon.surgeon$dispatch("-2008383953", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public final void e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292379604")) {
            iSurgeon.surgeon$dispatch("292379604", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a = i;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable, on1.c] */
    @Override // android.text.Html.ImageGetter
    @NotNull
    public final Drawable getDrawable(@Nullable String str) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "490869384")) {
            return (Drawable) iSurgeon.surgeon$dispatch("490869384", new Object[]{this, str});
        }
        HtmlTextView htmlTextView = this.d.get();
        ColorDrawable colorDrawable = this.e;
        if (htmlTextView == null || str == null || str.length() == 0 || ((i = this.a) >= 0 && this.f >= i)) {
            return colorDrawable;
        }
        this.f++;
        ?? cVar = new c(new ColorDrawable(0), str);
        a(htmlTextView, str, cVar);
        return cVar;
    }
}
