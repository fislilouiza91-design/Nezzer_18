package z70;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.OrderAhePopDialogFragment;
import com.aliexpress.android.order.ui.widget.OrderOutStockPopupDialogFragment;
import com.aliexpress.android.order.ui.widget.OrderUsTaxDialogFragment;
import com.aliexpress.android.order.ui.widget.o;
import com.aliexpress.android.order.ui.widget.z;
import com.aliexpress.service.nav.Nav;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public static abstract class a {

        /* JADX INFO: renamed from: z70.b$a$a, reason: collision with other inner class name */
        public static final class C0249a extends a {

            @NotNull
            public static final C0249a a = new C0249a();
        }

        /* JADX INFO: renamed from: z70.b$a$b, reason: collision with other inner class name */
        public static final class C0250b extends a {

            @NotNull
            public static final C0250b a = new C0250b();
        }

        public static final class c extends a {

            @NotNull
            public static final c a = new c();
        }

        public static final class d extends a {

            @NotNull
            public static final d a = new d();
        }

        public static final class e extends a {

            @NotNull
            public static final e a = new e();
        }

        public static final class f extends a {

            @NotNull
            public static final f a = new f();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(@Nullable Context context, @Nullable String str, @Nullable String str2) throws NoWhenBranchMatchedException {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863537560")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1863537560", new Object[]{this, str, str2, context})).booleanValue();
        }
        if (str.length() == 0 || context == null) {
            return false;
        }
        a aVarB = b(context, str);
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return Nav.d(context).z(str);
        }
        if (i.a(aVarB, a.d.a)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "313557955")) {
                iSurgeon2.surgeon$dispatch("313557955", new Object[]{this, supportFragmentManager, str2});
            } else {
                try {
                    o.b.b(str2).show(supportFragmentManager, "OrderBottomSheetDialogFragment");
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        } else if (i.a(aVarB, a.c.a)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "458555187")) {
                iSurgeon3.surgeon$dispatch("458555187", new Object[]{this, supportFragmentManager, str2});
            } else {
                try {
                    OrderOutStockPopupDialogFragment.g.c(str2).show(supportFragmentManager, "OrderOutStockPopupDialogFragment");
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
        } else if (i.a(aVarB, a.e.a)) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "2006687888")) {
                iSurgeon4.surgeon$dispatch("2006687888", new Object[]{this, supportFragmentManager, str2});
            } else {
                try {
                    OrderUsTaxDialogFragment.b.d(str2).show(supportFragmentManager, "OrderUsTaxDialogFragment");
                    Result.constructor-impl(l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
            }
        } else if (i.a(aVarB, a.f.a)) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-775284946")) {
                iSurgeon5.surgeon$dispatch("-775284946", new Object[]{this, supportFragmentManager, str2});
            } else {
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("om_data_for_dialog", str2);
                    z.f.c(bundle).show(supportFragmentManager, "OrderVatFeeDialogFragment");
                    Result.constructor-impl(l.a);
                } catch (Throwable th4) {
                    Result.constructor-impl(g.a(th4));
                }
            }
        } else {
            if (!i.a(aVarB, a.C0250b.a)) {
                if (i.a(aVarB, a.C0249a.a)) {
                    return Nav.d(context).z(str);
                }
                throw new NoWhenBranchMatchedException();
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "629827300")) {
                iSurgeon6.surgeon$dispatch("629827300", new Object[]{this, supportFragmentManager, str2});
            } else {
                try {
                    OrderAhePopDialogFragment.i.b(str2).show(supportFragmentManager, "OrderAhePopDialogFragment");
                    Result.constructor-impl(l.a);
                } catch (Throwable th5) {
                    Result.constructor-impl(g.a(th5));
                }
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final a b(@Nullable Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1295790848")) {
            return (a) iSurgeon.surgeon$dispatch("-1295790848", new Object[]{this, str, context});
        }
        if (str.length() == 0 || !(context instanceof FragmentActivity)) {
            return a.C0249a.a;
        }
        switch (str.hashCode()) {
            case -924031659:
                if (str.equals("aecmd://trade/order/outstock/popup")) {
                    return a.c.a;
                }
                break;
            case 202602189:
                if (str.equals("https://m.aliexpress.com/app/placeorder/popup/richtext.html")) {
                    return a.d.a;
                }
                break;
            case 729967061:
                if (str.equals("https://m.aliexpress.com/app/order/bottom/sheet.html")) {
                    return a.d.a;
                }
                break;
            case 920821787:
                if (str.equals("https://m.aliexpress.com/app/order/popup/tax_us.html")) {
                    return a.e.a;
                }
                break;
            case 1070807395:
                if (str.equals("aecmd://trade/order/ahepop")) {
                    return a.C0250b.a;
                }
                break;
            case 1543305878:
                if (str.equals("https://m.aliexpress.com/app/placeorder/popup/fee.html")) {
                    return a.f.a;
                }
                break;
        }
        return a.C0249a.a;
    }
}
