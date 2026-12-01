package com.alibaba.global.payment.ui.widgets;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.CardBrandItem;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.sdk.util.CardTypeEnum;
import com.alibaba.global.payment.ui.pojo.AddCardData;
import com.alibaba.global.payment.ui.pojo.CardExpiryDateValidationData;
import com.alibaba.global.payment.ui.pojo.CardInfo;
import com.alibaba.global.payment.ui.pojo.CreditCardLocalCachedData;
import com.alibaba.global.payment.ui.pojo.OcrConfigData;
import com.alibaba.global.payment.ui.pojo.PaymentMethodItemData;
import com.alibaba.global.payment.ui.utils.UltronCardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.alibaba.global.payment.ui.widgets.m1.a;
import com.alibaba.global.payment.ui.widgets.m1.b;
import com.alibaba.global.payment.ui.widgets.m1.c;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitProduct;
import com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarHolder;
import com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider;
import com.aliexpress.android.moduleaidetail.ui.headerimage.ReviewSummaryPageView;
import com.aliexpress.framework.widget.PlusMinusEditText;
import com.aliexpress.module.share.ui.ShareDialogFragment5ShareCode;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0004EFGHB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\u0017¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b%\u0010!J\r\u0010&\u001a\u00020\u0017¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b'\u0010!J\r\u0010(\u001a\u00020\u0017¢\u0006\u0004\b(\u0010\u001fJ\u000f\u0010)\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b)\u0010!J\r\u0010*\u001a\u00020\u0017¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010+\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b+\u0010!J\r\u0010,\u001a\u00020\u0017¢\u0006\u0004\b,\u0010\u001fJ\u000f\u0010-\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b-\u0010!J\r\u0010.\u001a\u00020\u0017¢\u0006\u0004\b.\u0010\u001fJ\u000f\u0010/\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b/\u0010!J\u0015\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0019¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020\u0019¢\u0006\u0004\b8\u00102J\u001f\u0010<\u001a\u00020\n2\u0006\u00109\u001a\u00020\u00172\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b@\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\bA\u0010?J\u0017\u0010B\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\bB\u0010?J\u0017\u0010C\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\bC\u0010?J\u0017\u0010D\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\bD\u0010?¨\u0006I"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/AddCardView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "onDetachedFromWindow", "()V", "Lcom/alibaba/global/payment/ui/pojo/AddCardData;", AHEScrollableLayout.MSG_PROPERTY_data, "Lcom/alibaba/global/payment/ui/pojo/CreditCardLocalCachedData;", "cachedData", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/AddCardData;Lcom/alibaba/global/payment/ui/pojo/CreditCardLocalCachedData;)V", "Lcom/alibaba/global/payment/ui/widgets/AddCardView$a;", "listener", "setAddCardViewListener", "(Lcom/alibaba/global/payment/ui/widgets/AddCardView$a;)V", CodeInputView.EMPTY_TEXT, "enable", CodeInputView.EMPTY_TEXT, "bizScene", "bubbleTip", "setCardOcrEnabled", "(ZLjava/lang/String;Ljava/lang/String;)V", "checkCardNumberValid", "()Z", "getCardNumberTips", "()Ljava/lang/String;", "checkExpireDateValid", "getExpireDateTips", "checkCardHolderNameValid", "getHolderNameTips", "checkCardCVVValid", "getCvvTips", "checkCPFValid", "getCpfTips", "checkBirthValid", "getBirthTips", "checkBizNoValid", "getBizNoTips", "checkPasswordValid", "getPasswordTips", "cardBrand", "setCardType", "(Ljava/lang/String;)V", "Lcom/alibaba/global/payment/ui/pojo/CardInfo;", "info", "setCardInfo", "(Lcom/alibaba/global/payment/ui/pojo/CardInfo;)V", "cardCountry", "setCardCountry", "attached", "Landroid/graphics/Rect;", "visibleRect", "onVisibleChanged", "(ZLandroid/graphics/Rect;)V", "setCardLogo", "(Lcom/alibaba/global/payment/ui/pojo/AddCardData;)V", "setCreditCardFieldHint", "setCardHolderNameRule", "setCardHolderNameDefault", "setCardInputError", "setCardExpiryDateValidationRule", "a", "b", "c", "d", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddCardView.kt\ncom/alibaba/global/payment/ui/widgets/AddCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,797:1\n1#2:798\n*E\n"})
public final class AddCardView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final View f11877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SwitchCompat f11878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ImageView f11881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final View f11882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final CardNumberLayout f11883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final CardHolderNameLayout f11884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final CardDateLayout f11885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final CardCvvLayout f11886j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final TextInputWithPrefixSelectLayout f11887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final TextInputWithPrefixSelectLayout f11888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final TextInputWithPrefixSelectLayout f11889m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final TextInputWithPrefixSelectLayout f11890n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final View f11891o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final RadioButton f11892p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final TextView f11893q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public AddCardData f11894r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public m1 f11895s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public a f11896t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.ui.widgets.i f11897u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final com.alibaba.global.payment.ui.utils.k.b f11898v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final c f11899w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.ui.widgets.k f11900x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.ui.widgets.b f11901y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final n f11902z;

    public interface a {
        boolean H();

        void d(@NotNull CreditCardLocalCachedData.CardFocusKey cardFocusKey);

        void k(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z10, boolean z11);

        void p();

        void u(@NotNull String str, boolean z10);

        void y();
    }

    public static final class b implements TextInputWithPrefixSelectLayout.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Lambda f11903a;

        public b(@NotNull kv1.l<? super String, kotlin.l> lVar) {
            this.f11903a = (Lambda) lVar;
        }

        @Override // com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout.d
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-672745966")) {
                iSurgeon.surgeon$dispatch("-672745966", new Object[]{this, str});
            } else {
                this.f11903a.invoke(str);
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout.d
        public final void b(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1701528035")) {
                iSurgeon.surgeon$dispatch("1701528035", new Object[]{this, Integer.valueOf(i10)});
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout.d
        public final void c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "619327474")) {
                iSurgeon.surgeon$dispatch("619327474", new Object[]{this, str});
            }
        }
    }

    public static final class c implements TextInputWithPrefixSelectLayout.e, CardHolderNameLayout.c, CardDateLayout.f, CardCvvLayout.f, CardNumberLayout.h, View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f11904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final JSONObject f11905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Lambda f11906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11907d;

        public c(@Nullable JSONObject jSONObject, @NotNull String str, @Nullable kv1.l lVar) {
            this.f11904a = str;
            this.f11905b = jSONObject;
            this.f11906c = (Lambda) lVar;
        }

        @Override // com.alibaba.global.payment.ui.widgets.CardDateLayout.f
        public final void a(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "322644028")) {
                iSurgeon.surgeon$dispatch("322644028", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                b(z10);
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout.e
        public final void b(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1591431991")) {
                iSurgeon.surgeon$dispatch("-1591431991", new Object[]{this, Boolean.valueOf(z10)});
                return;
            }
            Lambda lambda = this.f11906c;
            if (lambda != null) {
                lambda.invoke(Boolean.valueOf(z10));
            }
            String str = this.f11904a;
            JSONObject jSONObject = this.f11905b;
            if (z10) {
                this.f11907d = System.currentTimeMillis();
                com.alibaba.global.payment.sdk.util.q.c(jSONObject, str, null);
                return;
            }
            com.alibaba.global.payment.sdk.util.q.f(jSONObject, str + "_Time", kotlin.collections.i0.k(new Pair[]{new Pair("inputTime", String.valueOf(System.currentTimeMillis() - this.f11907d))}));
        }

        @Override // com.alibaba.global.payment.ui.widgets.CardNumberLayout.h
        public final void c(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "504119794")) {
                iSurgeon.surgeon$dispatch("504119794", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                b(z10);
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.CardHolderNameLayout.c
        public final void d(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-863790910")) {
                iSurgeon.surgeon$dispatch("-863790910", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                b(z10);
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.CardCvvLayout.f
        public final void e(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "944389636")) {
                iSurgeon.surgeon$dispatch("944389636", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                b(z10);
            }
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(@Nullable View view, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1937417261")) {
                iSurgeon.surgeon$dispatch("1937417261", new Object[]{this, view, Boolean.valueOf(z10)});
            } else {
                b(z10);
            }
        }
    }

    public interface d {
        void a();
    }

    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11908a;

        static {
            int[] iArr = new int[CreditCardLocalCachedData.CardFocusKey.values().length];
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.EXPIRE_DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.CVV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.CPF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.BIRTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.BIZNO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.PASSWORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CreditCardLocalCachedData.CardFocusKey.NO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f11908a = iArr;
        }
    }

    public static final class f implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11909a;

        public f(AddCardData addCardData) {
            this.f11909a = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1839355893")) {
                iSurgeon.surgeon$dispatch("-1839355893", new Object[]{this});
            } else {
                com.alibaba.global.payment.sdk.util.q.e(this.f11909a.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "cpf_validate")}));
            }
        }
    }

    public static final class g implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11911b;

        public g(AddCardData addCardData) {
            this.f11911b = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2074394098")) {
                iSurgeon.surgeon$dispatch("-2074394098", new Object[]{this});
                return;
            }
            String inputTextString = AddCardView.this.f11889m.getInputTextString();
            AddCardData addCardData = this.f11911b;
            if (inputTextString == null || inputTextString.length() == 0) {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "bizNo_empty")}));
            } else {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "bizNo_validate")}));
            }
        }
    }

    public static final class h implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11913b;

        public h(AddCardData addCardData) {
            this.f11913b = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "632225296")) {
                iSurgeon.surgeon$dispatch("632225296", new Object[]{this});
                return;
            }
            String inputTextString = AddCardView.this.f11888l.getInputTextString();
            AddCardData addCardData = this.f11913b;
            if (inputTextString == null || inputTextString.length() == 0) {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "birth_empty")}));
            } else {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "birth_validate")}));
            }
        }
    }

    public static final class i implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11914a;

        public i(AddCardData addCardData) {
            this.f11914a = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1985534993")) {
                iSurgeon.surgeon$dispatch("1985534993", new Object[]{this});
            } else {
                com.alibaba.global.payment.sdk.util.q.e(this.f11914a.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "password_empty")}));
            }
        }
    }

    public static final class j implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11916b;

        public j(AddCardData addCardData) {
            this.f11916b = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "124196424")) {
                iSurgeon.surgeon$dispatch("124196424", new Object[]{this});
                return;
            }
            String cardNumber = AddCardView.this.f11883g.getCardNumber();
            AddCardData addCardData = this.f11916b;
            if (cardNumber == null || cardNumber.length() == 0) {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_no_empty")}));
            } else {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_no_validate")}));
            }
        }
    }

    public static final class k implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11918b;

        public k(AddCardData addCardData) {
            this.f11918b = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1477506121")) {
                iSurgeon.surgeon$dispatch("1477506121", new Object[]{this});
                return;
            }
            AddCardView addCardView = AddCardView.this;
            String fullName = addCardView.f11884h.getFullName();
            AddCardData addCardData = this.f11918b;
            if (fullName == null || fullName.length() == 0) {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_holder_empty")}));
            } else {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_holder_validate"), new Pair("cardBinCountry", addCardView.f11884h.getCardCountry())}));
            }
        }
    }

    public static final class l implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11920b;

        public l(AddCardData addCardData) {
            this.f11920b = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1242467916")) {
                iSurgeon.surgeon$dispatch("1242467916", new Object[]{this});
                return;
            }
            String dateString = AddCardView.this.f11885i.getDateString();
            AddCardData addCardData = this.f11920b;
            if (dateString == null || dateString.length() == 0) {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_expire_empty")}));
            } else {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_expire_validate")}));
            }
        }
    }

    public static final class m implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AddCardData f11922b;

        public m(AddCardData addCardData) {
            this.f11922b = addCardData;
        }

        @Override // com.alibaba.global.payment.ui.widgets.AddCardView.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1007429711")) {
                iSurgeon.surgeon$dispatch("1007429711", new Object[]{this});
                return;
            }
            String cvvString = AddCardView.this.f11886j.getCvvString();
            AddCardData addCardData = this.f11922b;
            if (cvvString == null || cvvString.length() == 0) {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_cvv_empty")}));
            } else {
                com.alibaba.global.payment.sdk.util.q.e(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", "card_cvv_length")}));
            }
        }
    }

    public static final class n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public n() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "623350832")) {
                iSurgeon.surgeon$dispatch("623350832", new Object[]{this});
                return;
            }
            AddCardView addCardView = AddCardView.this;
            addCardView.f11878b.setChecked(true);
            addCardView.o();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1460917828")) {
                iSurgeon.surgeon$dispatch("1460917828", new Object[]{this});
                return;
            }
            AddCardView addCardView = AddCardView.this;
            addCardView.o();
            AddCardData addCardData = addCardView.f11894r;
            com.alibaba.global.payment.sdk.util.q.c(addCardData != null ? addCardData.ut : null, "saveCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "false")}));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(AddCardView addCardView, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206911277")) {
            iSurgeon.surgeon$dispatch("-1206911277", new Object[]{addCardView, textView});
            return;
        }
        a aVar = addCardView.f11896t;
        if (aVar != null) {
            aVar.y();
        }
    }

    public static final void access$updateFocusKey(AddCardView addCardView) {
        CreditCardLocalCachedData.CardFocusKey cardFocusKey;
        addCardView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645153853")) {
            iSurgeon.surgeon$dispatch("-1645153853", new Object[]{addCardView});
            return;
        }
        if (addCardView.f11884h.isMyInputFocused()) {
            cardFocusKey = CreditCardLocalCachedData.CardFocusKey.NAME;
        } else if (addCardView.f11885i.isMyInputFocused()) {
            cardFocusKey = CreditCardLocalCachedData.CardFocusKey.EXPIRE_DATE;
        } else if (addCardView.f11886j.isMyInputFocused()) {
            cardFocusKey = CreditCardLocalCachedData.CardFocusKey.CVV;
        } else if (addCardView.f11887k.isMyInputFocused()) {
            cardFocusKey = CreditCardLocalCachedData.CardFocusKey.CPF;
        } else if (addCardView.f11888l.isMyInputFocused()) {
            cardFocusKey = CreditCardLocalCachedData.CardFocusKey.BIRTH;
        } else if (addCardView.f11889m.isMyInputFocused()) {
            cardFocusKey = CreditCardLocalCachedData.CardFocusKey.BIZNO;
        } else if (addCardView.f11890n.isMyInputFocused()) {
            cardFocusKey = CreditCardLocalCachedData.CardFocusKey.PASSWORD;
        } else {
            cardFocusKey = addCardView.f11883g.isMyInputFocused() ? CreditCardLocalCachedData.CardFocusKey.NO : CreditCardLocalCachedData.CardFocusKey.NONE;
        }
        a aVar = addCardView.f11896t;
        if (aVar != null) {
            aVar.d(cardFocusKey);
        }
    }

    public static void b(AddCardView addCardView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458412826")) {
            iSurgeon.surgeon$dispatch("1458412826", new Object[]{addCardView, str});
        } else {
            addCardView.o();
        }
    }

    public static void c(AddCardView addCardView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218737639")) {
            iSurgeon.surgeon$dispatch("-1218737639", new Object[]{addCardView, str});
        } else {
            kotlin.jvm.internal.i.e(str, "newNumber");
            addCardView.n(str);
        }
    }

    public static void d(AddCardView addCardView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066922705")) {
            iSurgeon.surgeon$dispatch("1066922705", new Object[]{addCardView});
            return;
        }
        a aVar = addCardView.f11896t;
        if (aVar != null) {
            aVar.p();
        }
    }

    public static void e(AddCardView addCardView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925511912")) {
            iSurgeon.surgeon$dispatch("-925511912", new Object[]{addCardView, str});
        } else {
            addCardView.o();
        }
    }

    public static void f(AddCardView addCardView, Context context, CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325723831")) {
            iSurgeon.surgeon$dispatch("325723831", new Object[]{addCardView, context, compoundButton, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            AddCardData addCardData = addCardView.f11894r;
            com.alibaba.global.payment.sdk.util.q.c(addCardData != null ? addCardData.ut : null, "saveCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "true")}));
            addCardView.o();
            return;
        }
        AddCardData addCardData2 = addCardView.f11894r;
        AddCardData.SaveCardInfo saveCardInfo = addCardData2 != null ? addCardData2.saveCardInfo : null;
        if (saveCardInfo == null) {
            return;
        }
        if (addCardView.f11895s == null && (context instanceof Activity)) {
            m1 m1Var = new m1();
            m1Var.f12395j = m1Var.new a();
            m1Var.f12396k = m1Var.new b();
            m1Var.f12397l = m1Var.new c();
            m1Var.f12386a = (Activity) context;
            m1Var.f12387b = saveCardInfo;
            addCardView.f11895s = m1Var;
            m1Var.a(addCardView.f11902z);
        }
        m1 m1Var2 = addCardView.f11895s;
        if (m1Var2 != null) {
            m1Var2.b();
        }
    }

    public static void g(AddCardView addCardView, CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303628207")) {
            iSurgeon.surgeon$dispatch("1303628207", new Object[]{addCardView, compoundButton, Boolean.valueOf(z10)});
            return;
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = addCardView.f11889m;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout2 = addCardView.f11888l;
        if (z10) {
            textInputWithPrefixSelectLayout2.setVisibility(8);
            textInputWithPrefixSelectLayout.setVisibility(0);
        } else {
            textInputWithPrefixSelectLayout2.setVisibility(0);
            textInputWithPrefixSelectLayout.setVisibility(8);
        }
        addCardView.o();
    }

    public static void h(AddCardData addCardData, AddCardView addCardView, View view) {
        dp0.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079368157")) {
            iSurgeon.surgeon$dispatch("1079368157", new Object[]{addCardData, addCardView, view});
        } else {
            if (TextUtils.isEmpty(addCardData.helpIconUrl) || (hVar = yj.a.f17351e) == null) {
                return;
            }
            Context context = addCardView.getContext();
            kotlin.jvm.internal.i.e(context, "context");
            rh.g.a(hVar, context, addCardData.helpIconUrl, null, null, 16);
        }
    }

    public static void i(AddCardView addCardView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1515246740")) {
            iSurgeon.surgeon$dispatch("1515246740", new Object[]{addCardView, view});
        } else {
            RadioButton radioButton = addCardView.f11892p;
            radioButton.setChecked(!radioButton.isChecked());
        }
    }

    public static void j(AddCardView addCardView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881033191")) {
            iSurgeon.surgeon$dispatch("-1881033191", new Object[]{addCardView, str});
        } else {
            addCardView.o();
        }
    }

    public static void k(AddCardView addCardView, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951185345")) {
            iSurgeon.surgeon$dispatch("-951185345", new Object[]{addCardView, textView});
            return;
        }
        a aVar = addCardView.f11896t;
        if (aVar != null) {
            aVar.y();
        }
    }

    public static void l(AddCardView addCardView, boolean z10) {
        View viewFocusSearch;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-120266415")) {
            iSurgeon.surgeon$dispatch("-120266415", new Object[]{addCardView, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            com.alibaba.global.payment.sdk.util.k.a("AddCardView", "SoftKeyboardDetector Keyboard shown");
            return;
        }
        CardNumberLayout cardNumberLayout = addCardView.f11883g;
        if (cardNumberLayout.isMyInputFocused() && (viewFocusSearch = cardNumberLayout.focusSearch(130)) != null) {
            viewFocusSearch.requestFocus();
        }
        com.alibaba.global.payment.sdk.util.k.a("AddCardView", "SoftKeyboardDetector Keyboard hide");
    }

    private final void setCardExpiryDateValidationRule(AddCardData data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529396281")) {
            iSurgeon.surgeon$dispatch("-1529396281", new Object[]{this, data});
            return;
        }
        CardExpiryDateValidationData cardExpiryDateValidationData = new CardExpiryDateValidationData();
        cardExpiryDateValidationData.currentMonth = data.currentMonth;
        cardExpiryDateValidationData.currentYear = data.currentYear;
        cardExpiryDateValidationData.limitYear = data.limitYear;
        this.f11885i.setCardExpiryDateValidationData(cardExpiryDateValidationData);
    }

    private final void setCardHolderNameDefault(AddCardData data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433339405")) {
            iSurgeon.surgeon$dispatch("-433339405", new Object[]{this, data});
            return;
        }
        String str = data.cardHolderName;
        if (str != null) {
            this.f11884h.setFullName(str);
        }
    }

    private final void setCardHolderNameRule(AddCardData data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170989482")) {
            iSurgeon.surgeon$dispatch("170989482", new Object[]{this, data});
            return;
        }
        Map<String, List<TextInputFieldData.RegexItemData>> map = data.cardHolderNameRule;
        if (map != null) {
            this.f11884h.setCardHolderNameRule(map);
        }
    }

    private final void setCardInputError(AddCardData data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829183137")) {
            iSurgeon.surgeon$dispatch("-829183137", new Object[]{this, data});
        } else if (data != null) {
            this.f11883g.setCardNumberInputError(data.cardNoErrorMessage);
            this.f11884h.showCardFieldTipsText(data.nameErrorTip, true);
            this.f11885i.showCardFieldTipsText(data.expiredErrorTip, true);
            this.f11886j.showCardFieldTipsText(data.cvvErrorTip, true);
        }
    }

    private final void setCardLogo(AddCardData data) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108739342")) {
            iSurgeon.surgeon$dispatch("-2108739342", new Object[]{this, data});
            return;
        }
        List<CardBrandItem> list = data.cardBrandItemList;
        kotlin.jvm.internal.i.e(list, "data.cardBrandItemList");
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.i.a(((CardBrandItem) next).name, data.cardBrand));
        CardBrandItem cardBrandItem = (CardBrandItem) next;
        this.f11883g.setCardLogo(cardBrandItem != null ? cardBrandItem.icon : null);
    }

    private final void setCreditCardFieldHint(AddCardData data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308141813")) {
            iSurgeon.surgeon$dispatch("308141813", new Object[]{this, data});
            return;
        }
        if (!TextUtils.isEmpty(data.cardNoHint)) {
            this.f11883g.setCardNumberInputHint(data.cardNoHint);
        }
        if (!TextUtils.isEmpty(data.cardHolderHint)) {
            this.f11884h.setInputHint(data.cardHolderHint);
        }
        if (!TextUtils.isEmpty(data.expireDateHint)) {
            this.f11885i.setInputHint(data.expireDateHint);
        }
        if (TextUtils.isEmpty(data.cvvHint)) {
            return;
        }
        this.f11886j.setInputHint(data.cvvHint);
    }

    public final void bindData(@NotNull final AddCardData data, @Nullable CreditCardLocalCachedData cachedData) {
        final int i10;
        int i11;
        boolean z10;
        boolean z11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991049225")) {
            iSurgeon.surgeon$dispatch("1991049225", new Object[]{this, data, cachedData});
            return;
        }
        kotlin.jvm.internal.i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        this.f11894r = data;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "480285142");
        SwitchCompat switchCompat = this.f11878b;
        CardDateLayout cardDateLayout = this.f11885i;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f11889m;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout2 = this.f11888l;
        CardHolderNameLayout cardHolderNameLayout = this.f11884h;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout3 = this.f11887k;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout4 = this.f11890n;
        CardCvvLayout cardCvvLayout = this.f11886j;
        CardNumberLayout cardNumberLayout = this.f11883g;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("480285142", new Object[]{this, data});
        } else {
            boolean zM = m();
            View view = this.f11877a;
            if (zM) {
                view.setVisibility(0);
                this.f11879c.setText(data.saveCardTip);
            } else {
                view.setVisibility(8);
            }
            PaymentMethodItemView paymentMethodItemView = (PaymentMethodItemView) findViewById(2131365331);
            if (data.paymentMethodItem == null) {
                paymentMethodItemView.setVisibility(8);
            } else {
                paymentMethodItemView.setVisibility(0);
                PaymentMethodItemData paymentMethodItemData = data.paymentMethodItem;
                kotlin.jvm.internal.i.e(paymentMethodItemData, "data.paymentMethodItem");
                paymentMethodItemView.bindData(paymentMethodItemData);
            }
            cardNumberLayout.setSupportCardBrandList(data.convertToSupportedItemList());
            boolean zIsEmpty = TextUtils.isEmpty(data.title);
            TextView textView = this.f11880d;
            if (zIsEmpty) {
                textView.setVisibility(8);
                i10 = 0;
            } else {
                i10 = 0;
                textView.setVisibility(0);
                textView.setText(data.title);
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(data.helpIconImage);
            ImageView imageView = this.f11881e;
            if (zIsEmpty2) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(i10);
                dp0.f fVar = yj.a.f17348b;
                if (fVar != null) {
                    fVar.b(imageView, data.helpIconImage);
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i10) {
                            case 0:
                                AddCardView.h((AddCardData) data, (AddCardView) this, view2);
                                break;
                            case 1:
                                com.aliexpress.android.aeaicart.ui.dialog.o.a.a.a.S((com.aliexpress.android.aeaicart.ui.dialog.o.a.a) data, (ReachLimitProduct) this, view2);
                                break;
                            default:
                                HeaderImageProvider.HeaderImageHolder.g0(view2, (com.aliexpress.android.moduleaidetail.ui.headerimage.b) this, (HeaderImageProvider.HeaderImageHolder) data);
                                break;
                        }
                    }
                });
            }
            if (data.needCpf) {
                textInputWithPrefixSelectLayout3.setVisibility(i10);
                textInputWithPrefixSelectLayout3.setTextInputFieldData(data.cpfTxtInput);
                i11 = 8;
            } else {
                i11 = 8;
                textInputWithPrefixSelectLayout3.setVisibility(8);
            }
            boolean zEquals = "KR".equals(data.addCardMode);
            View view2 = this.f11882f;
            if (zEquals) {
                view2.setVisibility(i10);
                cardHolderNameLayout.setVisibility(i11);
                cardCvvLayout.setVisibility(i11);
                this.f11893q.setText(data.bizCardCheckText);
                textInputWithPrefixSelectLayout2.setTextInputFieldData(data.birthTxtInput);
                textInputWithPrefixSelectLayout.setTextInputFieldData(data.bizNoTxtInput);
                textInputWithPrefixSelectLayout4.setTextInputFieldData(data.pwdTxtInput);
                if (data.bizCardCheck) {
                    textInputWithPrefixSelectLayout2.setVisibility(8);
                    textInputWithPrefixSelectLayout.setVisibility(0);
                } else {
                    textInputWithPrefixSelectLayout2.setVisibility(0);
                    textInputWithPrefixSelectLayout.setVisibility(8);
                }
            } else {
                view2.setVisibility(i11);
                if ("false".equals(data.needHolderName)) {
                    cardHolderNameLayout.setVisibility(i11);
                } else {
                    cardHolderNameLayout.setVisibility(i10);
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-89807062")) {
                    iSurgeon3.surgeon$dispatch("-89807062", new Object[]{this, data});
                } else {
                    if (data.disabledCardNumberField) {
                        cardNumberLayout.setCardNumber(data.cardMaskNo);
                        z10 = false;
                        cardNumberLayout.setEnabled(false);
                        z11 = true;
                    } else {
                        z10 = false;
                        z11 = true;
                        cardNumberLayout.setEnabled(true);
                    }
                    if (data.disabledNameField) {
                        cardHolderNameLayout.setFullName("****");
                        cardHolderNameLayout.setEnabled(z10);
                    } else {
                        cardHolderNameLayout.setEnabled(z11);
                    }
                    if (data.disabledExpirationDateField) {
                        cardDateLayout.setExpireDate("**/**");
                        cardDateLayout.setEnabled(z10);
                    } else {
                        cardDateLayout.setEnabled(z11);
                    }
                }
                cardCvvLayout.setVisibility(Boolean.FALSE.equals(data.needShowCvv) ? 8 : 0);
            }
            switchCompat.setOnCheckedChangeListener(null);
            if (m() && data.saveCard) {
                switchCompat.setChecked(true);
            } else {
                switchCompat.setChecked(false);
            }
            setCreditCardFieldHint(data);
            setCardHolderNameRule(data);
            setCardExpiryDateValidationRule(data);
            setCardInputError(data);
            setCardHolderNameDefault(data);
            if (!TextUtils.isEmpty(data.cardBrand)) {
                cardCvvLayout.setCvvGuideCardType(CardTypeEnum.parseFromCardBrand(data.cardBrand));
            }
            setCardLogo(data);
        }
        RadioButton radioButton = this.f11892p;
        if (cachedData != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon4, "-503559514")) {
                if (!TextUtils.isEmpty(cachedData.cardNo)) {
                    cardNumberLayout.setCardNumber(cachedData.cardNo);
                    String str = cachedData.cardNo;
                    kotlin.jvm.internal.i.e(str, "creditCardLocalCachedData.cardNo");
                    n(str);
                }
                if (!TextUtils.isEmpty(cachedData.cardHolderName) && !"false".equals(data.needHolderName)) {
                    cardHolderNameLayout.setFullName(cachedData.cardHolderName);
                }
                if (!TextUtils.isEmpty(cachedData.cardCountry)) {
                    cardHolderNameLayout.setCardCountry(cachedData.cardCountry);
                }
                if (!TextUtils.isEmpty(cachedData.expireDate)) {
                    cardDateLayout.setExpireDate(cachedData.expireDate);
                }
                if (!TextUtils.isEmpty(cachedData.cvv2)) {
                    cardCvvLayout.setCvvString(cachedData.cvv2);
                }
                if (!TextUtils.isEmpty(cachedData.cpf)) {
                    textInputWithPrefixSelectLayout3.setInputTextString(cachedData.cpf);
                }
                if (!TextUtils.isEmpty(cachedData.birth)) {
                    textInputWithPrefixSelectLayout2.setInputTextString(cachedData.birth);
                }
                if (!TextUtils.isEmpty(cachedData.bizNo)) {
                    textInputWithPrefixSelectLayout.setInputTextString(cachedData.bizNo);
                }
                if (cachedData.bizNoChecked) {
                    radioButton.setChecked(true);
                    data.bizCardCheck = true;
                }
                if (!TextUtils.isEmpty(cachedData.password)) {
                    textInputWithPrefixSelectLayout4.setInputTextString(cachedData.password);
                }
                if (m()) {
                    switchCompat.setChecked(cachedData.isSaveCardChecked);
                }
                CreditCardLocalCachedData.CardFocusKey cardFocusKey = cachedData.cardFocusKey;
                switch (cardFocusKey == null ? -1 : e.f11908a[cardFocusKey.ordinal()]) {
                    case 1:
                        cardHolderNameLayout.setRequestFocus();
                        break;
                    case 2:
                        cardDateLayout.requestEditTextFocus();
                        break;
                    case 3:
                        cardCvvLayout.setRequestFocus();
                        break;
                    case 4:
                        textInputWithPrefixSelectLayout3.setRequestFocus();
                        break;
                    case 5:
                        textInputWithPrefixSelectLayout2.setRequestFocus();
                        break;
                    case 6:
                        textInputWithPrefixSelectLayout.setRequestFocus();
                        break;
                    case 7:
                        textInputWithPrefixSelectLayout4.setRequestFocus();
                        break;
                    case 8:
                        cardNumberLayout.setRequestFocus();
                        break;
                }
            } else {
                iSurgeon4.surgeon$dispatch("-503559514", new Object[]{this, cachedData, data});
            }
        }
        setCardLogo(data);
        if (data.saveCardVisible) {
            switchCompat.setOnCheckedChangeListener(this.f11901y);
        }
        cardNumberLayout.setOnErrorListener(new j(data));
        cardNumberLayout.setOnCardNumberChangedListener(this.f11897u);
        cardNumberLayout.setOnCardNumberFocusChangedListener(this.f11899w);
        cardNumberLayout.setOnCardOcrClickListener(this.f11900x);
        cardHolderNameLayout.setOnErrorListener(new k(data));
        cardHolderNameLayout.setOnCardHolderNameChangedListener(new com.alibaba.global.payment.ui.widgets.a(this));
        AddCardData addCardData = this.f11894r;
        cardHolderNameLayout.setOnCardHolderNameFocusChangeListener(new c(addCardData != null ? addCardData.ut : null, "Holder", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-2048446189")) {
                    iSurgeon5.surgeon$dispatch("-2048446189", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    AddCardView.access$updateFocusKey(AddCardView.this);
                }
            }
        }));
        cardDateLayout.setOnErrorListener(new l(data));
        cardDateLayout.setOnCardExpiredDataChangedListener(new com.alibaba.global.payment.ui.widgets.d(this));
        AddCardData addCardData2 = this.f11894r;
        cardDateLayout.setOnCardExpiredDataFocusChangedListener(new c(addCardData2 != null ? addCardData2.ut : null, "Expire", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1366312086")) {
                    iSurgeon5.surgeon$dispatch("1366312086", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    AddCardView.access$updateFocusKey(AddCardView.this);
                }
            }
        }));
        cardCvvLayout.setOnErrorListener(new m(data));
        cardCvvLayout.setOnCardCVVChangedListener(new com.alibaba.global.payment.ui.widgets.e(this));
        AddCardData addCardData3 = this.f11894r;
        cardCvvLayout.setOnCardCVVFocusChangedListener(new c(addCardData3 != null ? addCardData3.ut : null, "Cvv", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.11
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "890176082")) {
                    iSurgeon5.surgeon$dispatch("890176082", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    AddCardView.access$updateFocusKey(AddCardView.this);
                }
            }
        }));
        textInputWithPrefixSelectLayout3.setOnErrorListener(new f(data));
        textInputWithPrefixSelectLayout3.setOnTextInputWithPrefixListener(new b(new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.13
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "291855690")) {
                    iSurgeon5.surgeon$dispatch("291855690", new Object[]{this, str2});
                } else {
                    AddCardView.this.o();
                }
            }
        }));
        textInputWithPrefixSelectLayout.setOnTextInputWithPrefixListener(new b(new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.14
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "303171817")) {
                    iSurgeon5.surgeon$dispatch("303171817", new Object[]{this, str2});
                } else {
                    AddCardView.this.o();
                }
            }
        }));
        textInputWithPrefixSelectLayout.setOnErrorListener(new g(data));
        textInputWithPrefixSelectLayout2.setOnTextInputWithPrefixListener(new b(new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.16
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "325804071")) {
                    iSurgeon5.surgeon$dispatch("325804071", new Object[]{this, str2});
                } else {
                    AddCardView.this.o();
                }
            }
        }));
        textInputWithPrefixSelectLayout2.setOnErrorListener(new h(data));
        textInputWithPrefixSelectLayout4.setOnErrorListener(new i(data));
        textInputWithPrefixSelectLayout4.setOnTextInputWithPrefixListener(new b(new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.19
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "359752452")) {
                    iSurgeon5.surgeon$dispatch("359752452", new Object[]{this, str2});
                } else {
                    AddCardView.this.o();
                }
            }
        }));
        AddCardData addCardData4 = this.f11894r;
        textInputWithPrefixSelectLayout3.setOnTextInputWithPrefixFocusChangeListener(new c(addCardData4 != null ? addCardData4.ut : null, "Cpf", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.20
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "678020464")) {
                    iSurgeon5.surgeon$dispatch("678020464", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    AddCardView.access$updateFocusKey(AddCardView.this);
                }
            }
        }));
        AddCardData addCardData5 = this.f11894r;
        textInputWithPrefixSelectLayout2.setOnTextInputWithPrefixFocusChangeListener(new c(addCardData5 != null ? addCardData5.ut : null, "Birth", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.21
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "384617457")) {
                    iSurgeon5.surgeon$dispatch("384617457", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    AddCardView.access$updateFocusKey(AddCardView.this);
                }
            }
        }));
        AddCardData addCardData6 = this.f11894r;
        textInputWithPrefixSelectLayout.setOnTextInputWithPrefixFocusChangeListener(new c(addCardData6 != null ? addCardData6.ut : null, "BizNo", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.22
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "91214450")) {
                    iSurgeon5.surgeon$dispatch("91214450", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    AddCardView.access$updateFocusKey(AddCardView.this);
                }
            }
        }));
        AddCardData addCardData7 = this.f11894r;
        textInputWithPrefixSelectLayout4.setOnTextInputWithPrefixFocusChangeListener(new c(addCardData7 != null ? addCardData7.ut : null, "Pwd", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView.bindData.23
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-202188557")) {
                    iSurgeon5.surgeon$dispatch("-202188557", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    AddCardView.access$updateFocusKey(AddCardView.this);
                }
            }
        }));
        cardCvvLayout.setOnDoneClickListener(new com.alibaba.global.payment.ui.widgets.f(this));
        mk.a aVar = new mk.a();
        aVar.a(new az0.a(this, 1));
        textInputWithPrefixSelectLayout4.setDoneClickEventListener(aVar);
        radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.global.payment.ui.widgets.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
                AddCardView.g(this.f12341a, compoundButton, z12);
            }
        });
        final int i12 = 0;
        this.f11891o.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                switch (i12) {
                    case 0:
                        AddCardView.i((AddCardView) this, view3);
                        break;
                    case 1:
                        DeepInsightBarHolder.S((DeepInsightBarHolder) this, view3);
                        break;
                    case 2:
                        ReviewSummaryPageView.e((ReviewSummaryPageView) this, view3);
                        break;
                    case 3:
                        com.aliexpress.android.tracking.ui.dialog.c.d(view3, (com.aliexpress.android.tracking.ui.dialog.c) this);
                        break;
                    case 4:
                        PlusMinusEditText.b((PlusMinusEditText) this);
                        break;
                    case 5:
                        com.aliexpress.module.global.payment.front.ui.k.e((com.aliexpress.module.global.payment.front.ui.k) this, view3);
                        break;
                    case 6:
                        SkyCpfVerifyFragment.O2((SkyCpfVerifyFragment) this, view3);
                        break;
                    default:
                        ((ShareDialogFragment5ShareCode) this).dismissAllowingStateLoss();
                        break;
                }
            }
        });
        o();
    }

    public final boolean checkBirthValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553677014")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("553677014", new Object[]{this})).booleanValue();
        }
        AddCardData addCardData = this.f11894r;
        if ((addCardData != null ? addCardData.birthTxtInput : null) == null || this.f11892p.isChecked()) {
            return true;
        }
        return this.f11888l.checkValid();
    }

    public final boolean checkBizNoValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826732725")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1826732725", new Object[]{this})).booleanValue();
        }
        AddCardData addCardData = this.f11894r;
        if ((addCardData != null ? addCardData.bizNoTxtInput : null) == null || !this.f11892p.isChecked()) {
            return true;
        }
        return this.f11889m.checkValid();
    }

    public final boolean checkCPFValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745029584")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1745029584", new Object[]{this})).booleanValue();
        }
        AddCardData addCardData = this.f11894r;
        if (addCardData == null || !addCardData.needCpf) {
            return true;
        }
        return this.f11887k.checkValid();
    }

    public final boolean checkCardCVVValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262805706")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1262805706", new Object[]{this})).booleanValue();
        }
        AddCardData addCardData = this.f11894r;
        if ("KR".equals(addCardData != null ? addCardData.addCardMode : null)) {
            return true;
        }
        return this.f11886j.checkValid();
    }

    public final boolean checkCardHolderNameValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466719466")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1466719466", new Object[]{this})).booleanValue();
        }
        AddCardData addCardData = this.f11894r;
        if ("KR".equals(addCardData != null ? addCardData.addCardMode : null)) {
            return true;
        }
        AddCardData addCardData2 = this.f11894r;
        if ("false".equals(addCardData2 != null ? addCardData2.needHolderName : null)) {
            return true;
        }
        return this.f11884h.checkValid();
    }

    public final boolean checkCardNumberValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-715961636") ? ((Boolean) iSurgeon.surgeon$dispatch("-715961636", new Object[]{this})).booleanValue() : this.f11883g.checkValid();
    }

    public final boolean checkExpireDateValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1868241360") ? ((Boolean) iSurgeon.surgeon$dispatch("1868241360", new Object[]{this})).booleanValue() : this.f11885i.checkValid();
    }

    public final boolean checkPasswordValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1536481666")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1536481666", new Object[]{this})).booleanValue();
        }
        AddCardData addCardData = this.f11894r;
        if ((addCardData != null ? addCardData.pwdTxtInput : null) != null) {
            return this.f11890n.checkValid();
        }
        return true;
    }

    @Nullable
    public final String getBirthTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042216142")) {
            return (String) iSurgeon.surgeon$dispatch("2042216142", new Object[]{this});
        }
        CharSequence tips = this.f11888l.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    @Nullable
    public final String getBizNoTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689122493")) {
            return (String) iSurgeon.surgeon$dispatch("-1689122493", new Object[]{this});
        }
        CharSequence tips = this.f11889m.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    @Nullable
    public final String getCardNumberTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331813424")) {
            return (String) iSurgeon.surgeon$dispatch("331813424", new Object[]{this});
        }
        CharSequence tips = this.f11883g.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    @Nullable
    public final String getCpfTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "465037480")) {
            return (String) iSurgeon.surgeon$dispatch("465037480", new Object[]{this});
        }
        CharSequence tips = this.f11887k.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    @Nullable
    public final String getCvvTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775545202")) {
            return (String) iSurgeon.surgeon$dispatch("1775545202", new Object[]{this});
        }
        CharSequence tips = this.f11886j.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    @Nullable
    public final String getExpireDateTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381660964")) {
            return (String) iSurgeon.surgeon$dispatch("1381660964", new Object[]{this});
        }
        CharSequence tips = this.f11885i.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    @Nullable
    public final String getHolderNameTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136614926")) {
            return (String) iSurgeon.surgeon$dispatch("2136614926", new Object[]{this});
        }
        CharSequence tips = this.f11884h.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    @Nullable
    public final String getPasswordTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311469394")) {
            return (String) iSurgeon.surgeon$dispatch("311469394", new Object[]{this});
        }
        CharSequence tips = this.f11890n.getTips();
        if (tips != null) {
            return tips.toString();
        }
        return null;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-685691769")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-685691769", new Object[]{this})).booleanValue();
        }
        AddCardData addCardData = this.f11894r;
        if (addCardData != null) {
            return addCardData.saveCardVisible;
        }
        return false;
    }

    public final void n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175415858")) {
            iSurgeon.surgeon$dispatch("-175415858", new Object[]{this, str});
            return;
        }
        this.f11886j.setCvvGuideCardType(UltronCreditCardValidationUtil.a(str));
        if (UltronCreditCardValidationUtil.d(str) != UltronCardFieldValidationErrorTypeEnum.SUCCESS) {
            this.f11883g.clearCardLogo();
        }
        o();
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1411264886")) {
            iSurgeon.surgeon$dispatch("1411264886", new Object[]{this});
            return;
        }
        String cardNumber = this.f11883g.getCardNumber();
        String fullName = this.f11884h.getFullName();
        String dateString = this.f11885i.getDateString();
        String cvvString = this.f11886j.getCvvString();
        String inputTextString = this.f11887k.getInputTextString();
        String inputTextString2 = this.f11888l.getInputTextString();
        String inputTextString3 = this.f11889m.getInputTextString();
        String inputTextString4 = this.f11890n.getInputTextString();
        a aVar = this.f11896t;
        if (aVar != null) {
            kotlin.jvm.internal.i.e(cardNumber, "cardNumber");
            kotlin.jvm.internal.i.e(fullName, WVPluginManager.KEY_NAME);
            kotlin.jvm.internal.i.e(dateString, "date");
            kotlin.jvm.internal.i.e(cvvString, "cvv");
            aVar.k(cardNumber, fullName, dateString, cvvString, inputTextString, inputTextString2, inputTextString3, inputTextString4, this.f11892p.isChecked(), this.f11878b.isChecked());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037086168")) {
            iSurgeon.surgeon$dispatch("-1037086168", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        com.alibaba.global.payment.ui.utils.k.b bVar = this.f11898v;
        if (bVar != null) {
            bVar.execute();
        }
    }

    public final void onVisibleChanged(boolean attached, @Nullable Rect visibleRect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938487145")) {
            iSurgeon.surgeon$dispatch("-1938487145", new Object[]{this, Boolean.valueOf(attached), visibleRect});
            return;
        }
        CardNumberLayout cardNumberLayout = this.f11883g;
        if (attached) {
            cardNumberLayout.setOnCardNumberFocusChangedListener(this.f11899w);
        } else {
            cardNumberLayout.setOnCardNumberFocusChangedListener(null);
        }
    }

    public final void setAddCardViewListener(@Nullable a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1520066625")) {
            iSurgeon.surgeon$dispatch("1520066625", new Object[]{this, listener});
        } else {
            this.f11896t = listener;
        }
    }

    public final void setCardCountry(@NotNull String cardCountry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936834809")) {
            iSurgeon.surgeon$dispatch("936834809", new Object[]{this, cardCountry});
        } else {
            kotlin.jvm.internal.i.f(cardCountry, "cardCountry");
            this.f11884h.setCardCountry(cardCountry);
        }
    }

    public final void setCardInfo(@NotNull CardInfo info) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467482456")) {
            iSurgeon.surgeon$dispatch("-1467482456", new Object[]{this, info});
            return;
        }
        kotlin.jvm.internal.i.f(info, "info");
        int length = info.ocrType.length();
        String str = CodeInputView.EMPTY_TEXT;
        if (length > 0 && !kotlin.jvm.internal.i.a(info.ocrType, OcrConfigData.TYPE_LEGACY)) {
            String str2 = info.holderName;
            if (str2 == null) {
                str2 = CodeInputView.EMPTY_TEXT;
            }
            this.f11884h.setFullName(str2, true);
            String str3 = info.expireTime;
            if (str3 == null) {
                str3 = CodeInputView.EMPTY_TEXT;
            }
            this.f11885i.setExpireDate(str3, true);
            z10 = false;
        }
        String str4 = info.bankNumber;
        if (str4 != null) {
            str = str4;
        }
        CardNumberLayout cardNumberLayout = this.f11883g;
        cardNumberLayout.setCardNumber(str);
        cardNumberLayout.setRequestFocus(z10);
    }

    public final void setCardOcrEnabled(boolean enable, @NotNull String bizScene, @Nullable String bubbleTip) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306404774")) {
            iSurgeon.surgeon$dispatch("1306404774", new Object[]{this, Boolean.valueOf(enable), bizScene, bubbleTip});
        } else {
            kotlin.jvm.internal.i.f(bizScene, "bizScene");
            this.f11883g.setCardOcrEnabled(enable, bizScene, bubbleTip);
        }
    }

    public final void setCardType(@NotNull String cardBrand) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200446005")) {
            iSurgeon.surgeon$dispatch("1200446005", new Object[]{this, cardBrand});
        } else {
            kotlin.jvm.internal.i.f(cardBrand, "cardBrand");
            this.f11886j.setCvvGuideCardType(CardTypeEnum.parseFromCardBrand(cardBrand));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r6v21, types: [com.alibaba.global.payment.ui.widgets.b] */
    @JvmOverloads
    public AddCardView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        this.f11897u = new com.alibaba.global.payment.ui.widgets.i(this);
        LayoutInflater.from(context).inflate(2131560322, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131362819);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.cnl_cardnumber)");
        this.f11883g = (CardNumberLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(2131362758);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.chnl_cardname)");
        this.f11884h = (CardHolderNameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131362757);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.chnl_carddate)");
        this.f11885i = (CardDateLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131362690);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.ccl_cardcvv)");
        this.f11886j = (CardCvvLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131366776);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.textinput_cpf)");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = (TextInputWithPrefixSelectLayout) viewFindViewById5;
        this.f11887k = textInputWithPrefixSelectLayout;
        View viewFindViewById6 = findViewById(2131366773);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.textinput_birth)");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout2 = (TextInputWithPrefixSelectLayout) viewFindViewById6;
        this.f11888l = textInputWithPrefixSelectLayout2;
        View viewFindViewById7 = findViewById(2131366774);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.textinput_biz_no)");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout3 = (TextInputWithPrefixSelectLayout) viewFindViewById7;
        this.f11889m = textInputWithPrefixSelectLayout3;
        View viewFindViewById8 = findViewById(2131366779);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.textinput_password)");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout4 = (TextInputWithPrefixSelectLayout) viewFindViewById8;
        this.f11890n = textInputWithPrefixSelectLayout4;
        View viewFindViewById9 = findViewById(2131368396);
        kotlin.jvm.internal.i.e(viewFindViewById9, "findViewById(R.id.view_need_bind_card_container)");
        this.f11877a = viewFindViewById9;
        View viewFindViewById10 = findViewById(2131366625);
        kotlin.jvm.internal.i.e(viewFindViewById10, "findViewById(R.id.switch_need_bind_card_to_ae)");
        this.f11878b = (SwitchCompat) viewFindViewById10;
        View viewFindViewById11 = findViewById(2131367090);
        kotlin.jvm.internal.i.e(viewFindViewById11, "findViewById(R.id.tv_bind_card_description)");
        this.f11879c = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(2131366771);
        kotlin.jvm.internal.i.e(viewFindViewById12, "findViewById(R.id.text_title)");
        this.f11880d = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(2131366772);
        kotlin.jvm.internal.i.e(viewFindViewById13, "findViewById(R.id.text_title_icon)");
        this.f11881e = (ImageView) viewFindViewById13;
        View viewFindViewById14 = findViewById(2131365667);
        kotlin.jvm.internal.i.e(viewFindViewById14, "findViewById(R.id.radio_biz_card_check)");
        this.f11892p = (RadioButton) viewFindViewById14;
        View viewFindViewById15 = findViewById(2131366757);
        kotlin.jvm.internal.i.e(viewFindViewById15, "findViewById(R.id.text_biz_card_check)");
        this.f11893q = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(2131364498);
        kotlin.jvm.internal.i.e(viewFindViewById16, "findViewById(R.id.layout_mode_kr)");
        this.f11882f = viewFindViewById16;
        View viewFindViewById17 = findViewById(2131365668);
        kotlin.jvm.internal.i.e(viewFindViewById17, "findViewById(R.id.radio_biz_card_check_layout)");
        this.f11891o = viewFindViewById17;
        textInputWithPrefixSelectLayout.setInputLayoutBackground(2131232053);
        textInputWithPrefixSelectLayout2.setInputLayoutBackground(2131232053);
        textInputWithPrefixSelectLayout3.setInputLayoutBackground(2131232053);
        textInputWithPrefixSelectLayout4.setInputLayoutBackground(2131232053);
        if (context instanceof Activity) {
            this.f11898v = com.alibaba.global.payment.ui.utils.k.b((Activity) context, new com.alibaba.global.payment.ui.widgets.j(this));
        }
        AddCardData addCardData = this.f11894r;
        this.f11899w = new c(addCardData != null ? addCardData.ut : null, "No", new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.AddCardView$mCardNumberFocusChangedListener$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z10) {
                AddCardView.a aVar;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-794777160")) {
                    iSurgeon.surgeon$dispatch("-794777160", new Object[]{this, Boolean.valueOf(z10)});
                    return;
                }
                AddCardView.a aVar2 = this.this$0.f11896t;
                if (!(aVar2 != null ? aVar2.H() : false) && !z10 && this.this$0.f11883g.checkCardNumberValid(false)) {
                    String cardNumber = this.this$0.f11883g.getCardNumber();
                    this.this$0.o();
                    if (!TextUtils.isEmpty(cardNumber) && (aVar = this.this$0.f11896t) != null) {
                        kotlin.jvm.internal.i.e(cardNumber, "cardNumberWithFormat");
                        aVar.u(cardNumber, z10);
                    }
                }
                AddCardView.access$updateFocusKey(this.this$0);
            }
        });
        this.f11900x = new com.alibaba.global.payment.ui.widgets.k(this);
        this.f11901y = new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.global.payment.ui.widgets.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                AddCardView.f(this.f12317a, context, compoundButton, z10);
            }
        };
        this.f11902z = new n();
    }

    public /* synthetic */ AddCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
