package pg1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import ng1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {

    @NotNull
    public static final b a = new b();

    public static final class a implements View.OnClickListener {

        @NotNull
        public EventBinding a;

        @NotNull
        public WeakReference<View> b;

        @NotNull
        public WeakReference<View> c;

        @Nullable
        public View.OnClickListener d;
        public boolean e;

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            if (dh1.a.b(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
                View.OnClickListener onClickListener = this.d;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                View view2 = this.c.get();
                View view3 = this.b.get();
                if (view2 == null || view3 == null) {
                    return;
                }
                b bVar = b.a;
                b.a(this.a, view2, view3);
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
    }

    /* JADX INFO: renamed from: pg1.b$b, reason: collision with other inner class name */
    public static final class C0109b implements AdapterView.OnItemClickListener {

        @NotNull
        public EventBinding a;

        @NotNull
        public WeakReference<AdapterView<?>> b;

        @NotNull
        public WeakReference<View> c;

        @Nullable
        public AdapterView.OnItemClickListener d;
        public boolean e;

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(@Nullable AdapterView<?> adapterView, @NotNull View view, int i, long j) {
            kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            AdapterView.OnItemClickListener onItemClickListener = this.d;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j);
            }
            View view2 = this.c.get();
            AdapterView<?> adapterView2 = this.b.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            b bVar = b.a;
            b.a(this.a, view2, adapterView2);
        }
    }

    @JvmStatic
    public static final void a(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
        if (dh1.a.b(b.class)) {
            return;
        }
        try {
            final String str = eventBinding.a;
            final Bundle bundleB = e.a.b(eventBinding, view, view2);
            a.b(bundleB);
            p.d().execute(new Runnable() { // from class: pg1.a
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    Bundle bundle = bundleB;
                    if (dh1.a.b(b.class)) {
                        return;
                    }
                    try {
                        new l(p.a(), (String) null).d(str2, bundle);
                    } catch (Throwable th) {
                        dh1.a.a(b.class, th);
                    }
                }
            });
        } catch (Throwable th) {
            dh1.a.a(b.class, th);
        }
    }

    public final void b(@NotNull Bundle bundle) {
        Locale locale;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            String string = bundle.getString("_valueToSum");
            if (string != null) {
                int i = com.facebook.appevents.internal.f.a;
                double dDoubleValue = 0.0d;
                try {
                    Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(string);
                    if (matcher.find()) {
                        String strGroup = matcher.group(0);
                        p0 p0Var = p0.a;
                        try {
                            locale = p.a().getResources().getConfiguration().locale;
                        } catch (Exception unused) {
                            locale = null;
                        }
                        if (locale == null) {
                            locale = Locale.getDefault();
                            kotlin.jvm.internal.i.e(locale, "getDefault()");
                        }
                        dDoubleValue = NumberFormat.getNumberInstance(locale).parse(strGroup).doubleValue();
                    }
                } catch (ParseException unused2) {
                }
                bundle.putDouble("_valueToSum", dDoubleValue);
            }
            bundle.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
