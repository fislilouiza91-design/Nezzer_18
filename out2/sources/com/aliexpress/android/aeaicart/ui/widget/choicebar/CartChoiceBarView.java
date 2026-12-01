package com.aliexpress.android.aeaicart.ui.widget.choicebar;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.CssStyle;
import com.aliexpress.android.aeaicart.types.choicebar.ChoiceBarBean;
import com.aliexpress.android.aeaicart.types.choicebar.PointBean;
import com.aliexpress.android.aeaicart.types.choicebar.ProgressInfo;
import com.aliexpress.android.aeaicart.types.choicebar.PromotionChoiceCart;
import com.aliexpress.android.aeaicart.types.summary.DiscountReplacement;
import com.aliexpress.android.aeaicart.ui.dialog.g0;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.aeaicart.usecase.o;
import com.aliexpress.android.aeflash.health.t;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.home.debug.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vu.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\u0018\u0000 O2\u00020\u0001:\u0002P3B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0004\u0010\tJA\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00122\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0012H\u0014¢\u0006\u0004\b+\u0010\u001bJ\u0019\u0010.\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u001eR0\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010B\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010H\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\u001eR*\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u00102¨\u0006Q"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/choicebar/CartChoiceBarView;", "Lcom/aliexpress/android/aeaicart/ui/widget/choicebar/ChoiceBarBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "(Landroid/content/Context;Ljava/util/Map;)V", "Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "choiceBar", "Lcom/alibaba/fastjson/JSONObject;", "sourceData", InitSecurityBridge.BLANK_STRING, "noBreath", "fromCache", "Lkotlin/Function0;", "Lkotlin/l;", "autoPopup", "setData", "(Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;Lcom/alibaba/fastjson/JSONObject;ZLjava/lang/Boolean;Lkv1/a;)V", "Lke/f;", "spmPageTrack", "setPageTrack", "(Lke/f;)V", "activeIconAnimation", "()V", "isDismiss", "notifyPopUpWindowDismiss", "(Z)V", "Landroid/view/View$OnClickListener;", "addToCartAction", "setAddToCartAction", "(Landroid/view/View$OnClickListener;)V", "Lkotlin/Function2;", "clickAction", "setCheckOutAction", "(Lkv1/p;)V", "Ltu/l;", "popupListener", "setOnPopupListener", "(Ltu/l;)V", "onDetachedFromWindow", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "function", "setOnDetachWindow", "(Lkv1/a;)V", "b", "changeWhiteViewBg", "m", "Ljava/util/Map;", "getMParams", "()Ljava/util/Map;", "setMParams", "(Ljava/util/Map;)V", "mParams", "o", "Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "getCurData", "()Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "setCurData", "(Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;)V", "curData", "p", "Z", "getMIsPopupWindowDismiss", "()Z", "setMIsPopupWindowDismiss", "mIsPopupWindowDismiss", "t", "Lkv1/a;", "getDetachFun", "()Lkv1/a;", "setDetachFun", "detachFun", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartChoiceBarView extends ChoiceBarBaseView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int PROGRESS_DURATION = 600;
    public static final int SHOW_ANIMATION_INTERVAL = 86400000;

    @NotNull
    public static final String SP_CHOICE_KEY_INTERVAL = "interval";

    @NotNull
    public static final String SP_SHOP_CART_FILE_NAME = "shop_cart";

    @NotNull
    public static final String spaceAfterAmount = "  ";

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Map<String, String> mParams;

    @Nullable
    public f n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public ChoiceBarBean curData;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean mIsPopupWindowDismiss;

    @Nullable
    public View.OnClickListener q;

    @Nullable
    public p<? super Boolean, ? super String, l> r;

    @Nullable
    public tu.l s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public a<l> detachFun;

    public static final class b extends Animation {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ProgressBar a;
        public final int b;
        public final int c;

        public b(@NotNull ProgressBar progressBar, int i, int i2) {
            this.a = progressBar;
            this.b = i;
            this.c = i2;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, @Nullable Transformation transformation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1419768963")) {
                iSurgeon.surgeon$dispatch("-1419768963", new Object[]{this, Float.valueOf(f), transformation});
                return;
            }
            super.applyTransformation(f, transformation);
            int i = this.b;
            this.a.setProgress((int) (((this.c - i) * f) + i));
        }
    }

    public static final class c implements Animation.AnimationListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ProgressBar a;
        public final /* synthetic */ int b;
        public final /* synthetic */ float c;

        public c(ProgressBar progressBar, int i, float f) {
            this.a = progressBar;
            this.b = i;
            this.c = f;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1144099741")) {
                iSurgeon.surgeon$dispatch("1144099741", new Object[]{this, animation});
            } else {
                this.a.setProgress((int) Math.ceil(this.c));
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1497683273")) {
                iSurgeon.surgeon$dispatch("-1497683273", new Object[]{this, animation});
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1536576586")) {
                iSurgeon.surgeon$dispatch("-1536576586", new Object[]{this, animation});
            } else {
                this.a.setProgress(this.b);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CartChoiceBarView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.mIsPopupWindowDismiss = true;
        LayoutInflater.from(context).inflate(2131559447, (ViewGroup) this, true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void c(CartChoiceBarView cartChoiceBarView, List list, int i, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610054200")) {
            iSurgeon.surgeon$dispatch("1610054200", new Object[]{cartChoiceBarView, list, Integer.valueOf(i), Float.valueOf(f)});
            return;
        }
        try {
            Context context = cartChoiceBarView.getContext();
            i.e(context, "context");
            cartChoiceBarView.u(context, list, i, f);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0131, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void d(CartChoiceBarView cartChoiceBarView, ChoiceBarBean choiceBarBean) {
        String str;
        String str2;
        String str3;
        String str4;
        Object obj;
        Throwable th;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713686130")) {
            iSurgeon.surgeon$dispatch("-1713686130", new Object[]{cartChoiceBarView, choiceBarBean});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1705987323")) {
            iSurgeon2.surgeon$dispatch("-1705987323", new Object[]{cartChoiceBarView, choiceBarBean});
            return;
        }
        TextView textView = (TextView) cartChoiceBarView.findViewById(2131367211);
        ProgressBar progressBar = (ProgressBar) cartChoiceBarView.findViewById(2131365343);
        ProgressBar progressBar2 = (ProgressBar) cartChoiceBarView.findViewById(2131365344);
        ConstraintLayout constraintLayout = (ConstraintLayout) cartChoiceBarView.findViewById(2131362788);
        if (choiceBarBean.skuCount <= 0) {
            i.e(progressBar2, "pbWithoutPoints");
            cartChoiceBarView.t(progressBar2, 5.0f);
            i.e(constraintLayout, "clProgressBarWithPoints");
            cartChoiceBarView.t(constraintLayout, 5.0f);
            String str5 = choiceBarBean.emptyCartText;
            textView.setText(str5 != null ? com.aliexpress.htmlspannable.a.a(textView, str5) : null);
            return;
        }
        ChoiceBarBean.GoodsCost goodsCost = choiceBarBean.goodsCost;
        CssStyle cssStyle = goodsCost != null ? goodsCost.cssStyle : null;
        String str6 = InitSecurityBridge.BLANK_STRING;
        if (goodsCost == null || (str = goodsCost.formattedAmount) == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        ChoiceBarBean.FreightCost freightCost = choiceBarBean.freightCost;
        CssStyle cssStyle2 = freightCost != null ? freightCost.cssStyle : null;
        if (freightCost == null || (str2 = freightCost.formattedAmount) == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        try {
            boolean z = (cartChoiceBarView.measureWidthByCssStyle(15, cssStyle, str) + cartChoiceBarView.measureWidthByCssStyle(12, cssStyle, spaceAfterAmount)) + cartChoiceBarView.measureWidthByCssStyle(12, cssStyle2, str2) > Math.max(progressBar.getWidth(), progressBar2.getWidth());
            if (z) {
                str6 = "\n";
            }
            SpannableString spannableString = new SpannableString(str + spaceAfterAmount.concat(str6) + str2);
            String str7 = str;
            String str8 = str2;
            try {
                ChoiceBarBaseView.setStyleSpan$default(cartChoiceBarView, spannableString, str7, z ? 12 : 15, cssStyle, 0, 0, 32, null);
                str4 = str7;
                try {
                    str3 = str8;
                    try {
                        cartChoiceBarView.setStyleSpan(spannableString, str3, 12, cssStyle2, spannableString.length() - str8.length(), spannableString.length());
                        textView.setText(spannableString);
                        if (z) {
                            cartChoiceBarView.t(progressBar2, 2.0f);
                            i.e(constraintLayout, "clProgressBarWithPoints");
                            cartChoiceBarView.t(constraintLayout, 2.0f);
                        } else {
                            cartChoiceBarView.t(progressBar2, 5.0f);
                            i.e(constraintLayout, "clProgressBarWithPoints");
                            cartChoiceBarView.t(constraintLayout, 5.0f);
                        }
                        obj = Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        th = th2;
                        obj = Result.constructor-impl(g.a(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str3 = str8;
                    obj = Result.constructor-impl(g.a(th));
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        textView.setText(str4 + ' ' + str3);
                        com.aliexpress.service.utils.l.d("ChoiceBarBindContent", th, new Object[0]);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str4 = str7;
            }
        } catch (Throwable th5) {
            th = th5;
            str3 = str2;
            str4 = str;
        }
        th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            textView.setText(str4 + ' ' + str3);
            com.aliexpress.service.utils.l.d("ChoiceBarBindContent", th, new Object[0]);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void e(final CartChoiceBarView cartChoiceBarView, ChoiceBarBean choiceBarBean, a aVar, Boolean bool) {
        ProgressInfo progressInfo;
        String str;
        int i;
        Object obj;
        String str2;
        ProgressInfo progressInfo2;
        String str3;
        ProgressInfo progressInfo3;
        int i2 = 0;
        int i3 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634373959")) {
            iSurgeon.surgeon$dispatch("-1634373959", new Object[]{cartChoiceBarView, choiceBarBean, aVar, bool});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-104645053")) {
            iSurgeon2.surgeon$dispatch("-104645053", new Object[]{cartChoiceBarView, choiceBarBean, aVar, bool});
            return;
        }
        PromotionChoiceCart promotionChoiceCart = choiceBarBean.promotionCardVO;
        final List<PointBean> list = (promotionChoiceCart == null || (progressInfo3 = promotionChoiceCart.progressInfo) == null) ? null : progressInfo3.points;
        ProgressBar progressBar = (ProgressBar) cartChoiceBarView.findViewById(2131365343);
        ProgressBar progressBar2 = (ProgressBar) cartChoiceBarView.findViewById(2131365344);
        ConstraintLayout constraintLayout = (ConstraintLayout) cartChoiceBarView.findViewById(2131362788);
        FrameLayout frameLayout = (FrameLayout) cartChoiceBarView.findViewById(2131363528);
        if (list != null) {
            list.size();
        }
        List<PointBean> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            int progress = progressBar2.getProgress();
            PromotionChoiceCart promotionChoiceCart2 = choiceBarBean.promotionCardVO;
            float f = (promotionChoiceCart2 == null || (progressInfo = promotionChoiceCart2.progressInfo) == null || (str = progressInfo.progress) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : Float.parseFloat(str);
            cartChoiceBarView.o(f, aVar);
            progressBar.setProgress((int) f);
            constraintLayout.setVisibility(8);
            progressBar2.setVisibility(0);
            cartChoiceBarView.r(progressBar2, progress, f);
            return;
        }
        final int progress2 = progressBar.getProgress();
        PromotionChoiceCart promotionChoiceCart3 = choiceBarBean.promotionCardVO;
        final float f2 = (promotionChoiceCart3 == null || (progressInfo2 = promotionChoiceCart3.progressInfo) == null || (str3 = progressInfo2.progress) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : Float.parseFloat(str3);
        cartChoiceBarView.o(f2, aVar);
        progressBar2.setProgress((int) f2);
        constraintLayout.setVisibility(0);
        progressBar2.setVisibility(8);
        frameLayout.removeAllViews();
        Iterator<T> it = list.iterator();
        while (true) {
            i = 100;
            if (!it.hasNext()) {
                break;
            }
            PointBean pointBean = (PointBean) it.next();
            float f3 = (pointBean == null || (str2 = pointBean.location) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : Float.parseFloat(str2);
            boolean z = ((float) progress2) >= ((float) 100) * f3;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1877112024")) {
                Float fValueOf = Float.valueOf(f3);
                Boolean boolValueOf = Boolean.valueOf(z);
                Object[] objArr = new Object[3];
                objArr[0] = cartChoiceBarView;
                objArr[i3] = fValueOf;
                objArr[2] = boolValueOf;
                iSurgeon3.surgeon$dispatch("-1877112024", objArr);
            } else {
                AppCompatTextView appCompatTextView = new AppCompatTextView(cartChoiceBarView.getContext());
                appCompatTextView.setTextAppearance(cartChoiceBarView.getContext(), 2131952405);
                appCompatTextView.setText(cartChoiceBarView.getContext().getString(2131888602));
                appCompatTextView.setTextColor(Color.parseColor("#000000"));
                appCompatTextView.setTextSize(i3, 11.0f);
                appCompatTextView.setTag(Float.valueOf(f3));
                appCompatTextView.setGravity(17);
                appCompatTextView.setBackground(z ? cartChoiceBarView.getContext().getDrawable(2131231174) : cartChoiceBarView.getContext().getDrawable(2131231168));
                ((FrameLayout) cartChoiceBarView.findViewById(2131363528)).addView(appCompatTextView);
                int width = ((ProgressBar) cartChoiceBarView.findViewById(2131365343)).getWidth();
                ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
                i.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = c1.c.a(12.0f);
                layoutParams2.width = c1.c.a(12.0f);
                layoutParams2.setMarginStart((int) (width * f3));
                appCompatTextView.setLayoutParams(layoutParams2);
            }
            i3 = 1;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon4, "1108093896")) {
            FrameLayout frameLayout2 = (FrameLayout) cartChoiceBarView.findViewById(2131363528);
            int childCount = frameLayout2.getChildCount();
            if (childCount >= 0) {
                while (true) {
                    View childAt = frameLayout2.getChildAt(i2);
                    final View view = childAt instanceof AppCompatTextView ? (AppCompatTextView) childAt : null;
                    if (view != null) {
                        try {
                            obj = Result.constructor-impl(Float.valueOf(Float.parseFloat(view.getTag().toString())));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(g.a(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        Float f4 = (Float) obj;
                        final float fFloatValue = f4 != null ? f4.floatValue() : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                        float f5 = progress2;
                        long jAbs = (long) ((Math.abs(f5 - (i * fFloatValue)) / Math.abs(f2 - f5)) * 600);
                        Runnable runnable = new Runnable() { // from class: tu.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                CartChoiceBarView.f(view, f2, fFloatValue, cartChoiceBarView);
                            }
                        };
                        if (jAbs > 600) {
                            jAbs = 600;
                        }
                        cartChoiceBarView.postDelayed(runnable, jAbs);
                    }
                    if (i2 == childCount) {
                        break;
                    }
                    i2++;
                    i = 100;
                }
            }
        } else {
            iSurgeon4.surgeon$dispatch("1108093896", new Object[]{cartChoiceBarView, Integer.valueOf(progress2), Float.valueOf(f2)});
        }
        cartChoiceBarView.r(progressBar, progress2, f2);
        if (i.a(bool, Boolean.TRUE)) {
            return;
        }
        cartChoiceBarView.postDelayed(new Runnable() { // from class: tu.c
            @Override // java.lang.Runnable
            public final void run() {
                CartChoiceBarView.c(this.a, list, progress2, f2);
            }
        }, 600L);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void f(AppCompatTextView appCompatTextView, float f, float f2, CartChoiceBarView cartChoiceBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29179298")) {
            iSurgeon.surgeon$dispatch("29179298", new Object[]{appCompatTextView, Float.valueOf(f), Float.valueOf(f2), cartChoiceBarView});
        } else {
            appCompatTextView.setBackground(f >= f2 * ((float) 100) ? cartChoiceBarView.getContext().getDrawable(2131231174) : cartChoiceBarView.getContext().getDrawable(2131231168));
        }
    }

    public static void g(int i, ArrayList arrayList, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604956112")) {
            iSurgeon.surgeon$dispatch("1604956112", new Object[]{Integer.valueOf(i), arrayList, dialogInterface});
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((tu.i) arrayList.get(i2)).show();
        }
    }

    public static void h(CartChoiceBarView cartChoiceBarView) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "289202452")) {
            iSurgeon.surgeon$dispatch("289202452", new Object[]{cartChoiceBarView});
            return;
        }
        try {
            ChoiceBarBean curData = cartChoiceBarView.getCurData();
            if (curData != null) {
                cartChoiceBarView.k(curData);
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void i(CartChoiceBarView cartChoiceBarView, boolean z, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717371872")) {
            iSurgeon.surgeon$dispatch("717371872", new Object[]{cartChoiceBarView, Boolean.valueOf(z), str, view});
            return;
        }
        i.f(cartChoiceBarView, "this$0");
        p<? super Boolean, ? super String, l> pVar = cartChoiceBarView.r;
        if (pVar != null) {
            Boolean boolValueOf = Boolean.valueOf(z);
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void activeIconAnimation() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242770152")) {
            iSurgeon.surgeon$dispatch("-1242770152", new Object[]{this});
            return;
        }
        RemoteImageView remoteImageView = (RemoteImageView) findViewById(2131365836);
        ChoiceBarBean curData = getCurData();
        remoteImageView.load((curData == null || (jSONObject = curData.cartImageVO) == null) ? null : jSONObject.getString("addImageUrl"));
        postDelayed(new t(this, 4), 520L);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void changeWhiteViewBg(boolean b2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111606886")) {
            iSurgeon.surgeon$dispatch("-2111606886", new Object[]{this, Boolean.valueOf(b2)});
        } else {
            findViewById(2131368219).setBackground(b2 ? null : getContext().getDrawable(2131101134));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean dispatchKeyEvent(@Nullable KeyEvent event) {
        tu.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38973208")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-38973208", new Object[]{this, event})).booleanValue();
        }
        if (event == null || event.getKeyCode() != 4) {
            return super/*android.view.ViewGroup*/.dispatchKeyEvent(event);
        }
        if (getKeyDispatcherState() == null) {
            return super/*android.view.ViewGroup*/.dispatchKeyEvent(event);
        }
        if (event.getAction() == 0 && event.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(event, this);
            }
            return true;
        }
        if (event.getAction() != 1) {
            return super/*android.view.ViewGroup*/.dispatchKeyEvent(event);
        }
        KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
        if (keyDispatcherState2 == null || !keyDispatcherState2.isTracking(event) || event.isCanceled() || (lVar = this.s) == null || !lVar.a()) {
            return super/*android.view.ViewGroup*/.dispatchKeyEvent(event);
        }
        tu.l lVar2 = this.s;
        if (lVar2 != null) {
            lVar2.b();
        }
        return true;
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    @Nullable
    public ChoiceBarBean getCurData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1844338415") ? (ChoiceBarBean) iSurgeon.surgeon$dispatch("1844338415", new Object[]{this}) : this.curData;
    }

    @Nullable
    public final a<l> getDetachFun() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1290046022") ? (a) iSurgeon.surgeon$dispatch("1290046022", new Object[]{this}) : this.detachFun;
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public boolean getMIsPopupWindowDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673518690") ? ((Boolean) iSurgeon.surgeon$dispatch("673518690", new Object[]{this})).booleanValue() : this.mIsPopupWindowDismiss;
    }

    @Nullable
    public final Map<String, String> getMParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-107952635") ? (Map) iSurgeon.surgeon$dispatch("-107952635", new Object[]{this}) : this.mParams;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(ChoiceBarBean choiceBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679648680")) {
            iSurgeon.surgeon$dispatch("679648680", new Object[]{this, choiceBarBean});
            return;
        }
        TextView textView = (TextView) findViewById(2131367112);
        if (!p()) {
            String str = choiceBarBean.checkoutText;
            if (str != null) {
                i.e(textView, "tvBtn");
                measureAndAdjustTextSize(textView, c1.c.a(10.0f), c1.c.a(12.0f), str);
            }
            n(choiceBarBean.checkoutIllegalTip, choiceBarBean.canCheckout);
            return;
        }
        if (!getMIsPopupWindowDismiss()) {
            n(choiceBarBean.checkoutIllegalTip, choiceBarBean.canCheckout);
            ChoiceBarBean curData = getCurData();
            textView.setText(curData != null ? curData.checkoutText : null);
        } else {
            textView.setTextColor(Color.parseColor("#191919"));
            textView.setBackground(getContext().getDrawable(2131231151));
            String str2 = choiceBarBean.addToCartText;
            if (str2 != null) {
                measureAndAdjustTextSize(textView, c1.c.a(10.0f), c1.c.a(12.0f), str2);
            }
            textView.setOnClickListener(this.q);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k(ChoiceBarBean choiceBarBean) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988367057")) {
            iSurgeon.surgeon$dispatch("-1988367057", new Object[]{this, choiceBarBean});
            return;
        }
        RemoteImageView remoteImageView = (RemoteImageView) findViewById(2131365836);
        JSONObject jSONObject = choiceBarBean.cartImageVO;
        if (jSONObject != null) {
            string = jSONObject.getString(choiceBarBean.skuCount == 0 ? "beforeAddImageUrl" : "afterAddImageUrl");
        } else {
            string = null;
        }
        remoteImageView.load(string);
        JSONObject jSONObject2 = choiceBarBean.cartImageVO;
        String string2 = jSONObject2 != null ? jSONObject2.getString("addImageUrl") : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-240295424")) {
            iSurgeon2.surgeon$dispatch("-240295424", new Object[]{this, string2});
            return;
        }
        if ((string2 == null || string2.length() != 0) && !i.a(jb0.a.t().f("choice_preload_gif"), "true")) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RequestParams.p().O0(string2).d0(false).j(Bitmap.Config.ARGB_8888));
            if (arrayList.size() > 0) {
                te.g.n().w(getContext(), arrayList);
                jb0.a.t().p("choice_preload_gif", "true");
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l(ChoiceBarBean choiceBarBean) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520606759")) {
            iSurgeon.surgeon$dispatch("520606759", new Object[]{this, choiceBarBean});
            return;
        }
        TextView textView = (TextView) findViewById(2131368056);
        if (getMIsPopupWindowDismiss()) {
            PromotionChoiceCart promotionChoiceCart = choiceBarBean.promotionCardVO;
            CharSequence charSequenceA = null;
            String str2 = promotionChoiceCart != null ? promotionChoiceCart.text : null;
            if (str2 == null || str2.length() == 0) {
                textView.setVisibility(8);
                return;
            }
            PromotionChoiceCart promotionChoiceCart2 = choiceBarBean.promotionCardVO;
            if (promotionChoiceCart2 != null && (str = promotionChoiceCart2.text) != null) {
                charSequenceA = com.aliexpress.htmlspannable.a.a(textView, str);
            }
            textView.setText(charSequenceA);
            if (textView.getVisibility() == 8) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, 1.0f, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                translateAnimation.setDuration(600L);
                textView.startAnimation(translateAnimation);
                textView.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(ChoiceBarBean choiceBarBean, boolean z) {
        ProgressInfo progressInfo;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773016214")) {
            iSurgeon.surgeon$dispatch("-1773016214", new Object[]{this, choiceBarBean, Boolean.valueOf(z)});
            return;
        }
        if (z || p()) {
            return;
        }
        PromotionChoiceCart promotionChoiceCart = choiceBarBean.promotionCardVO;
        if (((promotionChoiceCart == null || (progressInfo = promotionChoiceCart.progressInfo) == null || (str = progressInfo.progress) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : Float.parseFloat(str)) >= 100.0f) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.04f, 1.0f, 1.04f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(600L);
            scaleAnimation.setRepeatCount(2);
            scaleAnimation.setRepeatMode(2);
            ((TextView) findViewById(2131367112)).startAnimation(scaleAnimation);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n(final String str, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737137700")) {
            iSurgeon.surgeon$dispatch("-1737137700", new Object[]{this, Boolean.valueOf(z), str});
            return;
        }
        TextView textView = (TextView) findViewById(2131367112);
        if (z) {
            textView.setTextColor(Color.parseColor("#191919"));
            textView.setBackground(getContext().getDrawable(2131231151));
        } else {
            textView.setTextColor(Color.parseColor("#CCCCCC"));
            textView.setBackground(getContext().getDrawable(2131231152));
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: tu.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CartChoiceBarView.i(this.a, z, str, view);
            }
        });
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void notifyPopUpWindowDismiss(boolean isDismiss) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196228578")) {
            iSurgeon.surgeon$dispatch("-1196228578", new Object[]{this, Boolean.valueOf(isDismiss)});
            return;
        }
        setMIsPopupWindowDismiss(isDismiss);
        ChoiceBarBean curData = getCurData();
        if (curData != null) {
            j(curData);
            l(curData);
        }
    }

    public final void o(float f, a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13820261")) {
            iSurgeon.surgeon$dispatch("-13820261", new Object[]{this, Float.valueOf(f), aVar});
        } else {
            if (f < 100.0f || i.a(jb0.a.t().f("choice_auto_popup_window"), "true")) {
                return;
            }
            aVar.invoke();
            jb0.a.t().p("choice_auto_popup_window", "true");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1920193954")) {
            iSurgeon.surgeon$dispatch("1920193954", new Object[]{this});
            return;
        }
        try {
            Handler handler = getHandler();
            l lVar = null;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            ProgressBar progressBar = (ProgressBar) findViewById(2131365344);
            TextView textView = (TextView) findViewById(2131368056);
            TextView textView2 = (TextView) findViewById(2131367112);
            Animation animation = textView.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
            Animation animation2 = progressBar.getAnimation();
            if (animation2 != null) {
                animation2.cancel();
            }
            Animation animation3 = textView2.getAnimation();
            if (animation3 != null) {
                animation3.cancel();
            }
            a<l> aVar = this.detachFun;
            if (aVar != null) {
                aVar.invoke();
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        super/*android.view.ViewGroup*/.onDetachedFromWindow();
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907556087")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("907556087", new Object[]{this})).booleanValue();
        }
        Map<String, String> map = this.mParams;
        return i.a(map != null ? map.get("hostPage") : null, "pdp");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void q() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865023926")) {
            iSurgeon.surgeon$dispatch("-865023926", new Object[]{this});
            return;
        }
        ChoiceBarBean curData = getCurData();
        if (TextUtils.isEmpty(curData != null ? curData.dialogVO : null)) {
            return;
        }
        try {
            ChoiceBarBean curData2 = getCurData();
            obj = Result.constructor-impl((DiscountReplacement) JSON.parseObject(curData2 != null ? curData2.dialogVO : null, DiscountReplacement.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        DiscountReplacement discountReplacement = (DiscountReplacement) obj;
        if (discountReplacement == null || e.a.a(discountReplacement.maxShowCount, getContext())) {
            return;
        }
        Bundle bundle = new Bundle();
        ChoiceBarBean curData3 = getCurData();
        bundle.putString("discount_replacement_data", curData3 != null ? curData3.dialogVO : null);
        g0 g0Var = new g0();
        g0Var.setArguments(bundle);
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            i.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            g0Var.show(((FragmentActivity) context).getSupportFragmentManager(), "discountReplacement");
        }
        ChoiceBarBean curData4 = getCurData();
        if (curData4 == null) {
            return;
        }
        curData4.dialogVO = null;
    }

    public final void r(ProgressBar progressBar, int i, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654986919")) {
            iSurgeon.surgeon$dispatch("654986919", new Object[]{this, progressBar, Integer.valueOf(i), Float.valueOf(f)});
            return;
        }
        b bVar = new b(progressBar, i, (int) Math.ceil(f));
        bVar.setDuration(600L);
        bVar.setInterpolator(new LinearInterpolator());
        bVar.setAnimationListener(new c(progressBar, i, f));
        progressBar.startAnimation(bVar);
    }

    public final void s(ChoiceBarBean choiceBarBean, JSONObject jSONObject) {
        JSONObject jSONObject2;
        ChoiceBarBean.Amount amount;
        ProgressInfo progressInfo;
        JSONObject jSONObject3;
        ProgressInfo progressInfo2;
        JSONObject jSONObject4;
        ProgressInfo progressInfo3;
        String str;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956544602")) {
            iSurgeon.surgeon$dispatch("1956544602", new Object[]{this, choiceBarBean, jSONObject});
            return;
        }
        JSONObject jSONObjectA = o.a.a();
        PromotionChoiceCart promotionChoiceCart = choiceBarBean.promotionCardVO;
        jSONObjectA.put("reachMax", Boolean.valueOf(((promotionChoiceCart == null || (progressInfo3 = promotionChoiceCart.progressInfo) == null || (str = progressInfo3.progress) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : Float.parseFloat(str)) >= 100.0f));
        PromotionChoiceCart promotionChoiceCart2 = choiceBarBean.promotionCardVO;
        jSONObjectA.put("progressTempLimit", Integer.valueOf((promotionChoiceCart2 == null || (progressInfo2 = promotionChoiceCart2.progressInfo) == null || (jSONObject4 = progressInfo2.currentMoney) == null) ? 0 : jSONObject4.getIntValue("cent")));
        PromotionChoiceCart promotionChoiceCart3 = choiceBarBean.promotionCardVO;
        jSONObjectA.put("progressMaxLimit", Integer.valueOf((promotionChoiceCart3 == null || (progressInfo = promotionChoiceCart3.progressInfo) == null || (jSONObject3 = progressInfo.totalMoney) == null) ? 0 : jSONObject3.getIntValue("cent")));
        ChoiceBarBean.GoodsCost goodsCost = choiceBarBean.goodsCost;
        if (goodsCost != null && (amount = goodsCost.amount) != null) {
            i = amount.cent;
        }
        jSONObjectA.put("goodsCost", Integer.valueOf(i));
        jSONObjectA.put("skuCount", Integer.valueOf(choiceBarBean.skuCount));
        jSONObjectA.put("progressInfo", (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("promotionCardVO")) == null) ? null : jSONObject2.getJSONObject("progressInfo"));
        jSONObjectA.put("cartLinesInfo", choiceBarBean.cartLinesInfo);
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setAddToCartAction(@NotNull View.OnClickListener addToCartAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1267193052")) {
            iSurgeon.surgeon$dispatch("1267193052", new Object[]{this, addToCartAction});
        } else {
            i.f(addToCartAction, "addToCartAction");
            this.q = addToCartAction;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setCheckOutAction(@NotNull p<? super Boolean, ? super String, l> clickAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558049724")) {
            iSurgeon.surgeon$dispatch("-1558049724", new Object[]{this, clickAction});
        } else {
            i.f(clickAction, "clickAction");
            this.r = clickAction;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setCurData(@Nullable ChoiceBarBean choiceBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123151967")) {
            iSurgeon.surgeon$dispatch("-1123151967", new Object[]{this, choiceBarBean});
        } else {
            this.curData = choiceBarBean;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setData(@NotNull final ChoiceBarBean choiceBar, @Nullable JSONObject sourceData, boolean noBreath, @Nullable Boolean fromCache, @NotNull a<l> autoPopup) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932183739")) {
            iSurgeon.surgeon$dispatch("932183739", new Object[]{this, choiceBar, sourceData, Boolean.valueOf(noBreath), fromCache, autoPopup});
            return;
        }
        i.f(choiceBar, "choiceBar");
        i.f(autoPopup, "autoPopup");
        try {
            setCurData(choiceBar);
            s(choiceBar, sourceData);
            k(choiceBar);
            int i = choiceBar.skuCount;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "339188559")) {
                iSurgeon2.surgeon$dispatch("339188559", new Object[]{this, Integer.valueOf(i)});
            } else {
                TextView textView = (TextView) findViewById(2131367646);
                if (i <= 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(i > 99 ? "99" : String.valueOf(i));
                }
            }
            l(choiceBar);
            post(new Runnable() { // from class: tu.a
                @Override // java.lang.Runnable
                public final void run() {
                    CartChoiceBarView.d(this.a, choiceBar);
                }
            });
            j(choiceBar);
            m(choiceBar, noBreath);
            post(new j(this, choiceBar, autoPopup, fromCache));
            q();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.d("CartChoiceBarView", th2, new Object[0]);
        }
    }

    public final void setDetachFun(@Nullable a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033206902")) {
            iSurgeon.surgeon$dispatch("-2033206902", new Object[]{this, aVar});
        } else {
            this.detachFun = aVar;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setMIsPopupWindowDismiss(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642417322")) {
            iSurgeon.surgeon$dispatch("642417322", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mIsPopupWindowDismiss = z;
        }
    }

    public final void setMParams(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048260649")) {
            iSurgeon.surgeon$dispatch("2048260649", new Object[]{this, map});
        } else {
            this.mParams = map;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setOnDetachWindow(@NotNull a<l> function) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921006624")) {
            iSurgeon.surgeon$dispatch("-1921006624", new Object[]{this, function});
        } else {
            i.f(function, "function");
            this.detachFun = function;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setOnPopupListener(@NotNull tu.l popupListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137118188")) {
            iSurgeon.surgeon$dispatch("-137118188", new Object[]{this, popupListener});
        } else {
            i.f(popupListener, "popupListener");
            this.s = popupListener;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setPageTrack(@NotNull f spmPageTrack) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182020712")) {
            iSurgeon.surgeon$dispatch("-1182020712", new Object[]{this, spmPageTrack});
        } else {
            i.f(spmPageTrack, "spmPageTrack");
            this.n = spmPageTrack;
        }
    }

    public final void t(View view, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859809747")) {
            iSurgeon.surgeon$dispatch("1859809747", new Object[]{this, view, Float.valueOf(f)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c1.c.a(f);
    }

    public final void u(Context context, List<? extends PointBean> list, int i, float f) {
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763883793")) {
            iSurgeon.surgeon$dispatch("-1763883793", new Object[]{this, context, list, Integer.valueOf(i), Float.valueOf(f)});
            return;
        }
        if (list != null) {
            list.size();
        }
        final ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (PointBean pointBean : list) {
                if ((pointBean != null ? pointBean.animation : null) != null) {
                    StringBuilder sb = new StringBuilder("interval_");
                    sb.append(pointBean.location);
                    sb.append('_');
                    PointBean.PointAnimation pointAnimation = pointBean.animation;
                    sb.append(pointAnimation != null ? pointAnimation.toolCode : null);
                    String string = sb.toString();
                    boolean z = System.currentTimeMillis() - ib0.a.e(SP_SHOP_CART_FILE_NAME).i(string, 0L) > 86400000;
                    String str = pointBean.location;
                    float f2 = str != null ? Float.parseFloat(str) : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                    float f3 = 100;
                    boolean z2 = Float.compare(((float) i) / f3, f2) < 0 && Float.compare(f2, f / f3) <= 0;
                    if (z && z2) {
                        PointBean.PointAnimation pointAnimation2 = pointBean.animation;
                        i.c(pointAnimation2);
                        arrayList.add(new tu.i(context, pointAnimation2));
                        ib0.a.e(SP_SHOP_CART_FILE_NAME).x(string, System.currentTimeMillis());
                    }
                }
            }
        }
        arrayList.size();
        if (arrayList.isEmpty()) {
            return;
        }
        ((tu.i) arrayList.get(0)).show();
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r.l();
                throw null;
            }
            ((tu.i) arrayList.get(i2)).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tu.e
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    CartChoiceBarView.g(i2, arrayList, dialogInterface);
                }
            });
            i2 = i3;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CartChoiceBarView(@NotNull Context context, @NotNull Map<String, String> map) {
        this(context);
        i.f(context, "context");
        i.f(map, "params");
        this.mParams = map;
    }
}
