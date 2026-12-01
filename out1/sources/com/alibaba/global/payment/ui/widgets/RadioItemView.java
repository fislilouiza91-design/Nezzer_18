package com.alibaba.global.payment.ui.widgets;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.front.ChosenChannel;
import com.alibaba.global.payment.sdk.pojo.HelpMessage;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.pojo.Icon;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.RightTip;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;
import com.facebook.login.widget.ToolTipPopup;
import com.google.android.flexbox.FlexboxLayout;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 &2\u00020\u0001:\u0003 '(B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u001b\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/RadioItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "Landroid/view/View;", "view", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILandroid/view/View;)V", "layoutResId", "(Landroid/content/Context;I)V", "Lcom/alibaba/global/payment/sdk/pojo/RadioItem;", "radioItem", "Lkotlin/l;", "bindData", "(Lcom/alibaba/global/payment/sdk/pojo/RadioItem;)V", "Lcom/alibaba/global/payment/ui/widgets/RadioItemView$c;", "listener", "setItemClickListener", "(Lcom/alibaba/global/payment/ui/widgets/RadioItemView$c;)V", CodeInputView.EMPTY_TEXT, "size", "parseColor", "setTitleStyle", "(FI)V", CodeInputView.EMPTY_TEXT, "enable", "shouldEnableCheckMode", "(Z)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "Companion", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRadioItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioItemView.kt\ncom/alibaba/global/payment/ui/widgets/RadioItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,628:1\n1#2:629\n1855#3,2:630\n*S KotlinDebug\n*F\n+ 1 RadioItemView.kt\ncom/alibaba/global/payment/ui/widgets/RadioItemView\n*L\n352#1:630,2\n*E\n"})
public final class RadioItemView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ImageView f12165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final TextView f12166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ImageView f12167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final FlexboxLayout f12168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final ViewGroup f12169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final RadioButton f12170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final TextView f12171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final View f12172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final View f12173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final LinearLayout f12174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final LinearLayout f12175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final LinearLayout f12176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final View f12177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final View f12178p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final View f12179q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final ImageView f12180r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final TextView f12181s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public RadioItem f12182t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public c f12183u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1 f12184v;

    /* JADX INFO: renamed from: com.alibaba.global.payment.ui.widgets.RadioItemView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-863754917")) {
                iSurgeon.surgeon$dispatch("-863754917", new Object[]{view});
            }
        }

        @JvmStatic
        public final void b(@Nullable Context context, @Nullable RightTip rightTip) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1112970164")) {
                iSurgeon.surgeon$dispatch("-1112970164", new Object[]{this, context, rightTip});
                return;
            }
            if (context == null || rightTip == null) {
                return;
            }
            String title = rightTip.getTitle();
            String str = CodeInputView.EMPTY_TEXT;
            if (title == null) {
                title = CodeInputView.EMPTY_TEXT;
            }
            String content = rightTip.getContent();
            if (content != null) {
                str = content;
            }
            String btnText = rightTip.getBtnText();
            if (btnText == null) {
                btnText = context.getString(2131890286);
                kotlin.jvm.internal.i.e(btnText, "context.getString(R.string.pmt_pay_got_it_text)");
            }
            u1.a aVar = new u1.a();
            aVar.f12473c = 80;
            aVar.f12471a = context;
            aVar.f12480j = new u1(context, 2131953206);
            View viewInflate = LayoutInflater.from(context).inflate(2131560396, (ViewGroup) null);
            aVar.f12472b = viewInflate;
            aVar.f12474d = (TextView) viewInflate.findViewById(2131363112);
            aVar.f12475e = (ImageView) viewInflate.findViewById(2131363097);
            aVar.f12476f = (TextView) viewInflate.findViewById(2131363105);
            aVar.f12478h = (Button) viewInflate.findViewById(2131363094);
            aVar.f12477g = (Button) viewInflate.findViewById(2131363095);
            u1 u1VarA = aVar.b().e(title).c(str).d(btnText, new i1()).a();
            kotlin.jvm.internal.i.e(u1VarA, "Builder(context, R.style…                .create()");
            u1VarA.show();
        }
    }

    public static final class b extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final RadioItemView$getTitle$1$1 f12185a;

        public b(@NotNull RadioItemView$getTitle$1$1 radioItemView$getTitle$1$1) {
            this.f12185a = radioItemView$getTitle$1$1;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-295844449")) {
                iSurgeon.surgeon$dispatch("-295844449", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "widget");
                invoke();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "220642936")) {
                iSurgeon.surgeon$dispatch("220642936", new Object[]{this, textPaint});
            } else {
                kotlin.jvm.internal.i.f(textPaint, "ds");
                textPaint.setColor(textPaint.linkColor);
            }
        }
    }

    public interface c {

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static boolean a(@NotNull RadioSelectListView.b bVar, @NotNull RadioItem radioItem, @Nullable IconTextData iconTextData, @NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-164520517")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-164520517", new Object[]{bVar, radioItem, iconTextData, str})).booleanValue();
                }
                kotlin.jvm.internal.i.f(radioItem, "item");
                return false;
            }
        }

        void a(@NotNull RadioItem radioItem);

        boolean b(@NotNull RadioItem radioItem, @Nullable IconTextData iconTextData, @NotNull String str);

        void c(@Nullable Context context, @NotNull RadioItem radioItem);

        void d(@NotNull RadioItem radioItem, @Nullable RadioItem radioItem2);

        void e(boolean z10, @NotNull RadioItem radioItem, @Nullable Context context);

        void f(@Nullable RadioItem radioItem);

        void g(@NotNull IconTextData iconTextData, @NotNull RadioItem radioItem, @Nullable Context context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RadioItemView(@NotNull Context context) {
        this(context, null, 0, null, 14, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(RadioItem radioItem, RadioItemView radioItemView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804763704")) {
            iSurgeon.surgeon$dispatch("-804763704", new Object[]{radioItem, radioItemView, view});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "$item");
        kotlin.jvm.internal.i.f(radioItemView, "this$0");
        com.alibaba.global.payment.sdk.util.q.c(radioItem.getUt(), "Item", null);
        c cVar = radioItemView.f12183u;
        if (cVar != null) {
            RadioItem radioItem2 = radioItemView.f12182t;
            kotlin.jvm.internal.i.c(radioItem2);
            cVar.d(radioItem2, radioItem);
        }
    }

    public static void b(View view, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470717261")) {
            iSurgeon.surgeon$dispatch("470717261", new Object[]{view, Boolean.valueOf(z10)});
        } else if (z10 && (view.getContext() instanceof Activity)) {
            Context context = view.getContext();
            kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
            com.alibaba.global.payment.sdk.util.h.d((Activity) context, view);
        }
    }

    public static void c(RadioItem radioItem, RadioItemView radioItemView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373846903")) {
            iSurgeon.surgeon$dispatch("-373846903", new Object[]{radioItem, radioItemView, view});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "$item");
        kotlin.jvm.internal.i.f(radioItemView, "this$0");
        com.alibaba.global.payment.sdk.util.q.c(radioItem.getUt(), "ItemIcon", null);
        c cVar = radioItemView.f12183u;
        if (cVar != null) {
            cVar.f(radioItem);
        }
    }

    public static void d(RadioItemView radioItemView, CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132830056")) {
            iSurgeon.surgeon$dispatch("-2132830056", new Object[]{radioItemView, compoundButton, Boolean.valueOf(z10)});
            return;
        }
        c cVar = radioItemView.f12183u;
        if (cVar != null) {
            RadioItem radioItem = radioItemView.f12182t;
            kotlin.jvm.internal.i.c(radioItem);
            cVar.e(z10, radioItem, radioItemView.getContext());
        }
    }

    public static void e(CheckBox checkBox, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805977128")) {
            iSurgeon.surgeon$dispatch("-1805977128", new Object[]{checkBox, view});
        } else {
            checkBox.toggle();
        }
    }

    public static void f(RadioItemView radioItemView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001960713")) {
            iSurgeon.surgeon$dispatch("-1001960713", new Object[]{radioItemView, view});
            return;
        }
        Companion companion = INSTANCE;
        Context context = radioItemView.getContext();
        RadioItem radioItem = radioItemView.f12182t;
        companion.b(context, radioItem != null ? radioItem.getRightTip() : null);
    }

    public static void g(RadioItemView radioItemView, View view) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-106211303")) {
            iSurgeon.surgeon$dispatch("-106211303", new Object[]{radioItemView, view});
            return;
        }
        RadioItem radioItem = radioItemView.f12182t;
        if (radioItem != null && radioItemView.n() && radioItemView.m() && (cVar = radioItemView.f12183u) != null) {
            cVar.d(radioItem, null);
        }
    }

    public static boolean h(RadioItemView radioItemView, IconTextData iconTextData, String str) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723163697")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("723163697", new Object[]{radioItemView, iconTextData, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(radioItemView, "this$0");
        kotlin.jvm.internal.i.f(iconTextData, "$iconTextData");
        RadioItem radioItem = radioItemView.f12182t;
        if (radioItem == null || (cVar = radioItemView.f12183u) == null) {
            return false;
        }
        return cVar.b(radioItem, iconTextData, str);
    }

    public static void i(RadioItem radioItem, RadioItemView radioItemView, View view) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487986699")) {
            iSurgeon.surgeon$dispatch("487986699", new Object[]{radioItem, radioItemView, view});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "$item");
        kotlin.jvm.internal.i.f(radioItemView, "this$0");
        List<ChosenChannel.Information> listInformationsWithCompt = radioItem.informationsWithCompt();
        if (listInformationsWithCompt == null || true != (!listInformationsWithCompt.isEmpty()) || (cVar = radioItemView.f12183u) == null) {
            return;
        }
        RadioItem radioItem2 = new RadioItem();
        radioItem2.setHelpIconTip(listInformationsWithCompt.get(0).helpIconTip);
        cVar.c(radioItemView.getContext(), radioItem2);
    }

    public static void j(RadioItemView radioItemView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516160681")) {
            iSurgeon.surgeon$dispatch("-1516160681", new Object[]{radioItemView, view});
            return;
        }
        c cVar = radioItemView.f12183u;
        if (cVar != null) {
            RadioItem radioItem = radioItemView.f12182t;
            kotlin.jvm.internal.i.c(radioItem);
            cVar.c(radioItemView.getContext(), radioItem);
        }
    }

    public static void k(RadioItemView radioItemView, IconTextData iconTextData, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224184496")) {
            iSurgeon.surgeon$dispatch("-1224184496", new Object[]{radioItemView, iconTextData, view});
            return;
        }
        kotlin.jvm.internal.i.f(radioItemView, "this$0");
        kotlin.jvm.internal.i.f(iconTextData, "$iconTextData");
        c cVar = radioItemView.f12183u;
        if (cVar != null) {
            RadioItem radioItem = radioItemView.f12182t;
            kotlin.jvm.internal.i.c(radioItem);
            cVar.g(iconTextData, radioItem, radioItemView.getContext());
        }
    }

    @JvmStatic
    public static final void showTipDialog(@Nullable Context context, @Nullable RightTip rightTip) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227660668")) {
            iSurgeon.surgeon$dispatch("-1227660668", new Object[]{context, rightTip});
        } else {
            INSTANCE.b(context, rightTip);
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x039e  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:270:0x0511  */
    /* JADX WARN: Code duplicated, block: B:272:0x051b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0527  */
    /* JADX WARN: Code duplicated, block: B:276:0x0530 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x0533  */
    /* JADX WARN: Code duplicated, block: B:329:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:332:0x060d A[Catch: all -> 0x062e, TryCatch #5 {all -> 0x062e, blocks: (B:330:0x0608, B:332:0x060d, B:338:0x0620, B:340:0x0624, B:343:0x0630, B:345:0x0637, B:347:0x063b, B:351:0x064e, B:337:0x061a, B:350:0x0649), top: B:367:0x0608 }] */
    /* JADX WARN: Code duplicated, block: B:334:0x0613  */
    /* JADX WARN: Code duplicated, block: B:349:0x0648  */
    /* JADX WARN: Code duplicated, block: B:350:0x0649 A[Catch: all -> 0x062e, TryCatch #5 {all -> 0x062e, blocks: (B:330:0x0608, B:332:0x060d, B:338:0x0620, B:340:0x0624, B:343:0x0630, B:345:0x0637, B:347:0x063b, B:351:0x064e, B:337:0x061a, B:350:0x0649), top: B:367:0x0608 }] */
    /* JADX WARN: Code duplicated, block: B:357:0x0660  */
    /* JADX WARN: Code duplicated, block: B:367:0x0608 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.alibaba.global.payment.sdk.pojo.HelpMessage] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.alibaba.global.payment.ui.widgets.RadioItemView$getTitle$1$1] */
    /* JADX WARN: Type inference failed for: r4v19, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v56 */
    public final void bindData(@NotNull final RadioItem radioItem) {
        LinearLayout linearLayout;
        Object layoutParams;
        RadioItem radioItem2;
        ?? rightIcon;
        ?? r1;
        Drawable background;
        HelpMessage helpMessage;
        int i10;
        LinearLayout linearLayout2;
        List<RadioItem> list;
        ISurgeon iSurgeon;
        List<RadioItem> list2;
        int i11;
        View view;
        TextView textView;
        CharSequence title;
        String string;
        LinearLayout linearLayout3 = this.f12176n;
        ViewGroup viewGroup = this.f12169g;
        LinearLayout linearLayout4 = this.f12175m;
        LinearLayout linearLayout5 = this.f12174l;
        ImageView imageView = this.f12180r;
        TextView textView2 = this.f12166d;
        ImageView imageView2 = this.f12165c;
        ImageView imageView3 = this.f12167e;
        RadioButton radioButton = this.f12170h;
        FlexboxLayout flexboxLayout = this.f12168f;
        TextView textView3 = this.f12181s;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1228317222")) {
            iSurgeon2.surgeon$dispatch("1228317222", new Object[]{this, radioItem});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "radioItem");
        this.f12182t = radioItem;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1556657734")) {
            iSurgeon3.surgeon$dispatch("-1556657734", new Object[]{this, radioItem});
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "526527155")) {
            iSurgeon4.surgeon$dispatch("526527155", new Object[]{this, radioItem});
        } else {
            List<String> list3 = radioItem.iconList;
            if (list3 != null && true == (!list3.isEmpty())) {
                List<String> list4 = radioItem.iconList;
                kotlin.jvm.internal.i.c(list4);
                String str = (String) kotlin.collections.y.G(list4);
                if (!TextUtils.isEmpty(str)) {
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    o(imageView2, str);
                } else if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            } else if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1917368394")) {
            iSurgeon5.surgeon$dispatch("-1917368394", new Object[]{this, radioItem});
            linearLayout = linearLayout5;
        } else {
            List<String> list5 = radioItem.btmIconList;
            if (list5 == null || list5.isEmpty()) {
                linearLayout = linearLayout5;
                if (flexboxLayout != null) {
                    flexboxLayout.setVisibility(8);
                }
            } else {
                List<String> list6 = radioItem.btmIconList;
                kotlin.jvm.internal.i.c(list6);
                List<String> list7 = radioItem.btmIconList;
                kotlin.jvm.internal.i.c(list7);
                int size = list7.size();
                int size2 = this.f12164b;
                if (size <= size2) {
                    List<String> list8 = radioItem.btmIconList;
                    kotlin.jvm.internal.i.c(list8);
                    size2 = list8.size();
                }
                List<String> listSubList = list6.subList(0, size2);
                if (listSubList.isEmpty()) {
                    linearLayout = linearLayout5;
                    if (flexboxLayout != null) {
                        flexboxLayout.setVisibility(8);
                    }
                } else {
                    if (flexboxLayout != null) {
                        flexboxLayout.setVisibility(0);
                    }
                    int flexItemCount = flexboxLayout != null ? flexboxLayout.getFlexItemCount() : 0;
                    if (flexItemCount >= listSubList.size()) {
                        for (int size3 = listSubList.size(); size3 < flexItemCount; size3++) {
                            View flexItemAt = flexboxLayout != null ? flexboxLayout.getFlexItemAt(size3) : null;
                            if (flexItemAt != null) {
                                flexItemAt.setVisibility(8);
                            }
                        }
                    } else {
                        boolean z10 = true;
                        int size4 = listSubList.size();
                        while (flexItemCount < size4) {
                            int i12 = size4;
                            int i13 = flexItemCount;
                            ImageView imageView4 = new ImageView(getContext(), null);
                            imageView4.setAdjustViewBounds(z10);
                            imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            Context context = getContext();
                            kotlin.jvm.internal.i.e(context, "context");
                            LinearLayout linearLayout6 = linearLayout5;
                            FlexboxLayout.LayoutParams layoutParams2 = new FlexboxLayout.LayoutParams(-2, com.alibaba.global.payment.sdk.util.h.a(context, 16.0f));
                            if (i13 > 0) {
                                Context context2 = getContext();
                                kotlin.jvm.internal.i.e(context2, "context");
                                layoutParams2.setMarginStart(com.alibaba.global.payment.sdk.util.h.a(context2, 6.0f));
                            }
                            if (flexboxLayout != null) {
                                flexboxLayout.addView(imageView4, layoutParams2);
                            }
                            flexItemCount = i13 + 1;
                            size4 = i12;
                            linearLayout5 = linearLayout6;
                            z10 = true;
                        }
                    }
                    linearLayout = linearLayout5;
                    int size5 = listSubList.size();
                    for (int i14 = 0; i14 < size5; i14++) {
                        View flexItemAt2 = flexboxLayout != null ? flexboxLayout.getFlexItemAt(i14) : null;
                        if (flexItemAt2 instanceof ImageView) {
                            o((ImageView) flexItemAt2, listSubList.get(i14));
                        }
                    }
                }
            }
        }
        if (textView2 != null) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1564739047")) {
                title = (CharSequence) iSurgeon6.surgeon$dispatch("-1564739047", new Object[]{this, radioItem});
            } else {
                try {
                    String string2 = JSON.parseObject(radioItem.getExtAttributes()).getString("balance");
                    if (!TextUtils.isEmpty(string2)) {
                        title = String.format("%s %s", Arrays.copyOf(new Object[]{radioItem.getTitle(), string2}, 2));
                    } else if (radioItem.getShowEdit()) {
                        String title2 = getContext().getResources().getConfiguration().getLayoutDirection() == 1 ? "\u200e" + radioItem.getTitle() : radioItem.getTitle();
                        RadioItem.EditActionInfo editActionInfo = radioItem.editActionInfo;
                        if (editActionInfo == null || (string = editActionInfo.editText) == null) {
                            string = getContext().getResources().getString(2131887783);
                        }
                        kotlin.jvm.internal.i.e(string, "data.editActionInfo?.edi….getString(R.string.edit)");
                        SpannableString spannableString = new SpannableString(title2 + ' ' + string);
                        spannableString.setSpan(new b(new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.RadioItemView$getTitle$1$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m233invoke();
                                return kotlin.l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m233invoke() {
                                ISurgeon iSurgeon7 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon7, "1301390618")) {
                                    iSurgeon7.surgeon$dispatch("1301390618", new Object[]{this});
                                    return;
                                }
                                RadioItemView.c cVar = this.this$0.f12183u;
                                if (cVar != null) {
                                    cVar.a(radioItem);
                                }
                            }
                        }), title2 != null ? title2.length() : 0, spannableString.length(), 33);
                        if (textView2 != null) {
                            textView2.setMovementMethod(LinkMovementMethod.getInstance());
                        }
                        title = spannableString;
                    } else {
                        Result.constructor-impl(kotlin.l.a);
                        title = radioItem.getTitle();
                    }
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
            textView2.setText(title);
        }
        if ("KR".equals(radioItem.getRadioStyle())) {
            if (radioButton != null) {
                radioButton.setBackground(ContextCompat.c.b(getContext(), 2131233631));
            }
        } else if (radioButton != null) {
            radioButton.setBackground(ContextCompat.c.b(getContext(), 2131233629));
        }
        boolean zB = j1.b(radioItem);
        if (radioButton != null) {
            radioButton.setChecked(zB);
        }
        boolean zN = n();
        boolean zM = m();
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1470899729")) {
            iSurgeon7.surgeon$dispatch("1470899729", new Object[]{this, Boolean.valueOf(zN), Boolean.valueOf(zM)});
        } else if (zN) {
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(2131100245));
            }
            if (viewGroup != null) {
                viewGroup.setEnabled(zM);
            }
            if (radioButton != null) {
                radioButton.setEnabled(zM);
            }
        } else {
            if (viewGroup != null) {
                viewGroup.setEnabled(false);
            }
            if (radioButton != null) {
                radioButton.setEnabled(false);
            }
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(2131100255));
            }
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "1584799447")) {
            iSurgeon8.surgeon$dispatch("1584799447", new Object[]{this});
            layoutParams = null;
        } else {
            RadioItem radioItem3 = this.f12182t;
            if (TextUtils.isEmpty(radioItem3 != null ? radioItem3.getRightIcon() : null)) {
                layoutParams = null;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
            } else {
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                if (!n()) {
                    if (imageView3 != null) {
                        layoutParams = null;
                        imageView3.setOnClickListener(null);
                    }
                    radioItem2 = this.f12182t;
                    if (radioItem2 != null) {
                        rightIcon = radioItem2.getRightIcon();
                    } else {
                        rightIcon = layoutParams;
                    }
                    o(imageView3, rightIcon);
                } else if (imageView3 != null) {
                    imageView3.setOnClickListener(new aa0.e0(this, 1));
                }
                layoutParams = null;
                radioItem2 = this.f12182t;
                if (radioItem2 != null) {
                    rightIcon = radioItem2.getRightIcon();
                } else {
                    rightIcon = layoutParams;
                }
                o(imageView3, rightIcon);
            }
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "538130394")) {
            iSurgeon9.surgeon$dispatch("538130394", new Object[]{this});
        } else {
            RadioItem radioItem4 = this.f12182t;
            if (radioItem4 != null) {
                helpMessage = radioItem4.getHelpMessage();
            } else {
                r1 = layoutParams;
            }
            if (r1 != 0 && !TextUtils.isEmpty(r1.getHelpMessageContent())) {
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                if (textView3 != null) {
                    textView3.setText(r1.getHelpMessageContent());
                }
                if (!TextUtils.isEmpty(r1.getHelpMessageBgColor())) {
                    try {
                        int color = Color.parseColor(r1.getHelpMessageBgColor());
                        Object objMutate = (textView3 == null || (background = textView3.getBackground()) == null) ? layoutParams : background.mutate();
                        if (objMutate instanceof GradientDrawable) {
                            ((GradientDrawable) objMutate).setColor(color);
                        } else if (textView3 != null) {
                            textView3.setBackgroundColor(color);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (!TextUtils.isEmpty(r1.getHelpMessageContentColor())) {
                    try {
                        int color2 = Color.parseColor(r1.getHelpMessageContentColor());
                        if (textView3 != null) {
                            textView3.setTextColor(color2);
                        }
                    } catch (Exception unused2) {
                    }
                }
            } else if (textView3 != null) {
                textView3.setVisibility(8);
            }
            RadioItem radioItem5 = this.f12182t;
            if (!TextUtils.isEmpty(radioItem5 != null ? radioItem5.getHelpIconImage() : layoutParams)) {
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (imageView != null) {
                    imageView.setOnClickListener(new cm0.c(this, 1));
                }
                RadioItem radioItem6 = this.f12182t;
                o(imageView, radioItem6 != null ? radioItem6.getHelpIconImage() : layoutParams);
            } else if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-2021070953")) {
            iSurgeon10.surgeon$dispatch("-2021070953", new Object[]{this});
        } else {
            final CheckBox checkBox = (CheckBox) findViewById(2131365677);
            ?? r6 = (TextView) findViewById(2131362343);
            if (j1.b(this.f12182t)) {
                RadioItem radioItem7 = this.f12182t;
                if (TextUtils.isEmpty(radioItem7 != null ? radioItem7.getBindPaymentMethodDesc() : layoutParams)) {
                    checkBox.setVisibility(8);
                    r6.setVisibility(8);
                    if (textView3 != null) {
                        layoutParams = textView3.getLayoutParams();
                    }
                    if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                        ((ConstraintLayout.LayoutParams) layoutParams).L = android.taobao.windvane.cache.b.d(200);
                    } else if (textView3 != null) {
                        textView3.setMaxWidth(android.taobao.windvane.cache.b.d(200));
                    }
                } else {
                    checkBox.setVisibility(0);
                    r6.setVisibility(0);
                    RadioItem radioItem8 = this.f12182t;
                    r6.setText(radioItem8 != null ? radioItem8.getBindPaymentMethodDesc() : layoutParams);
                    RadioItem radioItem9 = this.f12182t;
                    checkBox.setChecked(radioItem9 != null && true == radioItem9.getBindPaymentMethod());
                    final int i15 = 0;
                    r6.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.d1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            switch (i15) {
                                case 0:
                                    RadioItemView.e((CheckBox) checkBox, view2);
                                    break;
                                case 1:
                                    AEFrontPaymentTestFragment.R2((AEFrontPaymentTestFragment) checkBox, view2);
                                    break;
                                case 2:
                                    ToolTipPopup toolTipPopup = (ToolTipPopup) checkBox;
                                    if (!dh1.a.b(ToolTipPopup.class)) {
                                        try {
                                            kotlin.jvm.internal.i.f(toolTipPopup, "this$0");
                                            toolTipPopup.a();
                                        } catch (Throwable th3) {
                                            dh1.a.a(ToolTipPopup.class, th3);
                                            return;
                                        }
                                        break;
                                    }
                                    break;
                                case 3:
                                    BaseBonusListFragment.M2((BaseBonusListFragment) checkBox, view2);
                                    break;
                                default:
                                    SkyPasskeyCreateAccountFragment.W2((SkyPasskeyCreateAccountFragment) checkBox, view2);
                                    break;
                            }
                        }
                    });
                    checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.global.payment.ui.widgets.e1
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                            RadioItemView.d(this.f12334a, compoundButton, z11);
                        }
                    });
                    if (textView3 != null) {
                        layoutParams = textView3.getLayoutParams();
                    }
                    if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                        ((ConstraintLayout.LayoutParams) layoutParams).L = android.taobao.windvane.cache.b.d(100);
                    } else if (textView3 != null) {
                        textView3.setMaxWidth(android.taobao.windvane.cache.b.d(100));
                    }
                }
            } else {
                checkBox.setVisibility(8);
                r6.setVisibility(8);
                if (textView3 != null) {
                    layoutParams = textView3.getLayoutParams();
                }
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    ((ConstraintLayout.LayoutParams) layoutParams).L = android.taobao.windvane.cache.b.d(200);
                } else if (textView3 != null) {
                    textView3.setMaxWidth(android.taobao.windvane.cache.b.d(200));
                }
            }
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "44293470")) {
            iSurgeon11.surgeon$dispatch("44293470", new Object[]{this, radioItem});
        } else {
            if (linearLayout != null) {
                try {
                    linearLayout.removeAllViews();
                } catch (Throwable th3) {
                    th = th3;
                    Result.constructor-impl(kotlin.g.a(th));
                    list = radioItem.subRadioItemList;
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1009103316")) {
                        iSurgeon.surgeon$dispatch("1009103316", new Object[]{this, list});
                    } else {
                        try {
                            list2 = list;
                            if (list2 == null) {
                                if (linearLayout3 != null) {
                                    linearLayout3.setVisibility(8);
                                }
                            } else if (linearLayout3 != null) {
                                linearLayout3.setVisibility(8);
                            }
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th4) {
                            Result.constructor-impl(kotlin.g.a(th4));
                        }
                    }
                    textView = this.f12171i;
                    if (textView == null) {
                        return;
                    }
                    textView.setFocusable(zB);
                }
            }
            if (linearLayout4 != null) {
                linearLayout4.removeAllViews();
            }
            List<ChosenChannel.Information> listInformationsWithLocal = radioItem.informationsWithLocal();
            List<ChosenChannel.Information> list9 = listInformationsWithLocal;
            if (list9 == null || list9.isEmpty()) {
                LinearLayout linearLayout7 = linearLayout;
                if (linearLayout7 == null) {
                    i10 = 8;
                } else {
                    i10 = 8;
                    linearLayout7.setVisibility(8);
                }
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(i10);
                }
            } else {
                int i16 = 0;
                int i17 = 0;
                for (ChosenChannel.Information information : listInformationsWithLocal) {
                    kotlin.jvm.internal.i.e(information, "info");
                    IconTextData iconTextDataC = j1.c(information);
                    if (ChosenChannel.Information.POSITION_BELOW_SUB_OPTION.equals(information.position)) {
                        try {
                            l(linearLayout4, iconTextDataC);
                            i17++;
                            linearLayout2 = linearLayout;
                        } catch (Throwable th5) {
                            th = th5;
                            Result.constructor-impl(kotlin.g.a(th));
                            list = radioItem.subRadioItemList;
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1009103316")) {
                                iSurgeon.surgeon$dispatch("1009103316", new Object[]{this, list});
                            } else {
                                list2 = list;
                                if (list2 == null) {
                                    if (linearLayout3 != null) {
                                        linearLayout3.setVisibility(8);
                                    }
                                } else if (linearLayout3 != null) {
                                    linearLayout3.setVisibility(8);
                                }
                                Result.constructor-impl(kotlin.l.a);
                            }
                            textView = this.f12171i;
                            if (textView == null) {
                                return;
                            }
                            textView.setFocusable(zB);
                        }
                    } else {
                        linearLayout2 = linearLayout;
                        l(linearLayout2, iconTextDataC);
                        i16++;
                    }
                    linearLayout = linearLayout2;
                }
                LinearLayout linearLayout8 = linearLayout;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(i16 > 0 ? 0 : 8);
                }
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(i17 > 0 ? 0 : 8);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        }
        list = radioItem.subRadioItemList;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009103316")) {
            iSurgeon.surgeon$dispatch("1009103316", new Object[]{this, list});
        } else {
            list2 = list;
            if (list2 == null && !list2.isEmpty()) {
                if (linearLayout3 == null) {
                    i11 = 0;
                } else {
                    i11 = 0;
                    linearLayout3.setVisibility(0);
                }
                View view2 = this.f12178p;
                if (view2 != null) {
                    p(view2, list.get(i11));
                }
                if (list.size() >= 2 && (view = this.f12179q) != null) {
                    p(view, list.get(1));
                }
            } else if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            Result.constructor-impl(kotlin.l.a);
        }
        textView = this.f12171i;
        if (textView == null) {
            return;
        }
        textView.setFocusable(zB);
    }

    @Nullable
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-809895109") ? (View) iSurgeon.surgeon$dispatch("-809895109", new Object[]{this}) : this.view;
    }

    public final void l(LinearLayout linearLayout, final IconTextData iconTextData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492789684")) {
            iSurgeon.surgeon$dispatch("-1492789684", new Object[]{this, linearLayout, iconTextData});
            return;
        }
        if (linearLayout == null) {
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        IconTextView iconTextView = new IconTextView(context, null, 0, 6, null);
        iconTextView.setUrlClickHandler(new f1(this, iconTextData));
        iconTextView.bindData(iconTextData, new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RadioItemView.k(this.f12343a, iconTextData, view);
            }
        });
        linearLayout.addView(iconTextView);
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928882958")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-928882958", new Object[]{this})).booleanValue();
        }
        RadioItem radioItem = this.f12182t;
        return (radioItem == null || radioItem.getDisableSelect()) ? false : true;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096118829")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2096118829", new Object[]{this})).booleanValue();
        }
        RadioItem radioItem = this.f12182t;
        return (radioItem == null || radioItem.getDisable()) ? false : true;
    }

    public final void o(ImageView imageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684466371")) {
            iSurgeon.surgeon$dispatch("1684466371", new Object[]{this, str, imageView});
            return;
        }
        if (imageView == null) {
            return;
        }
        if (n()) {
            imageView.setColorFilter((ColorFilter) null);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
        if (TextUtils.isEmpty(str)) {
            dp0.f fVar = yj.a.f17348b;
            if (fVar != null) {
                fVar.b(imageView, (String) null);
                return;
            }
            return;
        }
        dp0.f fVar2 = yj.a.f17348b;
        if (fVar2 != null) {
            fVar2.b(imageView, str);
        }
    }

    public final void p(View view, RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177028922")) {
            iSurgeon.surgeon$dispatch("-177028922", new Object[]{this, view, radioItem});
            return;
        }
        TextView textView = (TextView) view.findViewById(2131368427);
        if (textView != null) {
            textView.setText(radioItem.getTitle());
        }
        if (radioItem.getDisable()) {
            view.setEnabled(false);
            if (textView != null) {
                textView.setTextColor(getContext().getResources().getColor(2131100255));
            }
        } else {
            if (textView != null) {
                textView.setTextColor(getContext().getResources().getColor(2131100245));
            }
            view.setEnabled(true);
            view.setOnClickListener(new com.alibaba.global.payment.ui.fragments.j(radioItem, this, 1));
            RemoteImageView remoteImageView = (RemoteImageView) view.findViewById(2131368425);
            if (radioItem.getPulldownButton() != null) {
                Icon pulldownButton = radioItem.getPulldownButton();
                kotlin.jvm.internal.i.c(pulldownButton);
                remoteImageView.load(pulldownButton.getIconUrl());
                remoteImageView.setVisibility(0);
                remoteImageView.setOnClickListener(new aa0.c0(radioItem, this, 2));
            } else {
                remoteImageView.setVisibility(8);
            }
        }
        String id = radioItem.getId();
        RadioItem radioItem2 = this.f12182t;
        if (kotlin.jvm.internal.i.a(id, radioItem2 != null ? radioItem2.getSelectedSubItemId() : null)) {
            view.setBackgroundResource(2131232063);
            textView.setTypeface(Typeface.create(textView.getTypeface(), 1));
        } else {
            view.setBackgroundResource(2131232062);
            textView.setTypeface(Typeface.create(textView.getTypeface(), 0));
        }
        IconTextView iconTextView = (IconTextView) view.findViewById(2131368426);
        List<IconTextData> listA = j1.a(radioItem);
        IconTextData iconTextData = !listA.isEmpty() ? listA.get(0) : null;
        if ((iconTextData != null ? iconTextData.text : null) != null) {
            iconTextView.setVisibility(0);
            iconTextData.maxLines = 2;
            iconTextView.bindData(iconTextData, new aa0.d0(radioItem, this, 2));
        } else {
            iconTextView.setVisibility(8);
        }
        com.alibaba.global.payment.sdk.util.q.f(radioItem.getUt(), null, null);
    }

    public final void setItemClickListener(@NotNull c listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523595043")) {
            iSurgeon.surgeon$dispatch("-523595043", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12183u = listener;
        }
    }

    public final void setTitleStyle(float size, int parseColor) {
        TextView textView = this.f12166d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934914596")) {
            iSurgeon.surgeon$dispatch("-1934914596", new Object[]{this, Float.valueOf(size), Integer.valueOf(parseColor)});
            return;
        }
        if (textView != null) {
            textView.setTextSize(size);
        }
        if (textView != null) {
            textView.setTextColor(parseColor);
        }
    }

    public final void setView(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716622587")) {
            iSurgeon.surgeon$dispatch("-1716622587", new Object[]{this, view});
        } else {
            this.view = view;
        }
    }

    public final void shouldEnableCheckMode(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496690891")) {
            iSurgeon.surgeon$dispatch("-1496690891", new Object[]{this, Boolean.valueOf(enable)});
        } else {
            findViewById(2131368419).setVisibility(enable ? 0 : 8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RadioItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RadioItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, null, 8, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ RadioItemView(Context context, AttributeSet attributeSet, int i10, View view, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RadioItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable View view) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        this.view = view;
        this.f12164b = 9;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44382090")) {
            iSurgeon.surgeon$dispatch("-44382090", new Object[]{this});
        } else {
            View view2 = this.view;
            if (view2 != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 16;
                kotlin.l lVar = kotlin.l.a;
                addView(view2, layoutParams);
            } else {
                LayoutInflater.from(getContext()).inflate(2131560402, (ViewGroup) this, true);
            }
            this.f12171i = (TextView) findViewById(2131367836);
            this.f12169g = (ViewGroup) findViewById(2131365926);
            this.f12165c = (ImageView) findViewById(2131364335);
            this.f12166d = (TextView) findViewById(2131367721);
            this.f12167e = (ImageView) findViewById(2131365860);
            this.f12168f = (FlexboxLayout) findViewById(2131368418);
            this.f12170h = (RadioButton) findViewById(2131365692);
            this.f12172j = findViewById(2131368259);
            this.f12173k = findViewById(2131368220);
            this.f12174l = (LinearLayout) findViewById(2131368413);
            this.f12175m = (LinearLayout) findViewById(2131368414);
            this.f12176n = (LinearLayout) findViewById(2131368423);
            this.f12180r = (ImageView) findViewById(2131364333);
            this.f12181s = (TextView) findViewById(2131367722);
            this.f12177o = findViewById(2131368419);
            this.f12178p = findViewById(2131368421);
            this.f12179q = findViewById(2131368422);
            ViewGroup viewGroup = this.f12169g;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(new com.alibaba.aliexpress.android.search.widget.a(this, 1));
            }
            TextView textView = this.f12171i;
            if (textView != null) {
                textView.setOnFocusChangeListener(this.f12184v);
            }
        }
        this.f12184v = new h1();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "次级构造函数运行顺序在主构造函数之后，即先运行initViews后运行该构造函数，该layoutResId设置无效")
    public RadioItemView(@NotNull Context context, @LayoutRes int i10) {
        this(context, null, 0, null, 14, null);
        kotlin.jvm.internal.i.f(context, "context");
    }
}
