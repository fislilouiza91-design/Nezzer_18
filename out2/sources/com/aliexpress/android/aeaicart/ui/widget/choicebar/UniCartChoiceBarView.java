package com.aliexpress.android.aeaicart.ui.widget.choicebar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.h;
import androidx.lifecycle.Lifecycle;
import c1.c;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.CssStyle;
import com.aliexpress.android.aeaicart.types.choicebar.ChoiceBarBean;
import com.aliexpress.android.aeaicart.types.choicebar.IslandPopUp;
import com.aliexpress.android.aeaicart.types.choicebar.ProgressInfo;
import com.aliexpress.android.aeaicart.types.choicebar.PromotionChoiceCart;
import com.aliexpress.android.aeaicart.types.summary.DiscountReplacement;
import com.aliexpress.android.aeaicart.ui.dialog.g0;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;
import com.aliexpress.android.aeaicart.usecase.o;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Map;
import ke.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.n;
import vu.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u0000 V2\u00020\u0001:\u0001WB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0004\u0010\tJA\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00122\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0012H\u0014¢\u0006\u0004\b+\u0010\u001bJ\u0019\u0010.\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u001eJ!\u00108\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u00010\u00072\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010;R0\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010I\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010;R\"\u0010O\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010\u001eR*\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u00102¨\u0006X"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/choicebar/UniCartChoiceBarView;", "Lcom/aliexpress/android/aeaicart/ui/widget/choicebar/ChoiceBarBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "(Landroid/content/Context;Ljava/util/Map;)V", "Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "choiceBar", "Lcom/alibaba/fastjson/JSONObject;", "sourceData", InitSecurityBridge.BLANK_STRING, "noBreath", "fromCache", "Lkotlin/Function0;", "Lkotlin/l;", "autoPopup", "setData", "(Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;Lcom/alibaba/fastjson/JSONObject;ZLjava/lang/Boolean;Lkv1/a;)V", "Lke/f;", "spmPageTrack", "setPageTrack", "(Lke/f;)V", "activeIconAnimation", "()V", "isDismiss", "notifyPopUpWindowDismiss", "(Z)V", "Landroid/view/View$OnClickListener;", "addToCartAction", "setAddToCartAction", "(Landroid/view/View$OnClickListener;)V", "Lkotlin/Function2;", "clickAction", "setCheckOutAction", "(Lkv1/p;)V", "Ltu/l;", "popupListener", "setOnPopupListener", "(Ltu/l;)V", "onDetachedFromWindow", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "function", "setOnDetachWindow", "(Lkv1/a;)V", "b", "changeWhiteViewBg", "str", "Landroid/widget/TextView;", "tv", "extendPopUpTitle", "(Ljava/lang/String;Landroid/widget/TextView;)V", "setCheckoutBtnDisableUI", "(Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;)V", "setCheckoutBtnEnableUI", "m", "Ljava/util/Map;", "getMParams", "()Ljava/util/Map;", "setMParams", "(Ljava/util/Map;)V", "mParams", "o", "Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "getCurData", "()Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "setCurData", "curData", "p", "Z", "getMIsPopupWindowDismiss", "()Z", "setMIsPopupWindowDismiss", "mIsPopupWindowDismiss", "t", "Lkv1/a;", "getDetachFun", "()Lkv1/a;", "setDetachFun", "detachFun", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UniCartChoiceBarView extends ChoiceBarBaseView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int PROGRESS_DURATION = 600;
    public static final int SHOW_ANIMATION_INTERVAL = 86400000;

    @NotNull
    public static final String SP_CHOICE_KEY_INTERVAL = "interval";

    @NotNull
    public static final String SP_SHOP_CART_FILE_NAME = "shsop_cart";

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UniCartChoiceBarView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.mIsPopupWindowDismiss = true;
        LayoutInflater.from(context).inflate(2131559448, (ViewGroup) this, true);
    }

    public static void c(UniCartChoiceBarView uniCartChoiceBarView) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886576820")) {
            iSurgeon.surgeon$dispatch("-886576820", new Object[]{uniCartChoiceBarView});
            return;
        }
        try {
            ChoiceBarBean curData = uniCartChoiceBarView.getCurData();
            if (curData != null) {
                uniCartChoiceBarView.i(curData);
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void d(UniCartChoiceBarView uniCartChoiceBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675367713")) {
            iSurgeon.surgeon$dispatch("-1675367713", new Object[]{uniCartChoiceBarView});
        } else {
            i.f(uniCartChoiceBarView, "this$0");
            uniCartChoiceBarView.changeWhiteViewBg(true);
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
    public static void e(UniCartChoiceBarView uniCartChoiceBarView, ChoiceBarBean choiceBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845644899")) {
            iSurgeon.surgeon$dispatch("-1845644899", new Object[]{uniCartChoiceBarView, choiceBarBean});
            return;
        }
        i.f(uniCartChoiceBarView, "this$0");
        Context context = uniCartChoiceBarView.getContext();
        i.e(context, "context");
        PromotionChoiceCart promotionChoiceCart = choiceBarBean.promotionCardVO;
        IslandPopUp islandPopUp = promotionChoiceCart != null ? promotionChoiceCart.progressBarAnimation : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "105078112")) {
            iSurgeon2.surgeon$dispatch("105078112", new Object[]{uniCartChoiceBarView, context, islandPopUp});
            return;
        }
        if (islandPopUp == null) {
            return;
        }
        String str = "interval_" + islandPopUp.popUpId;
        boolean z = System.currentTimeMillis() - ib0.a.e(SP_SHOP_CART_FILE_NAME).i(str, 0L) > 86400000;
        uniCartChoiceBarView.getMIsPopupWindowDismiss();
        if (z && uniCartChoiceBarView.getMIsPopupWindowDismiss()) {
            n nVar = new n(context, uniCartChoiceBarView, islandPopUp);
            nVar.g(new ht0.a(uniCartChoiceBarView, 1));
            uniCartChoiceBarView.changeWhiteViewBg(false);
            nVar.h();
            ib0.a.e(SP_SHOP_CART_FILE_NAME).x(str, System.currentTimeMillis());
        }
    }

    public static void f(UniCartChoiceBarView uniCartChoiceBarView, boolean z, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163259000")) {
            iSurgeon.surgeon$dispatch("-1163259000", new Object[]{uniCartChoiceBarView, Boolean.valueOf(z), str, view});
            return;
        }
        i.f(uniCartChoiceBarView, "this$0");
        p<? super Boolean, ? super String, l> pVar = uniCartChoiceBarView.r;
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
    private final void setCheckoutBtnDisableUI(ChoiceBarBean choiceBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023866497")) {
            iSurgeon.surgeon$dispatch("2023866497", new Object[]{this, choiceBar});
            return;
        }
        TextView textView = (TextView) findViewById(2131367112);
        textView.setTextColor(-1);
        Drawable drawable = getContext().getDrawable(2131231153);
        GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(n(choiceBar.emptyButtonColor, "#CCCCCC"));
        }
        textView.setBackground(drawable);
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
    private final void setCheckoutBtnEnableUI(ChoiceBarBean choiceBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "675817716")) {
            iSurgeon.surgeon$dispatch("675817716", new Object[]{this, choiceBar});
            return;
        }
        TextView textView = (TextView) findViewById(2131367112);
        textView.setTextColor(-1);
        Drawable drawable = getContext().getDrawable(2131231154);
        GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(n(choiceBar.buttonColor, "#D3031C"));
        }
        textView.setBackground(drawable);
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
        if (InstrumentAPI.support(iSurgeon, "-452740728")) {
            iSurgeon.surgeon$dispatch("-452740728", new Object[]{this});
            return;
        }
        RemoteImageView remoteImageView = (RemoteImageView) findViewById(2131365836);
        ChoiceBarBean curData = getCurData();
        remoteImageView.load((curData == null || (jSONObject = curData.cartImageVO) == null) ? null : jSONObject.getString("addImageUrl"));
        postDelayed(new h(this, 3), 520L);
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
    public void changeWhiteViewBg(boolean b) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2070297898")) {
            iSurgeon.surgeon$dispatch("2070297898", new Object[]{this, Boolean.valueOf(b)});
        } else {
            findViewById(2131368219).setBackground(b ? null : getContext().getDrawable(2131101134));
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
        if (InstrumentAPI.support(iSurgeon, "-2091541160")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2091541160", new Object[]{this, event})).booleanValue();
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

    public final void extendPopUpTitle(@Nullable String str, @Nullable TextView tv2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251288029")) {
            iSurgeon.surgeon$dispatch("-1251288029", new Object[]{this, str, tv2});
        } else {
            if (tv2 == null) {
                return;
            }
            tv2.setText(str != null ? com.aliexpress.htmlspannable.a.a(tv2, str) : null);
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
    public final void g(ChoiceBarBean choiceBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705903816")) {
            iSurgeon.surgeon$dispatch("-705903816", new Object[]{this, choiceBarBean});
            return;
        }
        TextView textView = (TextView) findViewById(2131367112);
        if (!m()) {
            String str = choiceBarBean.checkoutText;
            if (str != null) {
                i.e(textView, "tvBtn");
                measureAndAdjustTextSize(textView, c.a(10.0f), c.a(12.0f), str);
            }
            l(choiceBarBean.canCheckout, choiceBarBean.checkoutIllegalTip, choiceBarBean);
            return;
        }
        if (!getMIsPopupWindowDismiss()) {
            l(choiceBarBean.canCheckout, choiceBarBean.checkoutIllegalTip, choiceBarBean);
            ChoiceBarBean curData = getCurData();
            textView.setText(curData != null ? curData.checkoutText : null);
        } else {
            setCheckoutBtnEnableUI(choiceBarBean);
            String str2 = choiceBarBean.addToCartText;
            if (str2 != null) {
                i.e(textView, "tvBtn");
                measureAndAdjustTextSize(textView, c.a(10.0f), c.a(12.0f), str2);
            }
            textView.setOnClickListener(this.q);
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    @Nullable
    public ChoiceBarBean getCurData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1768251519") ? (ChoiceBarBean) iSurgeon.surgeon$dispatch("1768251519", new Object[]{this}) : this.curData;
    }

    @Nullable
    public final a<l> getDetachFun() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-206496074") ? (a) iSurgeon.surgeon$dispatch("-206496074", new Object[]{this}) : this.detachFun;
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public boolean getMIsPopupWindowDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-958695950") ? ((Boolean) iSurgeon.surgeon$dispatch("-958695950", new Object[]{this})).booleanValue() : this.mIsPopupWindowDismiss;
    }

    @Nullable
    public final Map<String, String> getMParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1740167275") ? (Map) iSurgeon.surgeon$dispatch("-1740167275", new Object[]{this}) : this.mParams;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x00a7, please report this as an issue */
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
    public final void h(ChoiceBarBean choiceBarBean) {
        String str;
        String str2;
        String str3;
        Object obj;
        Throwable th;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811050347")) {
            iSurgeon.surgeon$dispatch("-1811050347", new Object[]{this, choiceBarBean});
            return;
        }
        ChoiceBarBean.GoodsCost goodsCost = choiceBarBean.goodsCost;
        CssStyle cssStyle = goodsCost != null ? goodsCost.cssStyle : null;
        if (goodsCost == null || (str = goodsCost.formattedAmount) == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        ChoiceBarBean.FreightCost freightCost = choiceBarBean.freightCost;
        CssStyle cssStyle2 = freightCost != null ? freightCost.cssStyle : null;
        String str5 = (freightCost == null || (str4 = freightCost.formattedAmount) == null) ? InitSecurityBridge.BLANK_STRING : str4;
        TextView textView = (TextView) findViewById(2131367211);
        try {
            SpannableString spannableString = new SpannableString(str + CartChoiceBarView.spaceAfterAmount + str5);
            String str6 = str;
            try {
                ChoiceBarBaseView.setStyleSpan$default(this, spannableString, str6, 14, cssStyle, 0, 0, 32, null);
                str2 = str6;
                try {
                    int length = spannableString.length() - str5.length();
                    int length2 = spannableString.length();
                    str3 = str5;
                    try {
                        setStyleSpan(spannableString, str3, 10, cssStyle2, length, length2);
                        textView.setText(spannableString);
                        obj = Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        th = th2;
                        obj = Result.constructor-impl(g.a(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str3 = str5;
                    obj = Result.constructor-impl(g.a(th));
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        textView.setText(str2 + ' ' + str3);
                        com.aliexpress.service.utils.l.d("ChoiceBarBindContent", th, new Object[0]);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = str6;
            }
        } catch (Throwable th5) {
            th = th5;
            str2 = str;
        }
        th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            textView.setText(str2 + ' ' + str3);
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
    public final void i(ChoiceBarBean choiceBarBean) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990821473")) {
            iSurgeon.surgeon$dispatch("-1990821473", new Object[]{this, choiceBarBean});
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
        if (InstrumentAPI.support(iSurgeon2, "-1135501424")) {
            iSurgeon2.surgeon$dispatch("-1135501424", new Object[]{this, string2});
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
    public final void j(ChoiceBarBean choiceBarBean, a<l> aVar, Boolean bool) {
        Lifecycle lifecycle;
        Lifecycle.State stateB;
        ProgressInfo progressInfo;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373328941")) {
            iSurgeon.surgeon$dispatch("-373328941", new Object[]{this, choiceBarBean, aVar, bool});
            return;
        }
        PromotionChoiceCart promotionChoiceCart = choiceBarBean.promotionCardVO;
        float f = (promotionChoiceCart == null || (progressInfo = promotionChoiceCart.progressInfo) == null || (str = progressInfo.progress) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : Float.parseFloat(str);
        PromotionChoiceCart promotionChoiceCart2 = choiceBarBean.promotionCardVO;
        if (promotionChoiceCart2 != null) {
            IslandPopUp islandPopUp = promotionChoiceCart2.progressBarAnimation;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1738869717")) {
            iSurgeon2.surgeon$dispatch("-1738869717", new Object[]{this, Float.valueOf(f), aVar});
        } else if (f >= 100.0f && !i.a(jb0.a.t().f("choice_auto_popup_window"), "true")) {
            aVar.invoke();
            jb0.a.t().p("choice_auto_popup_window", "true");
        }
        AppCompatActivity context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? context : null;
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null || (stateB = lifecycle.b()) == null || stateB.isAtLeast(Lifecycle.State.RESUMED)) {
            postDelayed(new androidx.fragment.app.i(this, choiceBarBean, 4), 600L);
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
    public final void k(ChoiceBarBean choiceBarBean, boolean z) {
        ProgressInfo progressInfo;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674405414")) {
            iSurgeon.surgeon$dispatch("-674405414", new Object[]{this, choiceBarBean, Boolean.valueOf(z)});
            return;
        }
        if (z || m()) {
            return;
        }
        PromotionChoiceCart promotionChoiceCart = choiceBarBean.promotionCardVO;
        if (((promotionChoiceCart == null || (progressInfo = promotionChoiceCart.progressInfo) == null || (str = progressInfo.progress) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : Float.parseFloat(str)) >= 100.0f) {
            TextView textView = (TextView) findViewById(2131367112);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.04f, 1.0f, 1.04f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(600L);
            scaleAnimation.setRepeatCount(2);
            scaleAnimation.setRepeatMode(2);
            textView.startAnimation(scaleAnimation);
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
    public final void l(final boolean z, final String str, ChoiceBarBean choiceBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961623238")) {
            iSurgeon.surgeon$dispatch("-1961623238", new Object[]{this, Boolean.valueOf(z), str, choiceBarBean});
            return;
        }
        if (z) {
            setCheckoutBtnEnableUI(choiceBarBean);
        } else {
            setCheckoutBtnDisableUI(choiceBarBean);
        }
        ((TextView) findViewById(2131367112)).setOnClickListener(new View.OnClickListener() { // from class: tu.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UniCartChoiceBarView.f(this.a, z, str, view);
            }
        });
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591193447")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("591193447", new Object[]{this})).booleanValue();
        }
        Map<String, String> map = this.mParams;
        return i.a(map != null ? map.get("hostPage") : null, "pdp");
    }

    public final int n(String str, String str2) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370986849")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1370986849", new Object[]{this, str, str2})).intValue();
        }
        if (str == null) {
            str = str2;
        }
        try {
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Integer numValueOf = Integer.valueOf(Color.parseColor(str2));
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        return ((Number) obj).intValue();
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void notifyPopUpWindowDismiss(boolean isDismiss) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255274866")) {
            iSurgeon.surgeon$dispatch("-255274866", new Object[]{this, Boolean.valueOf(isDismiss)});
            return;
        }
        setMIsPopupWindowDismiss(isDismiss);
        ChoiceBarBean curData = getCurData();
        if (curData != null) {
            g(curData);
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
    public final void o() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1797728730")) {
            iSurgeon.surgeon$dispatch("1797728730", new Object[]{this});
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
        if (discountReplacement == null) {
            return;
        }
        e eVar = e.a;
        if (eVar.a(discountReplacement.maxShowCount, getContext()) || eVar.b(getContext(), discountReplacement.uniqueKey)) {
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
        eVar.d(getContext(), discountReplacement.uniqueKey);
        ChoiceBarBean curData4 = getCurData();
        if (curData4 == null) {
            return;
        }
        curData4.dialogVO = null;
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
        if (InstrumentAPI.support(iSurgeon, "641302322")) {
            iSurgeon.surgeon$dispatch("641302322", new Object[]{this});
            return;
        }
        try {
            Handler handler = getHandler();
            l lVar = null;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Animation animation = ((TextView) findViewById(2131367112)).getAnimation();
            if (animation != null) {
                animation.cancel();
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

    public final void p(ChoiceBarBean choiceBarBean, JSONObject jSONObject) {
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
        if (InstrumentAPI.support(iSurgeon, "811062762")) {
            iSurgeon.surgeon$dispatch("811062762", new Object[]{this, choiceBarBean, jSONObject});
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
        if (InstrumentAPI.support(iSurgeon, "1052351820")) {
            iSurgeon.surgeon$dispatch("1052351820", new Object[]{this, addToCartAction});
        } else {
            i.f(addToCartAction, "addToCartAction");
            this.q = addToCartAction;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setCheckOutAction(@NotNull p<? super Boolean, ? super String, l> clickAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072270516")) {
            iSurgeon.surgeon$dispatch("1072270516", new Object[]{this, clickAction});
        } else {
            i.f(clickAction, "clickAction");
            this.r = clickAction;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setCurData(@Nullable ChoiceBarBean choiceBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813121553")) {
            iSurgeon.surgeon$dispatch("813121553", new Object[]{this, choiceBarBean});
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
    public void setData(@NotNull ChoiceBarBean choiceBar, @Nullable JSONObject sourceData, boolean noBreath, @Nullable Boolean fromCache, @NotNull a<l> autoPopup) {
        Object obj;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178832085")) {
            iSurgeon.surgeon$dispatch("-1178832085", new Object[]{this, choiceBar, sourceData, Boolean.valueOf(noBreath), fromCache, autoPopup});
            return;
        }
        i.f(choiceBar, "choiceBar");
        i.f(autoPopup, "autoPopup");
        try {
            setCurData(choiceBar);
            p(choiceBar, sourceData);
            i(choiceBar);
            int i = choiceBar.skuCount;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1333584673")) {
                iSurgeon2.surgeon$dispatch("-1333584673", new Object[]{this, Integer.valueOf(i)});
            } else {
                TextView textView = (TextView) findViewById(2131367646);
                if (i <= 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(i > 99 ? "99" : String.valueOf(i));
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-864945737")) {
                iSurgeon3.surgeon$dispatch("-864945737", new Object[]{this, choiceBar});
            } else {
                if (choiceBar.skuCount <= 0) {
                    str = choiceBar.emptyCartText;
                } else {
                    PromotionChoiceCart promotionChoiceCart = choiceBar.promotionCardVO;
                    str = promotionChoiceCart != null ? promotionChoiceCart.text : null;
                }
                TextView textView2 = (TextView) findViewById(2131368056);
                textView2.setText(str != null ? com.aliexpress.htmlspannable.a.a(textView2, str) : null);
            }
            h(choiceBar);
            j(choiceBar, autoPopup, fromCache);
            g(choiceBar);
            k(choiceBar, noBreath);
            o();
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
        if (InstrumentAPI.support(iSurgeon, "-1181371622")) {
            iSurgeon.surgeon$dispatch("-1181371622", new Object[]{this, aVar});
        } else {
            this.detachFun = aVar;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setMIsPopupWindowDismiss(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1583371034")) {
            iSurgeon.surgeon$dispatch("1583371034", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mIsPopupWindowDismiss = z;
        }
    }

    public final void setMParams(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305752935")) {
            iSurgeon.surgeon$dispatch("-1305752935", new Object[]{this, map});
        } else {
            this.mParams = map;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setOnDetachWindow(@NotNull a<l> function) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709313616")) {
            iSurgeon.surgeon$dispatch("709313616", new Object[]{this, function});
        } else {
            i.f(function, "function");
            this.detachFun = function;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setOnPopupListener(@NotNull tu.l popupListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142779772")) {
            iSurgeon.surgeon$dispatch("-2142779772", new Object[]{this, popupListener});
        } else {
            i.f(popupListener, "popupListener");
            this.s = popupListener;
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView
    public void setPageTrack(@NotNull f spmPageTrack) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214841336")) {
            iSurgeon.surgeon$dispatch("-214841336", new Object[]{this, spmPageTrack});
        } else {
            i.f(spmPageTrack, "spmPageTrack");
            this.n = spmPageTrack;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UniCartChoiceBarView(@NotNull Context context, @NotNull Map<String, String> map) {
        this(context);
        i.f(context, "context");
        i.f(map, "params");
        this.mParams = map;
    }
}
