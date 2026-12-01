package com.aliexpress.android.home.base.lawfulpermission.ru;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import av0.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.addresscheck.AddressCheckLogic;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.MessageFormat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/home/base/lawfulpermission/ru/RuLawfulBanner;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lke/e;", "pageTrack", "Lkotlin/l;", "setPageTrackDelegate", "(Lke/e;)V", "Lcom/aliexpress/android/home/base/lawfulpermission/ru/LifecycleAdapter;", "b", "Lcom/aliexpress/android/home/base/lawfulpermission/ru/LifecycleAdapter;", "getLifecycleAdapter", "()Lcom/aliexpress/android/home/base/lawfulpermission/ru/LifecycleAdapter;", "lifecycleAdapter", "Companion", "a", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class RuLawfulBanner extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    public RelativeLayout a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LifecycleAdapter lifecycleAdapter;

    @NotNull
    public final e c;

    @Nullable
    public ke.e d;
    public boolean e;

    @NotNull
    public final RuLawfulBanner$receiver$1 f;

    /* JADX INFO: renamed from: com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner$receiver$1] */
    public RuLawfulBanner(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.lifecycleAdapter = new LifecycleAdapter();
        this.c = new e();
        this.f = new BroadcastReceiver() { // from class: com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner$receiver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "779719728")) {
                    iSurgeon.surgeon$dispatch("779719728", new Object[]{this, context2, intent});
                } else {
                    this.this$0.c.O0();
                }
            }
        };
        e(context);
    }

    public static void a(RuLawfulBanner ruLawfulBanner, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514014407")) {
            iSurgeon.surgeon$dispatch("514014407", new Object[]{ruLawfulBanner, view});
            return;
        }
        ke.e eVar = ruLawfulBanner.d;
        if (eVar != null) {
            ke.i.D(eVar.getPage(), "popup_close");
        }
        ruLawfulBanner.c.S0();
    }

    public static final /* synthetic */ long access$getDELAY_TO_FETCH$cp() {
        return 5000L;
    }

    public static final /* synthetic */ String access$getEVENT_AGREEMENT_LINK$cp() {
        return "popup_agreementlink";
    }

    public static final /* synthetic */ String access$getEVENT_CLOSE$cp() {
        return "popup_close";
    }

    public static final /* synthetic */ String access$getEVENT_EXPOSURE$cp() {
        return "popup_exposure";
    }

    public static final /* synthetic */ String access$getEVENT_PRIVACY_LINK$cp() {
        return "popup_privacylink";
    }

    public static final /* synthetic */ String access$getURL_PERSONAL_DATA$cp() {
        return "https://sell.aliexpress.com/ru/__pc/Zj6CxW2d6V.htm";
    }

    public static final /* synthetic */ String access$getURL_USER_AGREEMENT$cp() {
        return "https://sell.aliexpress.com/ru/__pc/bz78nPuHcW.htm";
    }

    public static final void access$handleUrlClicked(RuLawfulBanner ruLawfulBanner, String str) {
        String str2;
        ruLawfulBanner.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575485089")) {
            iSurgeon.surgeon$dispatch("1575485089", new Object[]{ruLawfulBanner, str});
            return;
        }
        ke.e eVar = ruLawfulBanner.d;
        if (eVar == null) {
            return;
        }
        if ("https://sell.aliexpress.com/ru/__pc/Zj6CxW2d6V.htm".equals(str)) {
            str2 = "popup_privacylink";
        } else {
            str2 = "https://sell.aliexpress.com/ru/__pc/bz78nPuHcW.htm".equals(str) ? "popup_agreementlink" : null;
        }
        if (str2 == null) {
            return;
        }
        ke.i.D(eVar.getPage(), str2);
    }

    public static final void access$onCreate(RuLawfulBanner ruLawfulBanner) {
        ruLawfulBanner.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827239684")) {
            iSurgeon.surgeon$dispatch("-1827239684", new Object[]{ruLawfulBanner});
        } else {
            ruLawfulBanner.c.P0().f(ruLawfulBanner.lifecycleAdapter, new com.alibaba.global.verifysdk.sms.b(ruLawfulBanner, 1));
            l2.a.b(ruLawfulBanner.getContext()).c(ruLawfulBanner.f, new IntentFilter(AddressCheckLogic.m.a()));
        }
    }

    public static final void access$onResume(RuLawfulBanner ruLawfulBanner) {
        ruLawfulBanner.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50284587")) {
            iSurgeon.surgeon$dispatch("50284587", new Object[]{ruLawfulBanner});
            return;
        }
        ruLawfulBanner.d();
        if (ruLawfulBanner.e) {
            return;
        }
        ruLawfulBanner.e = true;
        new Handler(Looper.getMainLooper()).postDelayed(new o(ruLawfulBanner, 1), 5000L);
    }

    public static void b(RuLawfulBanner ruLawfulBanner, Boolean bool) {
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481941223")) {
            iSurgeon.surgeon$dispatch("-1481941223", new Object[]{ruLawfulBanner, bool});
            return;
        }
        if (bool == null) {
            return;
        }
        if (!bool.booleanValue()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-714978231")) {
                iSurgeon2.surgeon$dispatch("-714978231", new Object[]{ruLawfulBanner});
                return;
            }
            RelativeLayout relativeLayout = ruLawfulBanner.a;
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(8);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1605398290")) {
            iSurgeon3.surgeon$dispatch("-1605398290", new Object[]{ruLawfulBanner});
            return;
        }
        if (ruLawfulBanner.a == null) {
            View viewInflate = LayoutInflater.from(ruLawfulBanner.getContext()).inflate(2131559543, (ViewGroup) ruLawfulBanner, true);
            ruLawfulBanner.a = (RelativeLayout) viewInflate.findViewById(2131366047);
            TextView textView = (TextView) viewInflate.findViewById(2131367211);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "23866885")) {
                charSequence = (CharSequence) iSurgeon4.surgeon$dispatch("23866885", new Object[]{ruLawfulBanner});
            } else {
                try {
                    Spanned spannedFromHtml = Html.fromHtml(MessageFormat.format(ruLawfulBanner.getContext().getResources().getString(2131889278), "https://sell.aliexpress.com/ru/__pc/Zj6CxW2d6V.htm", "https://sell.aliexpress.com/ru/__pc/bz78nPuHcW.htm"));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class);
                    i.e(uRLSpanArr, "urls");
                    int length = uRLSpanArr.length;
                    int i = 0;
                    while (i < length) {
                        URLSpan uRLSpan = uRLSpanArr[i];
                        i++;
                        int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                        int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                        spannableStringBuilder.removeSpan(uRLSpan);
                        spannableStringBuilder.setSpan(new a(ruLawfulBanner, uRLSpan), spanStart, spanEnd, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception e) {
                    e.printStackTrace();
                    charSequence = InitSecurityBridge.BLANK_STRING;
                }
            }
            textView.setText(charSequence);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            l lVar = l.a;
            ((ImageView) viewInflate.findViewById(2131364161)).setOnClickListener(new k(ruLawfulBanner, 2));
        }
        RelativeLayout relativeLayout2 = ruLawfulBanner.a;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        ruLawfulBanner.d();
    }

    public static void c(RuLawfulBanner ruLawfulBanner) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929211284")) {
            iSurgeon.surgeon$dispatch("-929211284", new Object[]{ruLawfulBanner});
        } else {
            ruLawfulBanner.c.O0();
        }
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122815820")) {
            iSurgeon.surgeon$dispatch("-1122815820", new Object[]{this});
        }
    }

    public final void d() {
        RelativeLayout relativeLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-163436650")) {
            iSurgeon.surgeon$dispatch("-163436650", new Object[]{this});
            return;
        }
        ke.e eVar = this.d;
        if (eVar != null && (relativeLayout = this.a) != null && relativeLayout.getVisibility() == 0 && getLifecycleAdapter().getLifecycle().b().isAtLeast(Lifecycle.State.RESUMED)) {
            ke.i.f(eVar.getPage(), "popup_exposure", (Map) null);
        }
    }

    public final void e(final Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441765659")) {
            iSurgeon.surgeon$dispatch("441765659", new Object[]{this, context, null, 0});
        } else if (x40.e.a.s()) {
            LifecycleAdapter lifecycleAdapter = this.lifecycleAdapter;
            lifecycleAdapter.a();
            lifecycleAdapter.getLifecycle().a(new androidx.lifecycle.i() { // from class: com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner$initView$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void onCreate(@NotNull x xVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-567239395")) {
                        iSurgeon2.surgeon$dispatch("-567239395", new Object[]{this, xVar});
                    } else {
                        RuLawfulBanner.access$onCreate(this.a);
                    }
                }

                public final void onDestroy(@NotNull x xVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2053521687")) {
                        iSurgeon2.surgeon$dispatch("-2053521687", new Object[]{this, xVar});
                        return;
                    }
                    l2.a aVarB = l2.a.b(context);
                    RuLawfulBanner ruLawfulBanner = this.a;
                    aVarB.e(ruLawfulBanner.f);
                    ruLawfulBanner.getLifecycleAdapter().getLifecycle().c(this);
                }

                public final void onPause(@NotNull x xVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1658603941")) {
                        iSurgeon2.surgeon$dispatch("1658603941", new Object[]{this, xVar});
                    }
                }

                public final void onResume(@NotNull x xVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1477257330")) {
                        iSurgeon2.surgeon$dispatch("-1477257330", new Object[]{this, xVar});
                    } else {
                        RuLawfulBanner.access$onResume(this.a);
                    }
                }

                public final void onStart(@NotNull x xVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "311473937")) {
                        iSurgeon2.surgeon$dispatch("311473937", new Object[]{this, xVar});
                    }
                }

                public final void onStop(@NotNull x xVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1040714269")) {
                        iSurgeon2.surgeon$dispatch("-1040714269", new Object[]{this, xVar});
                    }
                }
            });
        }
    }

    @NotNull
    public final LifecycleAdapter getLifecycleAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-923634304") ? (LifecycleAdapter) iSurgeon.surgeon$dispatch("-923634304", new Object[]{this}) : this.lifecycleAdapter;
    }

    public final void setPageTrackDelegate(@NotNull ke.e pageTrack) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957447403")) {
            iSurgeon.surgeon$dispatch("-957447403", new Object[]{this, pageTrack});
        } else {
            i.f(pageTrack, "pageTrack");
            this.d = pageTrack;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner$receiver$1] */
    public RuLawfulBanner(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        i.f(attributeSet, "attrs");
        this.lifecycleAdapter = new LifecycleAdapter();
        this.c = new e();
        this.f = new BroadcastReceiver() { // from class: com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner$receiver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "779719728")) {
                    iSurgeon.surgeon$dispatch("779719728", new Object[]{this, context2, intent});
                } else {
                    this.this$0.c.O0();
                }
            }
        };
        e(context);
        ke.i.u("ru_lawful_permission_run", i0.k(new Pair[]{new Pair("enableOffline", String.valueOf(x40.e.a.s()))}));
    }
}
