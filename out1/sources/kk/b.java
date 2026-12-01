package kk;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.h1;
import com.alibaba.global.payment.ui.widgets.PaymentMethodItemView$addFoldCard$1$1$1;
import com.alibaba.global.payment.ui.widgets.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentHalfDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentHalfDialog.kt\ncom/alibaba/global/payment/ui/dialog/PaymentHalfDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1#2:59\n1855#3,2:60\n*S KotlinDebug\n*F\n+ 1 PaymentHalfDialog.kt\ncom/alibaba/global/payment/ui/dialog/PaymentHalfDialog\n*L\n44#1:60,2\n*E\n"})
public final class b extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f14473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public PaymentMethodItemView$addFoldCard$1$1$1 f14475c;

    public static void a(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780608954")) {
            iSurgeon.surgeon$dispatch("1780608954", new Object[]{bVar, view});
        } else {
            bVar.cancel();
        }
    }

    public final void b(@Nullable PaymentMethodItemView$addFoldCard$1$1$1 paymentMethodItemView$addFoldCard$1$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607659802")) {
            iSurgeon.surgeon$dispatch("607659802", new Object[]{this, paymentMethodItemView$addFoldCard$1$1$1});
        } else {
            this.f14475c = paymentMethodItemView$addFoldCard$1$1$1;
        }
    }

    public final void c(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115784307")) {
            iSurgeon.surgeon$dispatch("-115784307", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f14474b = i10;
        }
    }

    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227174665")) {
            iSurgeon.surgeon$dispatch("-1227174665", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.f14473a = str;
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(@Nullable Bundle bundle) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141394476")) {
            iSurgeon.surgeon$dispatch("141394476", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131560352);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1044939628")) {
            iSurgeon2.surgeon$dispatch("1044939628", new Object[]{this});
        } else {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(80);
            }
            if (window != null) {
                window.setWindowAnimations(2131951696);
            }
            if (window != null) {
                window.setLayout(-1, this.f14474b);
            }
        }
        Window window2 = getWindow();
        if (window2 != null) {
            h1.a(window2, false);
        }
        View viewFindViewById = findViewById(2131363744);
        if (viewFindViewById != null) {
            com.alibaba.global.payment.ui.edge.a.d(viewFindViewById);
        }
        ((TextView) findViewById(2131368062)).setText(this.f14473a);
        ((ImageView) findViewById(2131364161)).setOnClickListener(new o(this, 3));
        LinearLayout linearLayout = (LinearLayout) findViewById(2131364635);
        linearLayout.removeAllViews();
        PaymentMethodItemView$addFoldCard$1$1$1 paymentMethodItemView$addFoldCard$1$1$1 = this.f14475c;
        if (paymentMethodItemView$addFoldCard$1$1$1 == null || (list = (List) paymentMethodItemView$addFoldCard$1$1$1.invoke()) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linearLayout.addView((View) it.next());
        }
    }
}
