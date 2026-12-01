package com.aliexpress.android.moduleaisku.ui.component;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/a;", "Lnf/e;", "<init>", "()V", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends nf.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String b = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String c = InitSecurityBridge.BLANK_STRING;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaisku.ui.component.a$a, reason: collision with other inner class name */
    public static final class C0068a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a;

        @Nullable
        public String b;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "346807104")) {
                return (a) iSurgeon.surgeon$dispatch("346807104", new Object[]{this});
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
        public final C0068a b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1473250517")) {
                return (C0068a) iSurgeon.surgeon$dispatch("1473250517", new Object[]{this, str});
            }
            this.b = str;
            return this;
        }

        @NotNull
        public final C0068a c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-352271535")) {
                return (C0068a) iSurgeon.surgeon$dispatch("-352271535", new Object[]{this, str});
            }
            this.a = str;
            return this;
        }
    }

    public final float F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609526199")) {
            return ((Float) iSurgeon.surgeon$dispatch("609526199", new Object[]{this})).floatValue();
        }
        return 0.45f;
    }

    @NotNull
    public final String H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "427026112") ? (String) iSurgeon.surgeon$dispatch("427026112", new Object[]{this}) : this.b;
    }

    @NotNull
    public final View I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012008358")) {
            return (View) iSurgeon.surgeon$dispatch("-1012008358", new Object[]{this});
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        AppCompatTextView appCompatTextView = new AppCompatTextView(contextRequireContext);
        appCompatTextView.setPadding(com.aliexpress.service.utils.a.a(contextRequireContext, 16.0f), 0, com.aliexpress.service.utils.a.a(contextRequireContext, 16.0f), 0);
        appCompatTextView.setTextSize(0, contextRequireContext.getResources().getDimension(2131165308));
        appCompatTextView.setTextColor(contextRequireContext.getResources().getColor(2131099803));
        appCompatTextView.setText(this.c);
        return appCompatTextView;
    }

    public final void J2(@NotNull FragmentManager fragmentManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465438253")) {
            iSurgeon.surgeon$dispatch("-1465438253", new Object[]{this, fragmentManager});
            return;
        }
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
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
