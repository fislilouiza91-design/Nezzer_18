package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.module.addon.anc.biz.ui.SearchFragment;
import com.aliexpress.module.myae.MyAEProfileActivity;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.passkey.MoreWaysToLoginDialog;
import com.aliexpress.w.library.page.open.fragment.UnifiedFailureFragment;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0011J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\rJ\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(JE\u0010/\u001a\u00020\u000b26\u0010.\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u000b0)¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/KrIdentityLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", CodeInputView.EMPTY_TEXT, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "isChecked", "Lkotlin/l;", "setRadioBizCardCheck", "(Z)V", CodeInputView.EMPTY_TEXT, "bizCardCheckText", "setBizCardCheckText", "(Ljava/lang/String;)V", "Lcom/alibaba/global/payment/sdk/pojo/TextInputFieldData;", "textInputFieldData", "setBirthTextInputField", "(Lcom/alibaba/global/payment/sdk/pojo/TextInputFieldData;)V", "birthStr", "setBirthText", "setBizNoTextInputField", "bizNoStr", "setBizNoText", "isDone", "setImeIsDone", "Lmk/a;", "clickEvent", "setDoneClickEventListener", "(Lmk/a;)V", "setRequestFocus", "()V", "checkValid", "()Z", "hasData", "isMyInputFocused", "getCurrentInputString", "()Ljava/lang/String;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", WVPluginManager.KEY_NAME, "isBizCard", "identityNumber", "onKrIdentityChangedListener", "setKrIdentityChangedListener", "(Lkv1/p;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KrIdentityLayout extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final RadioButton f12076m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final TextView f12077n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final TextInputWithPrefixSelectLayout f12078o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final TextInputWithPrefixSelectLayout f12079p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public TextInputWithPrefixSelectLayout f12080q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public kv1.p<? super Boolean, ? super String, kotlin.l> f12081r;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public KrIdentityLayout(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void c(KrIdentityLayout krIdentityLayout, CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862984475")) {
            iSurgeon.surgeon$dispatch("-1862984475", new Object[]{krIdentityLayout, compoundButton, Boolean.valueOf(z10)});
            return;
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = krIdentityLayout.f12078o;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout2 = krIdentityLayout.f12079p;
        if (z10) {
            krIdentityLayout.f12080q = textInputWithPrefixSelectLayout2;
            if (textInputWithPrefixSelectLayout2 != null) {
                textInputWithPrefixSelectLayout2.setVisibility(0);
            }
            if (textInputWithPrefixSelectLayout != null) {
                textInputWithPrefixSelectLayout.setVisibility(8);
            }
        } else {
            krIdentityLayout.f12080q = textInputWithPrefixSelectLayout;
            if (textInputWithPrefixSelectLayout != null) {
                textInputWithPrefixSelectLayout.setVisibility(0);
            }
            if (textInputWithPrefixSelectLayout2 != null) {
                textInputWithPrefixSelectLayout2.setVisibility(8);
            }
        }
        kv1.p<? super Boolean, ? super String, kotlin.l> pVar = krIdentityLayout.f12081r;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(z10), krIdentityLayout.getCurrentInputString());
        }
    }

    public static void d(KrIdentityLayout krIdentityLayout, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284071111")) {
            iSurgeon.surgeon$dispatch("1284071111", new Object[]{krIdentityLayout, view});
            return;
        }
        RadioButton radioButton = krIdentityLayout.f12076m;
        if (radioButton != null && !radioButton.isSelected()) {
            radioButton.setChecked(true);
            radioButton.setSelected(true);
            return;
        }
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        if (radioButton == null) {
            return;
        }
        radioButton.setSelected(false);
    }

    public static void e(KrIdentityLayout krIdentityLayout, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1163951238")) {
            iSurgeon.surgeon$dispatch("1163951238", new Object[]{krIdentityLayout, view});
            return;
        }
        RadioButton radioButton = krIdentityLayout.f12076m;
        if (radioButton == null) {
            return;
        }
        radioButton.setChecked(!radioButton.isChecked());
    }

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307678592")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("307678592", new Object[]{this})).booleanValue();
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12080q;
        if (textInputWithPrefixSelectLayout != null) {
            return textInputWithPrefixSelectLayout.checkValid();
        }
        return false;
    }

    @NotNull
    public final String getCurrentInputString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868299554")) {
            return (String) iSurgeon.surgeon$dispatch("-868299554", new Object[]{this});
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12080q;
        String inputTextString = textInputWithPrefixSelectLayout != null ? textInputWithPrefixSelectLayout.getInputTextString() : null;
        return inputTextString == null ? CodeInputView.EMPTY_TEXT : inputTextString;
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527951078")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-527951078", new Object[]{this})).booleanValue();
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12080q;
        return true ^ TextUtils.isEmpty(textInputWithPrefixSelectLayout != null ? textInputWithPrefixSelectLayout.getInputTextString() : null);
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454165295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1454165295", new Object[]{this})).booleanValue();
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12080q;
        if (textInputWithPrefixSelectLayout != null) {
            return textInputWithPrefixSelectLayout.hasFocus();
        }
        return false;
    }

    public final void setBirthText(@NotNull String birthStr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-195570992")) {
            iSurgeon.surgeon$dispatch("-195570992", new Object[]{this, birthStr});
            return;
        }
        kotlin.jvm.internal.i.f(birthStr, "birthStr");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12078o;
        if (textInputWithPrefixSelectLayout == null) {
            return;
        }
        textInputWithPrefixSelectLayout.setInputTextString(birthStr);
    }

    public final void setBirthTextInputField(@NotNull TextInputFieldData textInputFieldData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439799652")) {
            iSurgeon.surgeon$dispatch("-439799652", new Object[]{this, textInputFieldData});
            return;
        }
        kotlin.jvm.internal.i.f(textInputFieldData, "textInputFieldData");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12078o;
        if (textInputWithPrefixSelectLayout != null) {
            textInputWithPrefixSelectLayout.setTextInputFieldData(textInputFieldData);
        }
    }

    public final void setBizCardCheckText(@NotNull String bizCardCheckText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270668304")) {
            iSurgeon.surgeon$dispatch("-1270668304", new Object[]{this, bizCardCheckText});
            return;
        }
        kotlin.jvm.internal.i.f(bizCardCheckText, "bizCardCheckText");
        TextView textView = this.f12077n;
        if (textView == null) {
            return;
        }
        textView.setText(bizCardCheckText);
    }

    public final void setBizNoText(@NotNull String bizNoStr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97048315")) {
            iSurgeon.surgeon$dispatch("97048315", new Object[]{this, bizNoStr});
            return;
        }
        kotlin.jvm.internal.i.f(bizNoStr, "bizNoStr");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12079p;
        if (textInputWithPrefixSelectLayout == null) {
            return;
        }
        textInputWithPrefixSelectLayout.setInputTextString(bizNoStr);
    }

    public final void setBizNoTextInputField(@NotNull TextInputFieldData textInputFieldData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62853831")) {
            iSurgeon.surgeon$dispatch("62853831", new Object[]{this, textInputFieldData});
            return;
        }
        kotlin.jvm.internal.i.f(textInputFieldData, "textInputFieldData");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12079p;
        if (textInputWithPrefixSelectLayout != null) {
            textInputWithPrefixSelectLayout.setTextInputFieldData(textInputFieldData);
        }
    }

    public final void setDoneClickEventListener(@NotNull mk.a clickEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2052271880")) {
            iSurgeon.surgeon$dispatch("2052271880", new Object[]{this, clickEvent});
            return;
        }
        kotlin.jvm.internal.i.f(clickEvent, "clickEvent");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12078o;
        if (textInputWithPrefixSelectLayout != null) {
            textInputWithPrefixSelectLayout.setDoneClickEventListener(clickEvent);
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout2 = this.f12079p;
        if (textInputWithPrefixSelectLayout2 != null) {
            textInputWithPrefixSelectLayout2.setDoneClickEventListener(clickEvent);
        }
    }

    public final void setImeIsDone(boolean isDone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564484881")) {
            iSurgeon.surgeon$dispatch("-564484881", new Object[]{this, Boolean.valueOf(isDone)});
            return;
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12080q;
        if (textInputWithPrefixSelectLayout != null) {
            textInputWithPrefixSelectLayout.setImeIsDone(isDone);
        }
    }

    public final void setKrIdentityChangedListener(@NotNull kv1.p<? super Boolean, ? super String, kotlin.l> onKrIdentityChangedListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886470740")) {
            iSurgeon.surgeon$dispatch("886470740", new Object[]{this, onKrIdentityChangedListener});
        } else {
            kotlin.jvm.internal.i.f(onKrIdentityChangedListener, "onKrIdentityChangedListener");
            this.f12081r = onKrIdentityChangedListener;
        }
    }

    public final void setRadioBizCardCheck(boolean isChecked) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47432994")) {
            iSurgeon.surgeon$dispatch("47432994", new Object[]{this, Boolean.valueOf(isChecked)});
            return;
        }
        RadioButton radioButton = this.f12076m;
        if (radioButton == null) {
            return;
        }
        radioButton.setChecked(isChecked);
    }

    public final void setRequestFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589637903")) {
            iSurgeon.surgeon$dispatch("589637903", new Object[]{this});
            return;
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12080q;
        if (textInputWithPrefixSelectLayout != null) {
            textInputWithPrefixSelectLayout.setRequestFocus();
        }
    }

    public /* synthetic */ KrIdentityLayout(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public KrIdentityLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.f12080q = this.f12078o;
        View viewInflate = LayoutInflater.from(context).inflate(2131560374, (ViewGroup) this, true);
        RadioButton radioButton = viewInflate != null ? (RadioButton) viewInflate.findViewById(2131365667) : null;
        this.f12076m = radioButton;
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(2131366757) : null;
        this.f12077n = textView;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = viewInflate != null ? (TextInputWithPrefixSelectLayout) viewInflate.findViewById(2131366773) : null;
        this.f12078o = textInputWithPrefixSelectLayout;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout2 = viewInflate != null ? (TextInputWithPrefixSelectLayout) viewInflate.findViewById(2131366774) : null;
        this.f12079p = textInputWithPrefixSelectLayout2;
        if (textView != null) {
            final int i10 = 0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            KrIdentityLayout.e((KrIdentityLayout) this, view);
                            break;
                        case 1:
                            AISkuSKUBottomBarView.c((AISkuSKUBottomBarView) this, view);
                            break;
                        case 2:
                            SearchFragment.E2(view, (EditText) this);
                            break;
                        case 3:
                            MyAEProfileActivity.o((MyAEProfileActivity) this, view);
                            break;
                        case 4:
                            QRCodeImageSearchActivity.n((QRCodeImageSearchActivity) this);
                            break;
                        case 5:
                            SkyLoginOrRegisterFragment.b3((SkyLoginOrRegisterFragment) this, view);
                            break;
                        default:
                            MoreWaysToLoginDialog.G2((MoreWaysToLoginDialog) this, view);
                            break;
                    }
                }
            });
        }
        if (radioButton != null) {
            final int i11 = 0;
            radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i11) {
                        case 0:
                            KrIdentityLayout.d((KrIdentityLayout) this, view);
                            break;
                        case 1:
                            com.aliexpress.android.aeaicart.ui.island.h.d((com.aliexpress.android.aeaicart.ui.island.h) this, view);
                            break;
                        case 2:
                            com.aliexpress.android.moduleaidetail.ui.toolbar.c.b((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this, view);
                            break;
                        case 3:
                            SearchFragment.F2((SearchFragment) this, view);
                            break;
                        case 4:
                            SkyLoginOrRegisterFragment.W2((SkyLoginOrRegisterFragment) this, view);
                            break;
                        case 5:
                            UnifiedFailureFragment.n3((UnifiedFailureFragment) this, view);
                            break;
                        default:
                            MoreWaysToLoginDialog.F2((MoreWaysToLoginDialog) this, view);
                            break;
                    }
                }
            });
        }
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.global.payment.ui.widgets.t0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    KrIdentityLayout.c(this.f12464a, compoundButton, z10);
                }
            });
        }
        if (textInputWithPrefixSelectLayout != null) {
            textInputWithPrefixSelectLayout.setOnTextInputWithPrefixListener(new AddCardView.b(new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.KrIdentityLayout.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1925162478")) {
                        iSurgeon.surgeon$dispatch("-1925162478", new Object[]{this, str});
                        return;
                    }
                    RadioButton radioButton2 = KrIdentityLayout.this.f12076m;
                    boolean zIsChecked = radioButton2 != null ? radioButton2.isChecked() : false;
                    if (str == null) {
                        str = CodeInputView.EMPTY_TEXT;
                    }
                    kv1.p pVar = KrIdentityLayout.this.f12081r;
                    if (pVar != null) {
                        pVar.invoke(Boolean.valueOf(zIsChecked), str);
                    }
                }
            }));
        }
        if (textInputWithPrefixSelectLayout2 != null) {
            textInputWithPrefixSelectLayout2.setOnTextInputWithPrefixListener(new AddCardView.b(new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.KrIdentityLayout.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1913846351")) {
                        iSurgeon.surgeon$dispatch("-1913846351", new Object[]{this, str});
                        return;
                    }
                    RadioButton radioButton2 = KrIdentityLayout.this.f12076m;
                    boolean zIsChecked = radioButton2 != null ? radioButton2.isChecked() : false;
                    if (str == null) {
                        str = CodeInputView.EMPTY_TEXT;
                    }
                    kv1.p pVar = KrIdentityLayout.this.f12081r;
                    if (pVar != null) {
                        pVar.invoke(Boolean.valueOf(zIsChecked), str);
                    }
                }
            }));
        }
    }
}
