package com.alibaba.global.payment.ui.widgets.text.span;

import a9.f;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.imagesearch.irp.IrpActivity;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.taobao.accs.common.Constants;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 12\u00020\u0001:\u000223B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB;\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0017\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010-R\u0011\u0010/\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0011\u00100\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b0\u0010-¨\u00064"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/text/span/PaymentURLSpan;", "Landroid/text/style/URLSpan;", "", "url", "<init>", "(Ljava/lang/String;)V", "", "underline", "(Ljava/lang/String;Z)V", "byPass", "enableZoom", "needLogin", "(Ljava/lang/String;ZZZZ)V", "Landroid/os/Parcel;", "src", "(Landroid/os/Parcel;)V", "Landroid/content/Context;", "context", "Lkotlin/l;", "nav", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", IrpActivity.INTENT_KEY_BUNDLE, "navWithLoginStatus", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V", "navTo", "dest", "", Constants.KEY_FLAGS, "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "Landroid/view/View;", WidgetConstant.WIDGET, SearchEventType.BUS_CARD_ON_CLICK, "(Landroid/view/View;)V", "mByPass", "Z", "mEnableZoom", "mNeedLogin", "mUnderline", "isByPass", "()Z", "isEnableZoom", "isNeedLogin", "isUnderline", "Companion", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentURLSpan extends URLSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String KEY_BYPASS = "bypayss_url_whitelist_interception_4_aepay";

    @NotNull
    private static final String KEY_ZOOM = "isSupportZoom";
    private final boolean mByPass;
    private final boolean mEnableZoom;
    private final boolean mNeedLogin;
    private final boolean mUnderline;

    public interface b {
        boolean onURLClick(@NotNull URLSpan uRLSpan);
    }

    public PaymentURLSpan(@Nullable String str) {
        this(str, false, false, false, true);
    }

    private final void nav(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130123146")) {
            iSurgeon.surgeon$dispatch("130123146", new Object[]{this, context});
            return;
        }
        String url = getURL();
        if (context == null || TextUtils.isEmpty(url)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (this.mByPass) {
            bundle.putBoolean(KEY_BYPASS, true);
        }
        if (this.mEnableZoom) {
            bundle.putBoolean(KEY_ZOOM, true);
        }
        if (this.mNeedLogin) {
            navWithLoginStatus(context, url, bundle);
        } else {
            navTo(context, url, bundle);
        }
    }

    private final void navTo(Context context, String url, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882054149")) {
            iSurgeon.surgeon$dispatch("1882054149", new Object[]{this, context, url, bundle});
        } else {
            f.a(context, bundle, url);
        }
    }

    private final void navWithLoginStatus(Context context, String url, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1727037817")) {
            iSurgeon.surgeon$dispatch("1727037817", new Object[]{this, context, url, bundle});
            return;
        }
        try {
            navTo(context, "aecmd://webapp/goto/url?_ssoLogin=YES&_login=YES&url=" + URLEncoder.encode(url, "UTF-8"), bundle);
        } catch (Exception unused) {
        }
    }

    public final boolean isByPass() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1440272987") ? ((Boolean) iSurgeon.surgeon$dispatch("1440272987", new Object[]{this})).booleanValue() : this.mByPass;
    }

    public final boolean isEnableZoom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1642603603") ? ((Boolean) iSurgeon.surgeon$dispatch("-1642603603", new Object[]{this})).booleanValue() : this.mEnableZoom;
    }

    public final boolean isNeedLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1681574140") ? ((Boolean) iSurgeon.surgeon$dispatch("1681574140", new Object[]{this})).booleanValue() : this.mNeedLogin;
    }

    public final boolean isUnderline() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1182899203") ? ((Boolean) iSurgeon.surgeon$dispatch("1182899203", new Object[]{this})).booleanValue() : this.mUnderline;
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
    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519340378")) {
            iSurgeon.surgeon$dispatch("1519340378", new Object[]{this, widget});
            return;
        }
        i.f(widget, "widget");
        if ((widget instanceof b) && ((b) widget).onURLClick(this)) {
            return;
        }
        nav(widget.getContext());
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279469923")) {
            iSurgeon.surgeon$dispatch("-279469923", new Object[]{this, ds2});
            return;
        }
        i.f(ds2, "ds");
        super.updateDrawState(ds2);
        ds2.setUnderlineText(this.mUnderline);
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
    @Override // android.text.style.URLSpan, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99439732")) {
            iSurgeon.surgeon$dispatch("99439732", new Object[]{this, dest, Integer.valueOf(flags)});
            return;
        }
        i.f(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeInt(this.mByPass ? 1 : 0);
        dest.writeInt(this.mEnableZoom ? 1 : 0);
        dest.writeInt(this.mNeedLogin ? 1 : 0);
        dest.writeInt(this.mUnderline ? 1 : 0);
    }

    public PaymentURLSpan(@Nullable String str, boolean z12) {
        this(str, false, false, false, z12);
    }

    public /* synthetic */ PaymentURLSpan(String str, boolean z12, boolean z13, boolean z14, boolean z15, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? false : z12, (i12 & 4) != 0 ? false : z13, (i12 & 8) != 0 ? false : z14, (i12 & 16) != 0 ? true : z15);
    }

    public PaymentURLSpan(@Nullable String str, boolean z12, boolean z13, boolean z14, boolean z15) {
        super(str);
        this.mByPass = z12;
        this.mEnableZoom = z13;
        this.mNeedLogin = z14;
        this.mUnderline = z15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentURLSpan(@NotNull Parcel src) {
        super(src);
        i.f(src, "src");
        this.mByPass = src.readInt() != 0;
        this.mEnableZoom = src.readInt() != 0;
        this.mNeedLogin = src.readInt() != 0;
        this.mUnderline = src.readInt() != 0;
    }
}
