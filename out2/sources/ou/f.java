package ou;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.global.payment.ui.viewholder2.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.base.TransactionCommonDialog;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.h;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.ui.ShareDialogFragment4RealFarm;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public List<a> b = EmptyList.INSTANCE;

    @NotNull
    public final View c;

    @Nullable
    public b d;

    @NotNull
    public final TransactionCommonDialog e;

    @Nullable
    public j f;

    @NotNull
    public final TextView g;

    @NotNull
    public final EditText h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        public a(String str, String str2, int i) {
            str2 = (i & 2) != 0 ? "#fd384f" : str2;
            this.a = str;
            this.b = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2007153359") ? (String) iSurgeon.surgeon$dispatch("2007153359", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2129735318") ? (String) iSurgeon.surgeon$dispatch("2129735318", new Object[]{this}) : this.a;
        }
    }

    public interface b {
        void a(int i, @NotNull a aVar);
    }

    public f(Context context) {
        this.a = context;
        View viewInflate = View.inflate(context, 2131559487, null);
        i.e(viewInflate, "inflate(context, R.layou…mmon_dialog_layout, null)");
        this.c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131367211);
        i.e(viewFindViewById, "mRootView.findViewById(R.id.tv_content)");
        TextView textView = (TextView) viewFindViewById;
        this.g = textView;
        View viewFindViewById2 = viewInflate.findViewById(2131363950);
        i.e(viewFindViewById2, "mRootView.findViewById(R.id.input)");
        this.h = (EditText) viewFindViewById2;
        TransactionCommonDialog transactionCommonDialog = new TransactionCommonDialog(context, viewInflate);
        this.e = transactionCommonDialog;
        transactionCommonDialog.b();
        try {
            textView.setMaxHeight((int) (((double) com.aliexpress.service.utils.a.h(context)) * 0.6d));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void a(f fVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781672193")) {
            iSurgeon.surgeon$dispatch("781672193", new Object[]{fVar, view});
            return;
        }
        i.f(fVar, "this$0");
        j jVar = fVar.f;
        if (jVar != null) {
            jVar.onClick(view);
        }
        fVar.c();
    }

    public static void b(f fVar, int i, a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68720717")) {
            iSurgeon.surgeon$dispatch("68720717", new Object[]{fVar, Integer.valueOf(i), aVar, view});
            return;
        }
        b bVar = fVar.d;
        if (bVar != null) {
            bVar.a(i, aVar);
        }
        fVar.c();
    }

    public static f k(f fVar, String str) {
        fVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537980377")) {
            return (f) iSurgeon.surgeon$dispatch("1537980377", new Object[]{fVar, str, null});
        }
        TextView textView = fVar.g;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            return fVar;
        }
        textView.setText(str);
        return fVar;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406702385")) {
            iSurgeon.surgeon$dispatch("1406702385", new Object[]{this});
            return;
        }
        try {
            this.e.a();
            h(this.h);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final Context d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-149715954") ? (Context) iSurgeon.surgeon$dispatch("-149715954", new Object[]{this}) : this.a;
    }

    @NotNull
    public final List<a> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-154082699") ? (List) iSurgeon.surgeon$dispatch("-154082699", new Object[]{this}) : this.b;
    }

    @Nullable
    public final b f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1834148091") ? (b) iSurgeon.surgeon$dispatch("1834148091", new Object[]{this}) : this.d;
    }

    @NotNull
    public final View g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "256519795") ? (View) iSurgeon.surgeon$dispatch("256519795", new Object[]{this}) : this.c;
    }

    public final void h(EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "874266099")) {
            iSurgeon.surgeon$dispatch("874266099", new Object[]{this, editText});
            return;
        }
        try {
            Object systemService = this.a.getSystemService("input_method");
            i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }

    @NotNull
    public final f i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545632274")) {
            return (f) iSurgeon.surgeon$dispatch("1545632274", new Object[]{this, Boolean.valueOf(z)});
        }
        TextView textView = (TextView) this.c.findViewById(2131367181);
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
            textView.setOnClickListener(new h(this, 2));
        }
        return this;
    }

    @NotNull
    public final f j(@NotNull j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-914221491")) {
            return (f) iSurgeon.surgeon$dispatch("-914221491", new Object[]{this, jVar});
        }
        this.f = jVar;
        return this;
    }

    @NotNull
    public f l(@NotNull List<a> list, @Nullable b bVar) {
        Object obj;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180720876")) {
            return (f) iSurgeon.surgeon$dispatch("180720876", new Object[]{this, list, bVar});
        }
        i.f(list, "items");
        this.b = list;
        this.d = bVar;
        Context context = this.a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        final int i2 = 0;
        for (Object obj2 : this.b) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r.l();
                throw null;
            }
            final a aVar = (a) obj2;
            int iB = (int) o.b(context, 1, 280.0f);
            int iB2 = (int) o.b(context, 1, 36.0f);
            int iB3 = (int) o.b(context, 1, 10.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB2);
            layoutParams.topMargin = iB3;
            TextView textView = new TextView(context);
            textView.setText(aVar.b());
            textView.setGravity(17);
            textView.setBackgroundResource(2131232120);
            Drawable background = textView.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                try {
                    obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(aVar.a())));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                Integer numValueOf = Integer.valueOf(Color.parseColor("#fd384f"));
                if (Result.isFailure-impl(obj)) {
                    obj = numValueOf;
                }
                gradientDrawable.setColor(((Number) obj).intValue());
            }
            if (Build.VERSION.SDK_INT >= 23) {
                textView.setTextAppearance(2131953143);
            } else {
                textView.setTextAppearance(textView.getContext(), 2131953143);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: ou.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            f.b((f) this, i2, (f.a) aVar, view);
                            break;
                        default:
                            ShareDialogFragment4RealFarm.a aVar2 = ((rz0.b) this).c;
                            if (aVar2 != null) {
                                aVar2.b(i2, (IShareUnit) aVar);
                            }
                            break;
                    }
                }
            });
            linearLayout.addView(textView, layoutParams);
            i2 = i3;
        }
        ((ViewGroup) this.c.findViewById(2131364063)).addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        return this;
    }

    public final void m(@NotNull List<a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131193591")) {
            iSurgeon.surgeon$dispatch("131193591", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.b = list;
        }
    }

    public final void n(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195850313")) {
            iSurgeon.surgeon$dispatch("-1195850313", new Object[]{this, bVar});
        } else {
            this.d = bVar;
        }
    }

    @NotNull
    public f o(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839195438")) {
            return (f) iSurgeon.surgeon$dispatch("839195438", new Object[]{this, str});
        }
        ((TextView) this.c.findViewById(2131368062)).setText(str);
        return this;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614027922")) {
            iSurgeon.surgeon$dispatch("614027922", new Object[]{this});
            return;
        }
        try {
            this.e.d();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
