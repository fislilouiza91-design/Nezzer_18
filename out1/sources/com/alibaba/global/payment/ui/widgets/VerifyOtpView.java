package com.alibaba.global.payment.ui.widgets;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.VerifyOtpFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV2Fragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/VerifyOtpView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/VerifyOtpFieldData;", "verifyOtpFieldData", CodeInputView.EMPTY_TEXT, "Lcom/alibaba/global/payment/sdk/pojo/RegexItemData;", "regexItemDataList", "Lkotlin/l;", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/VerifyOtpFieldData;Ljava/util/List;)V", "Landroid/view/View$OnFocusChangeListener;", "listener", "setInputFocusListener", "(Landroid/view/View$OnFocusChangeListener;)V", "Lcom/alibaba/global/payment/ui/widgets/VerifyOtpView$a;", "setListener", "(Lcom/alibaba/global/payment/ui/widgets/VerifyOtpView$a;)V", "onDetachedFromWindow", "()V", CodeInputView.EMPTY_TEXT, "countDownTimer", "setCountDownTimer", "(J)V", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VerifyOtpView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ImageView f12278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TextView f12279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f12280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f12281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final EditText f12282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final TextView f12283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Button f12284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final IconTextView f12285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public VerifyOtpFieldData f12286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public c f12287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public List<? extends RegexItemData> f12289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public a f12290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public View.OnFocusChangeListener f12291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final y1 f12292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final z1 f12293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final b f12294q;

    public interface a {
        void a();

        void b(@NotNull String str);

        void c();
    }

    public static final class b implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NotNull Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1814166435")) {
                iSurgeon.surgeon$dispatch("1814166435", new Object[]{this, editable});
                return;
            }
            kotlin.jvm.internal.i.f(editable, "s");
            if (editable.toString().length() > 0) {
                VerifyOtpView.this.f12283f.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1138658944")) {
                iSurgeon.surgeon$dispatch("1138658944", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            } else {
                kotlin.jvm.internal.i.f(charSequence, "s");
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1439925024")) {
                iSurgeon.surgeon$dispatch("1439925024", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            } else {
                kotlin.jvm.internal.i.f(charSequence, "s");
            }
        }
    }

    public static final class c extends com.alibaba.global.payment.ui.utils.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f12296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ VerifyOtpView f12297b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10, VerifyOtpView verifyOtpView) {
            super(j10, 1000L);
            this.f12296a = j10;
            this.f12297b = verifyOtpView;
        }

        @Override // com.alibaba.global.payment.ui.utils.g, android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "245019329")) {
                iSurgeon.surgeon$dispatch("245019329", new Object[]{this});
                return;
            }
            super.onFinish();
            VerifyOtpView verifyOtpView = this.f12297b;
            if (verifyOtpView.isAttachedToWindow()) {
                if (verifyOtpView.getContext() != null) {
                    verifyOtpView.f12281d.setClickable(true);
                    verifyOtpView.f12281d.setTextColor(verifyOtpView.getContext().getResources().getColor(2131100244));
                    VerifyOtpFieldData verifyOtpFieldData = verifyOtpView.f12286i;
                    if (verifyOtpFieldData == null || !verifyOtpFieldData.canRetry) {
                        verifyOtpView.f12281d.setVisibility(8);
                    } else {
                        verifyOtpView.f12281d.setVisibility(0);
                        verifyOtpView.f12281d.setText(2131891377);
                    }
                }
                if (this.f12296a != ((long) verifyOtpView.f12288k) * 1000) {
                    verifyOtpView.setCountDownTimer(((long) verifyOtpView.f12288k) * 1000);
                }
            }
        }

        @Override // com.alibaba.global.payment.ui.utils.g, android.os.CountDownTimer
        public final void onTick(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "954507373")) {
                iSurgeon.surgeon$dispatch("954507373", new Object[]{this, Long.valueOf(j10)});
                return;
            }
            super.onTick(j10);
            VerifyOtpView verifyOtpView = this.f12297b;
            if (verifyOtpView.isAttachedToWindow()) {
                verifyOtpView.f12281d.setVisibility(0);
                verifyOtpView.f12281d.setClickable(false);
                verifyOtpView.f12281d.setTextColor(verifyOtpView.getContext().getResources().getColor(2131100255));
                VerifyOtpFieldData verifyOtpFieldData = verifyOtpView.f12286i;
                if (verifyOtpFieldData == null || !verifyOtpFieldData.canRetry) {
                    verifyOtpView.f12281d.setText(" (" + (j10 / ((long) 1000)) + "s)");
                    return;
                }
                if (verifyOtpView.getContext() != null) {
                    String string = verifyOtpView.getContext().getResources().getString(2131891377);
                    kotlin.jvm.internal.i.e(string, "context.resources.getStr….tv_ask_resend_code_text)");
                    verifyOtpView.f12281d.setText(" (" + (j10 / ((long) 1000)) + "s)" + string);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerifyOtpView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(VerifyOtpView verifyOtpView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1086432754")) {
            iSurgeon.surgeon$dispatch("-1086432754", new Object[]{verifyOtpView, view});
            return;
        }
        a aVar = verifyOtpView.f12290m;
        if (aVar != null) {
            aVar.c();
        }
    }

    public static void b(VerifyOtpView verifyOtpView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933997592")) {
            iSurgeon.surgeon$dispatch("933997592", new Object[]{verifyOtpView});
        } else {
            com.alibaba.global.payment.ui.utils.p.f11361a.d(verifyOtpView.f12282e);
        }
    }

    public static void c(VerifyOtpView verifyOtpView, View view, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182694147")) {
            iSurgeon.surgeon$dispatch("182694147", new Object[]{verifyOtpView, view, Boolean.valueOf(z10)});
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = verifyOtpView.f12291n;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z10);
        }
    }

    public static void d(VerifyOtpView verifyOtpView, View view) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22382445")) {
            iSurgeon.surgeon$dispatch("22382445", new Object[]{verifyOtpView, view});
        } else {
            if (!verifyOtpView.g() || (aVar = verifyOtpView.f12290m) == null) {
                return;
            }
            aVar.b(verifyOtpView.f12282e.getText().toString());
        }
    }

    public static boolean e(VerifyOtpView verifyOtpView, TextView textView, int i10, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400631022")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("400631022", new Object[]{verifyOtpView, textView, Integer.valueOf(i10), keyEvent})).booleanValue();
        }
        if (i10 != 6) {
            return false;
        }
        if (verifyOtpView.g()) {
            a aVar = verifyOtpView.f12290m;
            if (aVar != null) {
                aVar.b(verifyOtpView.f12282e.getText().toString());
            }
            if (textView.getContext() instanceof Activity) {
                Context context = textView.getContext();
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                com.alibaba.global.payment.sdk.util.h.d((Activity) context, textView);
            }
        }
        return true;
    }

    public static void f(VerifyOtpView verifyOtpView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099719343")) {
            iSurgeon.surgeon$dispatch("2099719343", new Object[]{verifyOtpView, view});
            return;
        }
        a aVar = verifyOtpView.f12290m;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void bindData(@NotNull VerifyOtpFieldData verifyOtpFieldData, @Nullable List<? extends RegexItemData> regexItemDataList) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914932817")) {
            iSurgeon.surgeon$dispatch("914932817", new Object[]{this, verifyOtpFieldData, regexItemDataList});
            return;
        }
        kotlin.jvm.internal.i.f(verifyOtpFieldData, "verifyOtpFieldData");
        this.f12286i = verifyOtpFieldData;
        this.f12289l = regexItemDataList;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "2077374707");
        EditText editText = this.f12282e;
        Button button = this.f12284g;
        TextView textView = this.f12281d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("2077374707", new Object[]{this, verifyOtpFieldData});
        } else {
            boolean zIsEmpty = TextUtils.isEmpty(verifyOtpFieldData.title);
            TextView textView2 = this.f12279b;
            if (zIsEmpty) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(verifyOtpFieldData.title);
                textView2.setVisibility(0);
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(verifyOtpFieldData.content);
            TextView textView3 = this.f12280c;
            if (zIsEmpty2) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(Html.fromHtml(verifyOtpFieldData.content));
                textView3.setVisibility(0);
            }
            int i11 = verifyOtpFieldData.countDown;
            if (i11 > 0) {
                this.f12288k = i11;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "841559893")) {
                    iSurgeon3.surgeon$dispatch("841559893", new Object[]{this, Integer.valueOf(i11)});
                } else {
                    setCountDownTimer(((long) i11) * 1000);
                }
                c cVar = this.f12287j;
                if (cVar != null) {
                    cVar.a();
                }
            } else {
                textView.setVisibility(8);
            }
            VerifyOtpFieldData.ConfirmButton confirmButton = verifyOtpFieldData.confirmButton;
            if (confirmButton != null && !TextUtils.isEmpty(confirmButton.text)) {
                button.setText(verifyOtpFieldData.confirmButton.text);
            }
            h(verifyOtpFieldData.errorMessage);
            editText.postDelayed(new Runnable() { // from class: com.alibaba.global.payment.ui.widgets.a2
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            VerifyOtpView.b((VerifyOtpView) this);
                            break;
                        case 1:
                            com.aliexpress.module.global.payment.wallet.ui.c.b((com.aliexpress.module.global.payment.wallet.ui.c) this);
                            break;
                        case 2:
                            KRHomeViewPagerFragment.N2((KRHomeViewPagerFragment) this);
                            break;
                        case 3:
                            PlaceOrderActivity.s((PopupWindow) this);
                            break;
                        default:
                            CouponCodeDialogV2Fragment.I2((CouponCodeDialogV2Fragment) this);
                            break;
                    }
                }
            }, 100L);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "834526790")) {
                iSurgeon4.surgeon$dispatch("834526790", new Object[]{this, verifyOtpFieldData});
            } else {
                IconTextData iconTextData = new IconTextData();
                VerifyOtpFieldData.ConfirmButton confirmButton2 = verifyOtpFieldData.confirmButton;
                iconTextData.iconUrl = confirmButton2 != null ? confirmButton2.safeIcon : null;
                iconTextData.text = confirmButton2 != null ? confirmButton2.safeText : null;
                iconTextData.textSize = 11.0d;
                iconTextData.textColor = "#666666";
                iconTextData.bgColor = "#FFFFFF";
                iconTextData.alignment = "center";
                IconTextView.bindData$default(this.f12285h, iconTextData, null, 2, null);
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "739435681")) {
            iSurgeon5.surgeon$dispatch("739435681", new Object[]{this});
            return;
        }
        editText.setOnFocusChangeListener(this.f12293p);
        editText.addTextChangedListener(this.f12294q);
        editText.setOnEditorActionListener(this.f12292o);
        this.f12278a.setOnClickListener(new w1(this, 0));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerifyOtpView.a(this.f12496a, view);
            }
        });
        button.setOnClickListener(new be1.d(this, 1));
    }

    public final boolean g() {
        String str;
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849158479")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-849158479", new Object[]{this})).booleanValue();
        }
        RegexItemData regexItemDataB = com.alibaba.global.payment.sdk.util.t.b(this.f12282e.getText().toString(), this.f12289l);
        if (regexItemDataB == null) {
            str = null;
            z10 = true;
        } else {
            str = regexItemDataB.msg;
        }
        if (z10) {
            TextView textView = this.f12283f;
            textView.setVisibility(8);
            textView.setText((CharSequence) null);
            return z10;
        }
        if (TextUtils.isEmpty(str)) {
            str = SimpleTextInputLayout.DEFAULT_TIP;
        }
        h(str);
        return z10;
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979362452")) {
            iSurgeon.surgeon$dispatch("979362452", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f12283f;
        if (zIsEmpty) {
            textView.setVisibility(8);
            textView.setText((CharSequence) null);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567516185")) {
            iSurgeon.surgeon$dispatch("-567516185", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        c cVar = this.f12287j;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    public final void setCountDownTimer(long countDownTimer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183001218")) {
            iSurgeon.surgeon$dispatch("183001218", new Object[]{this, Long.valueOf(countDownTimer)});
        } else {
            this.f12287j = new c(countDownTimer, this);
        }
    }

    public final void setInputFocusListener(@NotNull View.OnFocusChangeListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-243482843")) {
            iSurgeon.surgeon$dispatch("-243482843", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12291n = listener;
        }
    }

    public final void setListener(@NotNull a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815266591")) {
            iSurgeon.surgeon$dispatch("-815266591", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12290m = listener;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerifyOtpView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.alibaba.global.payment.ui.widgets.y1] */
    /* JADX WARN: Type inference failed for: r2v27, types: [com.alibaba.global.payment.ui.widgets.z1] */
    @JvmOverloads
    public VerifyOtpView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        this.f12288k = 60;
        LayoutInflater.from(context).inflate(2131560447, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364162);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.iv_close_action)");
        this.f12278a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_title)");
        this.f12279b = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_content)");
        this.f12280c = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131362444);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.bt_resend_code)");
        this.f12281d = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131362404);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.bt_confirm)");
        this.f12284g = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131363303);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById<EditText>(R.id.et_verify_code)");
        this.f12282e = (EditText) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131367353);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.tv_error_tips)");
        this.f12283f = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(2131363879);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.icon_text_view)");
        this.f12285h = (IconTextView) viewFindViewById8;
        this.f12292o = new TextView.OnEditorActionListener() { // from class: com.alibaba.global.payment.ui.widgets.y1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return VerifyOtpView.e(this.f12501a, textView, i11, keyEvent);
            }
        };
        this.f12293p = new View.OnFocusChangeListener() { // from class: com.alibaba.global.payment.ui.widgets.z1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                VerifyOtpView.c(this.f12507a, view, z10);
            }
        };
        this.f12294q = new b();
    }

    public /* synthetic */ VerifyOtpView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
