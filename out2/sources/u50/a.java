package u50;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import nf.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lu50/a;", "Lnf/e;", "<init>", "()V", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String b = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String c = InitSecurityBridge.BLANK_STRING;

    /* JADX INFO: renamed from: u50.a$a, reason: collision with other inner class name */
    public static final class C0212a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a;

        @Nullable
        public String b;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1047604417")) {
                return (a) iSurgeon.surgeon$dispatch("1047604417", new Object[]{this});
            }
            a aVar = new a();
            String str = this.a;
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            aVar.b = str;
            String str3 = this.b;
            if (str3 != null) {
                str2 = str3;
            }
            aVar.c = str2;
            return aVar;
        }

        @NotNull
        public final C0212a b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2022264382")) {
                return (C0212a) iSurgeon.surgeon$dispatch("2022264382", new Object[]{this, str});
            }
            this.b = str;
            return this;
        }

        @NotNull
        public final C0212a c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "668325698")) {
                return (C0212a) iSurgeon.surgeon$dispatch("668325698", new Object[]{this, str});
            }
            this.a = str;
            return this;
        }
    }

    public final float F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044756622")) {
            return ((Float) iSurgeon.surgeon$dispatch("-2044756622", new Object[]{this})).floatValue();
        }
        return 0.45f;
    }

    @NotNull
    public final String H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "677851877") ? (String) iSurgeon.surgeon$dispatch("677851877", new Object[]{this}) : this.b;
    }

    @NotNull
    public final View I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782098581")) {
            return (View) iSurgeon.surgeon$dispatch("1782098581", new Object[]{this});
        }
        Context contextRequireContext = requireContext();
        i.e(contextRequireContext, "requireContext()");
        AppCompatTextView appCompatTextView = new AppCompatTextView(contextRequireContext);
        appCompatTextView.setPadding(com.aliexpress.service.utils.a.a(contextRequireContext, 16.0f), 0, com.aliexpress.service.utils.a.a(contextRequireContext, 16.0f), 0);
        appCompatTextView.setTextSize(0, contextRequireContext.getResources().getDimension(2131165308));
        appCompatTextView.setTextColor(contextRequireContext.getResources().getColor(2131099803));
        appCompatTextView.setText(this.c);
        return appCompatTextView;
    }

    public final void J2(@NotNull FragmentManager fragmentManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82315400")) {
            iSurgeon.surgeon$dispatch("-82315400", new Object[]{this, fragmentManager});
            return;
        }
        b bVar = new b(fragmentManager);
        Fragment fragmentB = fragmentManager.B("daily_price_dialog");
        if (fragmentB != null) {
            bVar.i(fragmentB);
        }
        bVar.d((String) null);
        bVar.o(true);
        try {
            if (isAdded()) {
                dismissAllowingStateLoss();
            } else {
                showNow(fragmentManager, "daily_price_dialog");
            }
        } catch (Exception e) {
            e.toString();
        }
    }
}
