package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.VerifyPasswordFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/VerifyPasswordView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/VerifyPasswordFieldData;", "verifyFieldData", "Lkotlin/l;", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/VerifyPasswordFieldData;)V", "Landroid/view/View$OnFocusChangeListener;", "listener", "setInputFocusListener", "(Landroid/view/View$OnFocusChangeListener;)V", "Lcom/alibaba/global/payment/ui/widgets/VerifyPasswordView$a;", "setListener", "(Lcom/alibaba/global/payment/ui/widgets/VerifyPasswordView$a;)V", CodeInputView.EMPTY_TEXT, "j", "Ljava/lang/String;", "getEDITTEXT_INPUT_TYPE_NUMBER", "()Ljava/lang/String;", "EDITTEXT_INPUT_TYPE_NUMBER", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VerifyPasswordView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ImageView f12298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TextView f12299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f12300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Button f12301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final MobileNumberVerificationCodeView f12302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final IconTextView f12303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final TextView f12304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public a f12305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public View.OnFocusChangeListener f12306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String EDITTEXT_INPUT_TYPE_NUMBER;

    public interface a {
        void a(@Nullable String str);

        void onCancel();
    }

    public static final class b implements MobileNumberVerificationCodeView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.alibaba.global.payment.ui.widgets.MobileNumberVerificationCodeView.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "179079061")) {
                iSurgeon.surgeon$dispatch("179079061", new Object[]{this});
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.MobileNumberVerificationCodeView.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1098463392")) {
                iSurgeon.surgeon$dispatch("1098463392", new Object[]{this});
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.MobileNumberVerificationCodeView.b
        public final void c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1393067664")) {
                iSurgeon.surgeon$dispatch("1393067664", new Object[]{this, str});
            } else {
                if (str == null || str.length() <= 0) {
                    return;
                }
                VerifyPasswordView.this.f12304g.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerifyPasswordView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(VerifyPasswordView verifyPasswordView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359994239")) {
            iSurgeon.surgeon$dispatch("-359994239", new Object[]{verifyPasswordView});
        } else {
            com.alibaba.global.payment.ui.utils.p.f11361a.d(verifyPasswordView.f12302e.getEditText());
        }
    }

    public static void b(VerifyPasswordView verifyPasswordView, View view) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487404208")) {
            iSurgeon.surgeon$dispatch("1487404208", new Object[]{verifyPasswordView, view});
            return;
        }
        MobileNumberVerificationCodeView mobileNumberVerificationCodeView = verifyPasswordView.f12302e;
        String inputContent = mobileNumberVerificationCodeView.getInputContent();
        if ((inputContent != null ? inputContent.length() : 0) < 6 || (aVar = verifyPasswordView.f12305h) == null) {
            return;
        }
        aVar.a(mobileNumberVerificationCodeView.getInputContent());
    }

    public static void c(VerifyPasswordView verifyPasswordView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016323247")) {
            iSurgeon.surgeon$dispatch("2016323247", new Object[]{verifyPasswordView, view});
            return;
        }
        a aVar = verifyPasswordView.f12305h;
        if (aVar != null) {
            aVar.onCancel();
        }
    }

    public final void bindData(@NotNull VerifyPasswordFieldData verifyFieldData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094178206")) {
            iSurgeon.surgeon$dispatch("-2094178206", new Object[]{this, verifyFieldData});
            return;
        }
        kotlin.jvm.internal.i.f(verifyFieldData, "verifyFieldData");
        boolean zIsEmpty = TextUtils.isEmpty(verifyFieldData.title);
        TextView textView = this.f12299b;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(verifyFieldData.title);
            textView.setVisibility(0);
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(verifyFieldData.content);
        TextView textView2 = this.f12300c;
        if (zIsEmpty2) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(Html.fromHtml(verifyFieldData.content));
            textView2.setVisibility(0);
        }
        this.f12298a.setOnClickListener(new be1.i(this, 2));
        com.alibaba.aliexpresshd.home.ui.p0 p0Var = new com.alibaba.aliexpresshd.home.ui.p0(this, 1);
        Button button = this.f12301d;
        button.setOnClickListener(p0Var);
        boolean zA = kotlin.jvm.internal.i.a(this.EDITTEXT_INPUT_TYPE_NUMBER, verifyFieldData.keyboardType);
        MobileNumberVerificationCodeView mobileNumberVerificationCodeView = this.f12302e;
        if (zA) {
            EditText editText = mobileNumberVerificationCodeView.getEditText();
            if (editText != null) {
                editText.setInputType(2);
            }
        } else {
            EditText editText2 = mobileNumberVerificationCodeView.getEditText();
            if (editText2 != null) {
                editText2.setInputType(1);
            }
        }
        EditText editText3 = mobileNumberVerificationCodeView.getEditText();
        if (editText3 != null) {
            editText3.postDelayed(new com.ahe.jscore.sdk.module.timer.a(this, 1), 100L);
        }
        mobileNumberVerificationCodeView.setInputCompleteListener(new b());
        mobileNumberVerificationCodeView.setOnFocusChangeListener(this.f12306i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "164922684")) {
            iSurgeon2.surgeon$dispatch("164922684", new Object[]{this, verifyFieldData});
        } else {
            IconTextData iconTextData = new IconTextData();
            VerifyPasswordFieldData.ConfirmButton confirmButton = verifyFieldData.confirmButton;
            iconTextData.iconUrl = confirmButton != null ? confirmButton.safeIcon : null;
            iconTextData.text = confirmButton != null ? confirmButton.safeText : null;
            iconTextData.textSize = 11.0d;
            iconTextData.textColor = "#666666";
            iconTextData.bgColor = "#FFFFFF";
            iconTextData.alignment = "center";
            IconTextView.bindData$default(this.f12303f, iconTextData, null, 2, null);
        }
        VerifyPasswordFieldData.ConfirmButton confirmButton2 = verifyFieldData.confirmButton;
        if (!TextUtils.isEmpty(confirmButton2 != null ? confirmButton2.text : null)) {
            VerifyPasswordFieldData.ConfirmButton confirmButton3 = verifyFieldData.confirmButton;
            button.setText(confirmButton3 != null ? confirmButton3.text : null);
        }
        String str = verifyFieldData.errorMessage;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-482785880")) {
            iSurgeon3.surgeon$dispatch("-482785880", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty3 = TextUtils.isEmpty(str);
        TextView textView3 = this.f12304g;
        if (zIsEmpty3) {
            textView3.setVisibility(8);
            textView3.setText((CharSequence) null);
        } else {
            textView3.setVisibility(0);
            textView3.setText(str);
        }
    }

    @NotNull
    public final String getEDITTEXT_INPUT_TYPE_NUMBER() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-632246109") ? (String) iSurgeon.surgeon$dispatch("-632246109", new Object[]{this}) : this.EDITTEXT_INPUT_TYPE_NUMBER;
    }

    public final void setInputFocusListener(@NotNull View.OnFocusChangeListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595559623")) {
            iSurgeon.surgeon$dispatch("-1595559623", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12306i = listener;
        }
    }

    public final void setListener(@NotNull a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496863737")) {
            iSurgeon.surgeon$dispatch("-496863737", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12305h = listener;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerifyPasswordView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerifyPasswordView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        this.EDITTEXT_INPUT_TYPE_NUMBER = TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE;
        LayoutInflater.from(context).inflate(2131560449, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364162);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.iv_close_action)");
        this.f12298a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_title)");
        this.f12299b = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_content)");
        this.f12300c = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131368268);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.verification_code_input_view)");
        this.f12302e = (MobileNumberVerificationCodeView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131362404);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.bt_confirm)");
        this.f12301d = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131363879);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.icon_text_view)");
        this.f12303f = (IconTextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131367353);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.tv_error_tips)");
        this.f12304g = (TextView) viewFindViewById7;
    }

    public /* synthetic */ VerifyPasswordView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
