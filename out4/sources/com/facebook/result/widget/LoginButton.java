package com.facebook.result.widget;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.activity.result.f;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.n1;
import androidx.core.view.o1;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.android.search.recommend.j;
import com.facebook.AccessToken;
import com.facebook.FacebookButtonBase;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.d0;
import com.facebook.g;
import com.facebook.i;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.facebook.internal.t;
import com.facebook.login.m.c;
import com.facebook.p;
import com.facebook.result.DefaultAudience;
import com.facebook.result.LoginBehavior;
import com.facebook.result.LoginClient;
import com.facebook.result.LoginTargetApp;
import com.facebook.result.h;
import com.facebook.result.m;
import com.facebook.result.n;
import com.facebook.w;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import dh1.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;
import kotlin.collections.o;
import ng1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 ®\u00012\u00020\u0001:\b¯\u0001°\u0001±\u0001²\u0001B;\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0017\"\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0018J%\u0010\u0019\u001a\u00020\u00142\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0017\"\u0004\u0018\u00010\t¢\u0006\u0004\b\u0019\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u0016J'\u0010\u001a\u001a\u00020\u00142\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0017\"\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ#\u0010#\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0015¢\u0006\u0004\b'\u0010\u001cJ\u0017\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(H\u0015¢\u0006\u0004\b*\u0010+J7\u00102\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0015¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0014H\u0015¢\u0006\u0004\b4\u0010\u001cJ\u001f\u00108\u001a\u00020\u00142\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0006H\u0015¢\u0006\u0004\b8\u00109J1\u0010:\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0015¢\u0006\u0004\b:\u0010;J1\u0010<\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0005¢\u0006\u0004\b<\u0010;J\u001f\u0010?\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0006H\u0015¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0005¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0014H\u0005¢\u0006\u0004\bC\u0010\u001cJ\u000f\u0010D\u001a\u00020\u0014H\u0005¢\u0006\u0004\bD\u0010\u001cJ\u000f\u0010E\u001a\u00020\u0014H\u0005¢\u0006\u0004\bE\u0010\u001cJ\u000f\u0010F\u001a\u00020\u0014H\u0005¢\u0006\u0004\bF\u0010\u001cR.\u0010N\u001a\u0004\u0018\u00010\t2\b\u0010G\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR.\u0010R\u001a\u0004\u0018\u00010\t2\b\u0010G\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\u001a\u0010X\u001a\u00020S8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR(\u0010y\u001a\b\u0012\u0004\u0012\u00020r0q8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0017\u0010|\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bz\u0010I\u001a\u0004\b{\u0010KR*\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010}\u001a\u0004\u0018\u00010\u001e8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R+\u0010\u0087\u0001\u001a\u00030\u0082\u00012\u0007\u0010G\u001a\u00030\u0082\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R+\u0010\u008d\u0001\u001a\u00030\u0088\u00012\u0007\u0010G\u001a\u00030\u0088\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R+\u0010\u0093\u0001\u001a\u00030\u008e\u00012\u0007\u0010G\u001a\u00030\u008e\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R'\u0010\u0096\u0001\u001a\u00020\t2\u0006\u0010G\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0094\u0001\u0010K\"\u0005\b\u0095\u0001\u0010MR+\u0010\u0099\u0001\u001a\u0004\u0018\u00010\t2\b\u0010G\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0097\u0001\u0010K\"\u0005\b\u0098\u0001\u0010MR)\u0010\u009e\u0001\u001a\u00020,2\u0006\u0010G\u001a\u00020,8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0014\u0010 \u0001\u001a\u00020,8F¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010\u009b\u0001R\u0017\u0010£\u0001\u001a\u00020\u00068EX\u0084\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R2\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\t0\u00128F@FX\u0086\u000e¢\u0006\u000e\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0004\b\u0019\u0010\u0016R\u001c\u0010©\u0001\u001a\u00070¦\u0001R\u00020\u00008TX\u0094\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u0017\u0010«\u0001\u001a\u00020\u00068TX\u0094\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010¢\u0001R\u0017\u0010\u00ad\u0001\u001a\u00020\u00068UX\u0094\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010¢\u0001¨\u0006³\u0001"}, d2 = {"Lcom/facebook/login/widget/LoginButton;", "Lcom/facebook/FacebookButtonBase;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "", "analyticsButtonCreatedEventName", "analyticsButtonTappedEventName", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IILjava/lang/String;Ljava/lang/String;)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "permissions", "Lkotlin/l;", "setReadPermissions", "(Ljava/util/List;)V", "", "([Ljava/lang/String;)V", "setPermissions", "setPublishPermissions", "clearPermissions", "()V", "dismissToolTip", "Lcom/facebook/i;", "callbackManager", "Lcom/facebook/j;", "Lcom/facebook/login/n;", "callback", "registerCallback", "(Lcom/facebook/i;Lcom/facebook/j;)V", "unregisterCallback", "(Lcom/facebook/i;)V", "onAttachedToWindow", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "changed", "left", ProtocolConst.VAL_CORNER_TYPE_TOP, "right", ProtocolConst.VAL_CORNER_TYPE_BOTTOM, "onLayout", "(ZIIII)V", "onDetachedFromWindow", "Landroid/view/View;", "changedView", RemoteMessageConst.Notification.VISIBILITY, "onVisibilityChanged", "(Landroid/view/View;I)V", "configureButton", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "parseLoginButtonAttributes", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "getLoginButtonWidth", "(I)I", "setButtonText", "setButtonIcon", "setButtonRadius", "setButtonTransparency", "value", "k", "Ljava/lang/String;", "getLoginText", "()Ljava/lang/String;", "setLoginText", "(Ljava/lang/String;)V", "loginText", "l", "getLogoutText", "setLogoutText", "logoutText", "Lcom/facebook/login/widget/LoginButton$b;", "m", "Lcom/facebook/login/widget/LoginButton$b;", "getProperties", "()Lcom/facebook/login/widget/LoginButton$b;", "properties", "Lcom/facebook/login/widget/ToolTipPopup$Style;", "o", "Lcom/facebook/login/widget/ToolTipPopup$Style;", "getToolTipStyle", "()Lcom/facebook/login/widget/ToolTipPopup$Style;", "setToolTipStyle", "(Lcom/facebook/login/widget/ToolTipPopup$Style;)V", "toolTipStyle", "Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "p", "Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "getToolTipMode", "()Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "setToolTipMode", "(Lcom/facebook/login/widget/LoginButton$ToolTipMode;)V", "toolTipMode", "", "q", "J", "getToolTipDisplayTime", "()J", "setToolTipDisplayTime", "(J)V", "toolTipDisplayTime", "Lkotlin/e;", "Lcom/facebook/login/m;", "t", "Lkotlin/e;", "getLoginManagerLazy", "()Lkotlin/e;", "setLoginManagerLazy", "(Lkotlin/e;)V", "loginManagerLazy", "w", "getLoggerID", "loggerID", "<set-?>", "x", "Lcom/facebook/i;", "getCallbackManager", "()Lcom/facebook/i;", "Lcom/facebook/login/DefaultAudience;", "getDefaultAudience", "()Lcom/facebook/login/DefaultAudience;", "setDefaultAudience", "(Lcom/facebook/login/DefaultAudience;)V", "defaultAudience", "Lcom/facebook/login/LoginBehavior;", "getLoginBehavior", "()Lcom/facebook/login/LoginBehavior;", "setLoginBehavior", "(Lcom/facebook/login/LoginBehavior;)V", "loginBehavior", "Lcom/facebook/login/LoginTargetApp;", "getLoginTargetApp", "()Lcom/facebook/login/LoginTargetApp;", "setLoginTargetApp", "(Lcom/facebook/login/LoginTargetApp;)V", "loginTargetApp", "getAuthType", "setAuthType", "authType", "getMessengerPageId", "setMessengerPageId", "messengerPageId", "getResetMessengerState", "()Z", "setResetMessengerState", "(Z)V", "resetMessengerState", "getShouldSkipAccountDeduplication", "shouldSkipAccountDeduplication", "getLoginButtonContinueLabel", "()I", "loginButtonContinueLabel", "getPermissions", "()Ljava/util/List;", "Lcom/facebook/login/widget/LoginButton$c;", "getNewLoginClickListener", "()Lcom/facebook/login/widget/LoginButton$c;", "newLoginClickListener", "getDefaultStyleResource", "defaultStyleResource", "getDefaultRequestCode", "defaultRequestCode", "Companion", "a", "b", "c", "ToolTipMode", "facebook-login_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class LoginButton extends FacebookButtonBase {
    public boolean j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String loginText;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public String logoutText;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final b properties;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public ToolTipPopup.Style toolTipStyle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public ToolTipMode toolTipMode;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long toolTipDisplayTime;

    @Nullable
    public ToolTipPopup r;

    @Nullable
    public e s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public kotlin.e<? extends m> loginManagerLazy;

    @Nullable
    public Float u;
    public int v;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final String loggerID;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public i callbackManager;

    @Nullable
    public f y;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.facebook.login.widget.LoginButton$ToolTipMode, still in use, count: 1, list:
      (r0v0 com.facebook.login.widget.LoginButton$ToolTipMode) from 0x0031: SPUT (r0v0 com.facebook.login.widget.LoginButton$ToolTipMode) (LINE:50) com.facebook.login.widget.LoginButton.ToolTipMode.DEFAULT com.facebook.login.widget.LoginButton$ToolTipMode
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "", "", "stringValue", "", "intValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "I", "getIntValue", "()I", "Companion", "a", "AUTOMATIC", "DISPLAY_ALWAYS", "NEVER_DISPLAY", "facebook-login_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ToolTipMode {
        AUTOMATIC("automatic", 0),
        DISPLAY_ALWAYS("display_always", 1),
        NEVER_DISPLAY("never_display", 2);


        @NotNull
        private static final ToolTipMode DEFAULT = new ToolTipMode("automatic", 0);
        private final int intValue;

        @NotNull
        private final String stringValue;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        /* JADX INFO: renamed from: com.facebook.login.widget.LoginButton$ToolTipMode$a, reason: from kotlin metadata */
        public static final class Companion {
        }

        static {
        }

        private ToolTipMode(String str, int i) {
            super(str, i);
            this.stringValue = str;
            this.intValue = i;
        }

        public static ToolTipMode valueOf(String str) {
            kotlin.jvm.internal.i.f(str, "value");
            return (ToolTipMode) Enum.valueOf(ToolTipMode.class, str);
        }

        public static ToolTipMode[] values() {
            ToolTipMode[] toolTipModeArr = $VALUES;
            return (ToolTipMode[]) Arrays.copyOf(toolTipModeArr, toolTipModeArr.length);
        }

        public final int getIntValue() {
            return this.intValue;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.stringValue;
        }
    }

    public static class b {

        @NotNull
        public DefaultAudience a;

        @NotNull
        public List<String> b;

        @NotNull
        public LoginBehavior c;

        @NotNull
        public String d;

        @NotNull
        public LoginTargetApp e;

        @Nullable
        public String f;
        public boolean g;
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @NotNull
        public m a() {
            LoginTargetApp loginTargetApp;
            LoginButton loginButton = LoginButton.this;
            if (a.b(this)) {
                return null;
            }
            try {
                m mVarA = m.i.a();
                DefaultAudience defaultAudience = loginButton.getDefaultAudience();
                kotlin.jvm.internal.i.f(defaultAudience, "defaultAudience");
                mVarA.b = defaultAudience;
                LoginBehavior loginBehavior = loginButton.getLoginBehavior();
                kotlin.jvm.internal.i.f(loginBehavior, "loginBehavior");
                mVarA.a = loginBehavior;
                if (a.b(this)) {
                    loginTargetApp = null;
                } else {
                    try {
                        loginTargetApp = LoginTargetApp.FACEBOOK;
                    } catch (Throwable th) {
                        a.a(this, th);
                        loginTargetApp = null;
                    }
                }
                kotlin.jvm.internal.i.f(loginTargetApp, "targetApp");
                mVarA.g = loginTargetApp;
                String authType = loginButton.getAuthType();
                kotlin.jvm.internal.i.f(authType, "authType");
                mVarA.d = authType;
                a.b(this);
                mVarA.h = loginButton.getShouldSkipAccountDeduplication();
                mVarA.e = loginButton.getMessengerPageId();
                mVarA.f = loginButton.getResetMessengerState();
                return mVarA;
            } catch (Throwable th2) {
                a.a(this, th2);
                return null;
            }
        }

        public final void b() {
            LoginButton loginButton = LoginButton.this;
            if (a.b(this)) {
                return;
            }
            try {
                m mVarA = a();
                androidx.activity.result.d dVar = loginButton.y;
                if (dVar != null) {
                    m.c cVar = (m.c) dVar.a();
                    i callbackManager = loginButton.getCallbackManager();
                    if (callbackManager == null) {
                        callbackManager = new CallbackManagerImpl();
                    }
                    cVar.a = callbackManager;
                    dVar.b(loginButton.getProperties().b);
                    return;
                }
                if (loginButton.getFragment() != null) {
                    Fragment fragment = loginButton.getFragment();
                    if (fragment == null) {
                        return;
                    }
                    List<String> list = loginButton.getProperties().b;
                    String loggerID = loginButton.getLoggerID();
                    mVarA.getClass();
                    t tVar = new t();
                    tVar.a = fragment;
                    mVarA.d(tVar, list, loggerID);
                    return;
                }
                if (loginButton.getNativeFragment() != null) {
                    android.app.Fragment nativeFragment = loginButton.getNativeFragment();
                    if (nativeFragment == null) {
                        return;
                    }
                    List<String> list2 = loginButton.getProperties().b;
                    String loggerID2 = loginButton.getLoggerID();
                    mVarA.getClass();
                    t tVar2 = new t();
                    tVar2.b = nativeFragment;
                    mVarA.d(tVar2, list2, loggerID2);
                    return;
                }
                Activity activity = loginButton.getActivity();
                List<String> list3 = loginButton.getProperties().b;
                String loggerID3 = loginButton.getLoggerID();
                mVarA.getClass();
                kotlin.jvm.internal.i.f(activity, "activity");
                LoginClient.Request requestA = mVarA.a(new h(list3));
                if (loggerID3 != null) {
                    requestA.setAuthId(loggerID3);
                }
                mVarA.i(new m.a(activity), requestA);
            } catch (Throwable th) {
                a.a(this, th);
            }
        }

        public final void c(@NotNull Context context) {
            String string;
            LoginButton loginButton = LoginButton.this;
            if (a.b(this)) {
                return;
            }
            try {
                m mVarA = a();
                if (!loginButton.j) {
                    mVarA.f();
                    return;
                }
                String string2 = loginButton.getResources().getString(2131887282);
                kotlin.jvm.internal.i.e(string2, "resources.getString(R.string.com_facebook_loginview_log_out_action)");
                String string3 = loginButton.getResources().getString(2131887278);
                kotlin.jvm.internal.i.e(string3, "resources.getString(R.string.com_facebook_loginview_cancel_action)");
                Profile.INSTANCE.getClass();
                Profile profile = w.d.a().c;
                if ((profile == null ? null : profile.getName()) != null) {
                    String string4 = loginButton.getResources().getString(2131887284);
                    kotlin.jvm.internal.i.e(string4, "resources.getString(R.string.com_facebook_loginview_logged_in_as)");
                    string = String.format(string4, Arrays.copyOf(new Object[]{profile.getName()}, 1));
                } else {
                    string = loginButton.getResources().getString(2131887285);
                    kotlin.jvm.internal.i.e(string, "{\n          resources.getString(R.string.com_facebook_loginview_logged_in_using_facebook)\n        }");
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage(string).setCancelable(true).setPositiveButton((CharSequence) string2, (DialogInterface.OnClickListener) new com.aliexpress.module.qrcode.view.h(mVarA, 1)).setNegativeButton(string3, (DialogInterface.OnClickListener) null);
                builder.create().show();
            } catch (Throwable th) {
                a.a(this, th);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            LoginButton loginButton = LoginButton.this;
            if (a.b(this)) {
                return;
            }
            try {
                if (a.b(this)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.i.f(view, "v");
                    loginButton.callExternalOnClickListener(view);
                    AccessToken.INSTANCE.getClass();
                    AccessToken accessTokenD = AccessToken.Companion.d();
                    boolean zF = AccessToken.Companion.f();
                    if (zF) {
                        Context context = loginButton.getContext();
                        kotlin.jvm.internal.i.e(context, "context");
                        c(context);
                    } else {
                        b();
                    }
                    l lVar = new l(loginButton.getContext(), (String) null);
                    Bundle bundle = new Bundle();
                    bundle.putInt("logging_in", accessTokenD != null ? 0 : 1);
                    bundle.putInt("access_token_expired", zF ? 1 : 0);
                    p pVar = p.a;
                    if (d0.c()) {
                        lVar.f(bundle, "fb_login_view_usage");
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    a.a(this, th);
                    return;
                }
                a.a(this, th);
            } catch (Throwable th2) {
                a.a(this, th2);
            }
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ToolTipMode.values().length];
            iArr[ToolTipMode.AUTOMATIC.ordinal()] = 1;
            iArr[ToolTipMode.DISPLAY_ALWAYS.ordinal()] = 2;
            iArr[ToolTipMode.NEVER_DISPLAY.ordinal()] = 3;
            a = iArr;
        }
    }

    public static final class e extends g {
        public e() {
        }

        @Override // com.facebook.g
        public final void a(@Nullable AccessToken accessToken, @Nullable AccessToken accessToken2) {
            LoginButton loginButton = LoginButton.this;
            loginButton.setButtonText();
            loginButton.setButtonIcon();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2, @NotNull String str, @NotNull String str2) {
        super(context, attributeSet, i, i2, str, str2);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(str, "analyticsButtonCreatedEventName");
        kotlin.jvm.internal.i.f(str2, "analyticsButtonTappedEventName");
        b bVar = new b();
        bVar.a = DefaultAudience.FRIENDS;
        bVar.b = EmptyList.INSTANCE;
        bVar.c = LoginBehavior.NATIVE_WITH_FALLBACK;
        bVar.d = "rerequest";
        bVar.e = LoginTargetApp.FACEBOOK;
        this.properties = bVar;
        this.toolTipStyle = ToolTipPopup.Style.BLUE;
        ToolTipMode.INSTANCE.getClass();
        this.toolTipMode = ToolTipMode.DEFAULT;
        this.toolTipDisplayTime = 6000L;
        this.loginManagerLazy = kotlin.f.b(new kv1.a<m>() { // from class: com.facebook.login.widget.LoginButton$loginManagerLazy$1
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final m m56invoke() {
                return m.i.a();
            }
        });
        this.v = 255;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.i.e(string, "randomUUID().toString()");
        this.loggerID = string;
    }

    public final void clearPermissions() {
        b bVar = this.properties;
        bVar.getClass();
        bVar.b = EmptyList.INSTANCE;
    }

    @Override // com.facebook.FacebookButtonBase
    public void configureButton(@NotNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        if (a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(context, "context");
            super.configureButton(context, attrs, defStyleAttr, defStyleRes);
            setInternalOnClickListener(getNewLoginClickListener());
            parseLoginButtonAttributes(context, attrs, defStyleAttr, defStyleRes);
            if (isInEditMode()) {
                setBackgroundColor(getResources().getColor(2131100040));
                setLoginText("Continue with Facebook");
            } else {
                this.s = new e();
            }
            setButtonText();
            setButtonRadius();
            setButtonTransparency();
            setButtonIcon();
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void dismissToolTip() {
        ToolTipPopup toolTipPopup = this.r;
        if (toolTipPopup != null) {
            toolTipPopup.a();
        }
        this.r = null;
    }

    public final void e() {
        if (a.b(this)) {
            return;
        }
        try {
            int i = d.a[this.toolTipMode.ordinal()];
            if (i == 1) {
                p0 p0Var = p0.a;
                q0.e(getContext(), "context");
                p.d().execute(new j(p.b(), this, 1));
                return;
            }
            if (i != 2) {
                return;
            }
            String string = getResources().getString(2131887293);
            kotlin.jvm.internal.i.e(string, "resources.getString(R.string.com_facebook_tooltip_default)");
            f(string);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void f(String str) {
        if (a.b(this)) {
            return;
        }
        try {
            ToolTipPopup toolTipPopup = new ToolTipPopup(str, this);
            ToolTipPopup.Style style = this.toolTipStyle;
            if (!a.b(toolTipPopup)) {
                try {
                    kotlin.jvm.internal.i.f(style, "style");
                    toolTipPopup.f = style;
                } catch (Throwable th) {
                    a.a(toolTipPopup, th);
                }
            }
            long j = this.toolTipDisplayTime;
            if (!a.b(toolTipPopup)) {
                try {
                    toolTipPopup.g = j;
                } catch (Throwable th2) {
                    a.a(toolTipPopup, th2);
                }
            }
            toolTipPopup.b();
            this.r = toolTipPopup;
        } catch (Throwable th3) {
            a.a(this, th3);
        }
    }

    public final int g(String str) {
        if (a.b(this)) {
            return 0;
        }
        try {
            return getCompoundPaddingLeft() + getCompoundDrawablePadding() + measureTextWidth(str) + getCompoundPaddingRight();
        } catch (Throwable th) {
            a.a(this, th);
            return 0;
        }
    }

    @NotNull
    public final String getAuthType() {
        return this.properties.d;
    }

    @Nullable
    public final i getCallbackManager() {
        return this.callbackManager;
    }

    @NotNull
    public final DefaultAudience getDefaultAudience() {
        return this.properties.a;
    }

    @Override // com.facebook.FacebookButtonBase
    public int getDefaultRequestCode() {
        if (a.b(this)) {
            return 0;
        }
        try {
            return CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
        } catch (Throwable th) {
            a.a(this, th);
            return 0;
        }
    }

    @Override // com.facebook.FacebookButtonBase
    public int getDefaultStyleResource() {
        return 2131953027;
    }

    @NotNull
    public final String getLoggerID() {
        return this.loggerID;
    }

    @NotNull
    public final LoginBehavior getLoginBehavior() {
        return this.properties.c;
    }

    @StringRes
    public final int getLoginButtonContinueLabel() {
        return 2131887280;
    }

    public final int getLoginButtonWidth(int widthMeasureSpec) {
        if (a.b(this)) {
            return 0;
        }
        try {
            Resources resources = getResources();
            String string = this.loginText;
            if (string == null) {
                string = resources.getString(2131887280);
                int iG = g(string);
                if (View.resolveSize(iG, widthMeasureSpec) < iG) {
                    string = resources.getString(2131887279);
                }
            }
            return g(string);
        } catch (Throwable th) {
            a.a(this, th);
            return 0;
        }
    }

    @NotNull
    public final kotlin.e<m> getLoginManagerLazy() {
        return this.loginManagerLazy;
    }

    @NotNull
    public final LoginTargetApp getLoginTargetApp() {
        return this.properties.e;
    }

    @Nullable
    public final String getLoginText() {
        return this.loginText;
    }

    @Nullable
    public final String getLogoutText() {
        return this.logoutText;
    }

    @Nullable
    public final String getMessengerPageId() {
        return this.properties.f;
    }

    @NotNull
    public c getNewLoginClickListener() {
        return new c();
    }

    @NotNull
    public final List<String> getPermissions() {
        return this.properties.b;
    }

    @NotNull
    public final b getProperties() {
        return this.properties;
    }

    public final boolean getResetMessengerState() {
        return this.properties.g;
    }

    public final boolean getShouldSkipAccountDeduplication() {
        this.properties.getClass();
        return false;
    }

    public final long getToolTipDisplayTime() {
        return this.toolTipDisplayTime;
    }

    @NotNull
    public final ToolTipMode getToolTipMode() {
        return this.toolTipMode;
    }

    @NotNull
    public final ToolTipPopup.Style getToolTipStyle() {
        return this.toolTipStyle;
    }

    @Override // com.facebook.FacebookButtonBase, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        boolean z;
        if (a.b(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (getContext() instanceof androidx.activity.result.h) {
                androidx.activity.result.h context = getContext();
                if (context == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
                }
                androidx.activity.result.g activityResultRegistry = context.getActivityResultRegistry();
                m mVar = (m) this.loginManagerLazy.getValue();
                i iVar = this.callbackManager;
                String str = this.loggerID;
                mVar.getClass();
                this.y = activityResultRegistry.d("facebook-login", mVar.new c(iVar, str), new android.taobao.windvane.jsbridge.c());
            }
            e eVar = this.s;
            if (eVar != null && (z = eVar.c)) {
                if (!z) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
                    eVar.b.c(eVar.a, intentFilter);
                    eVar.c = true;
                }
                setButtonText();
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        if (a.b(this)) {
            return;
        }
        try {
            super.onDetachedFromWindow();
            f fVar = this.y;
            if (fVar != null) {
                fVar.c();
            }
            e eVar = this.s;
            if (eVar != null && eVar.c) {
                eVar.b.e(eVar.a);
                eVar.c = false;
            }
            dismissToolTip();
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @Override // com.facebook.FacebookButtonBase, android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        if (a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(canvas, "canvas");
            super.onDraw(canvas);
            if (this.n || isInEditMode()) {
                return;
            }
            this.n = true;
            e();
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (a.b(this)) {
            return;
        }
        try {
            super.onLayout(changed, left, top, right, bottom);
            try {
                setButtonText();
            } catch (Throwable th) {
                th = th;
                a.a(this, th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (a.b(this)) {
            return;
        }
        try {
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            int compoundPaddingTop = getCompoundPaddingTop() + ((int) Math.ceil(Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom))) + getCompoundPaddingBottom();
            Resources resources = getResources();
            int loginButtonWidth = getLoginButtonWidth(widthMeasureSpec);
            String string = this.logoutText;
            if (string == null) {
                string = resources.getString(2131887283);
                kotlin.jvm.internal.i.e(string, "resources.getString(R.string.com_facebook_loginview_log_out_button)");
            }
            setMeasuredDimension(View.resolveSize(Math.max(loginButtonWidth, g(string)), widthMeasureSpec), compoundPaddingTop);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        if (a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(changedView, "changedView");
            super.onVisibilityChanged(changedView, visibility);
            if (visibility != 0) {
                dismissToolTip();
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void parseLoginButtonAttributes(@NotNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        ToolTipMode toolTipMode;
        if (a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(context, "context");
            ToolTipMode.Companion companion = ToolTipMode.INSTANCE;
            companion.getClass();
            this.toolTipMode = ToolTipMode.DEFAULT;
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, com.aliexpress.app.d.e4, defStyleAttr, defStyleRes);
            kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes, "context\n            .theme\n            .obtainStyledAttributes(\n                attrs, R.styleable.com_facebook_login_view, defStyleAttr, defStyleRes)");
            try {
                this.j = typedArrayObtainStyledAttributes.getBoolean(0, true);
                setLoginText(typedArrayObtainStyledAttributes.getString(3));
                setLogoutText(typedArrayObtainStyledAttributes.getString(4));
                companion.getClass();
                int i = typedArrayObtainStyledAttributes.getInt(5, ToolTipMode.DEFAULT.getIntValue());
                companion.getClass();
                ToolTipMode[] toolTipModeArrValues = ToolTipMode.values();
                int length = toolTipModeArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        toolTipMode = null;
                        break;
                    }
                    toolTipMode = toolTipModeArrValues[i2];
                    if (toolTipMode.getIntValue() == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (toolTipMode == null) {
                    ToolTipMode.INSTANCE.getClass();
                    toolTipMode = ToolTipMode.DEFAULT;
                }
                this.toolTipMode = toolTipMode;
                if (typedArrayObtainStyledAttributes.hasValue(1)) {
                    this.u = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(1, BitmapDescriptorFactory.HUE_RED));
                }
                int integer = typedArrayObtainStyledAttributes.getInteger(2, 255);
                this.v = integer;
                int iMax = Math.max(0, integer);
                this.v = iMax;
                this.v = Math.min(255, iMax);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void registerCallback(@NotNull i callbackManager, @NotNull final com.facebook.j<n> callback) {
        kotlin.jvm.internal.i.f(callbackManager, "callbackManager");
        kotlin.jvm.internal.i.f(callback, "callback");
        final m mVar = (m) this.loginManagerLazy.getValue();
        mVar.getClass();
        if (!(callbackManager instanceof CallbackManagerImpl)) {
            throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
        }
        int requestCode = CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
        ((CallbackManagerImpl) callbackManager).a.put(Integer.valueOf(requestCode), new CallbackManagerImpl.a() { // from class: com.facebook.login.k
            @Override // com.facebook.internal.CallbackManagerImpl.a
            public final boolean a(int i, Intent intent) {
                m mVar2 = mVar;
                kotlin.jvm.internal.i.f(mVar2, "this$0");
                mVar2.h(i, intent, callback);
                return true;
            }
        });
        if (this.callbackManager == null) {
            this.callbackManager = callbackManager;
        }
    }

    public final void setAuthType(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "value");
        b bVar = this.properties;
        bVar.getClass();
        bVar.d = str;
    }

    public final void setButtonIcon() {
        if (a.b(this)) {
            return;
        }
        try {
            setCompoundDrawablesWithIntrinsicBounds(AppCompatResources.getDrawable(getContext(), 2131231584), (Drawable) null, (Drawable) null, (Drawable) null);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @TargetApi(29)
    public final void setButtonRadius() {
        int iA;
        if (a.b(this)) {
            return;
        }
        try {
            Float f = this.u;
            if (f == null) {
                return;
            }
            float fFloatValue = f.floatValue();
            Drawable background = getBackground();
            if (Build.VERSION.SDK_INT >= 29 && (background instanceof StateListDrawable) && (iA = n1.a((StateListDrawable) background)) > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    Drawable drawableA = o1.a((StateListDrawable) background, i);
                    GradientDrawable gradientDrawable = drawableA instanceof GradientDrawable ? (GradientDrawable) drawableA : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setCornerRadius(fFloatValue);
                    }
                    if (i2 >= iA) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setCornerRadius(fFloatValue);
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void setButtonText() {
        if (a.b(this)) {
            return;
        }
        try {
            Resources resources = getResources();
            if (!isInEditMode()) {
                AccessToken.INSTANCE.getClass();
                if (AccessToken.Companion.f()) {
                    String string = this.logoutText;
                    if (string == null) {
                        string = resources.getString(2131887283);
                    }
                    setText(string);
                    return;
                }
            }
            String str = this.loginText;
            if (str != null) {
                setText(str);
                return;
            }
            String string2 = resources.getString(getLoginButtonContinueLabel());
            kotlin.jvm.internal.i.e(string2, "resources.getString(loginButtonContinueLabel)");
            int width = getWidth();
            if (width != 0 && g(string2) > width) {
                string2 = resources.getString(2131887279);
                kotlin.jvm.internal.i.e(string2, "resources.getString(R.string.com_facebook_loginview_log_in_button)");
            }
            setText(string2);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void setButtonTransparency() {
        if (a.b(this)) {
            return;
        }
        try {
            getBackground().setAlpha(this.v);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void setDefaultAudience(@NotNull DefaultAudience defaultAudience) {
        kotlin.jvm.internal.i.f(defaultAudience, "value");
        b bVar = this.properties;
        bVar.getClass();
        bVar.a = defaultAudience;
    }

    public final void setLoginBehavior(@NotNull LoginBehavior loginBehavior) {
        kotlin.jvm.internal.i.f(loginBehavior, "value");
        b bVar = this.properties;
        bVar.getClass();
        bVar.c = loginBehavior;
    }

    public final void setLoginManagerLazy(@NotNull kotlin.e<? extends m> eVar) {
        kotlin.jvm.internal.i.f(eVar, "<set-?>");
        this.loginManagerLazy = eVar;
    }

    public final void setLoginTargetApp(@NotNull LoginTargetApp loginTargetApp) {
        kotlin.jvm.internal.i.f(loginTargetApp, "value");
        b bVar = this.properties;
        bVar.getClass();
        bVar.e = loginTargetApp;
    }

    public final void setLoginText(@Nullable String str) {
        this.loginText = str;
        setButtonText();
    }

    public final void setLogoutText(@Nullable String str) {
        this.logoutText = str;
        setButtonText();
    }

    public final void setMessengerPageId(@Nullable String str) {
        this.properties.f = str;
    }

    public final void setPermissions(@NotNull String... permissions) {
        kotlin.jvm.internal.i.f(permissions, "permissions");
        Object[] objArrCopyOf = Arrays.copyOf(permissions, permissions.length);
        kotlin.jvm.internal.i.f(objArrCopyOf, "elements");
        ArrayList arrayListL = o.l(objArrCopyOf);
        b bVar = this.properties;
        bVar.getClass();
        bVar.b = arrayListL;
    }

    @Deprecated(message = "Use setPermissions instead", replaceWith = @ReplaceWith(expression = "setPermissions", imports = {}))
    public final void setPublishPermissions(@NotNull List<String> permissions) {
        kotlin.jvm.internal.i.f(permissions, "permissions");
        b bVar = this.properties;
        bVar.getClass();
        bVar.b = permissions;
    }

    @Deprecated(message = "Use setPermissions instead", replaceWith = @ReplaceWith(expression = "setPermissions", imports = {}))
    public final void setReadPermissions(@NotNull List<String> permissions) {
        kotlin.jvm.internal.i.f(permissions, "permissions");
        b bVar = this.properties;
        bVar.getClass();
        bVar.b = permissions;
    }

    public final void setResetMessengerState(boolean z) {
        this.properties.g = z;
    }

    public final void setToolTipDisplayTime(long j) {
        this.toolTipDisplayTime = j;
    }

    public final void setToolTipMode(@NotNull ToolTipMode toolTipMode) {
        kotlin.jvm.internal.i.f(toolTipMode, "<set-?>");
        this.toolTipMode = toolTipMode;
    }

    public final void setToolTipStyle(@NotNull ToolTipPopup.Style style) {
        kotlin.jvm.internal.i.f(style, "<set-?>");
        this.toolTipStyle = style;
    }

    public final void unregisterCallback(@NotNull i callbackManager) {
        kotlin.jvm.internal.i.f(callbackManager, "callbackManager");
        ((m) this.loginManagerLazy.getValue()).getClass();
        if (!(callbackManager instanceof CallbackManagerImpl)) {
            throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((CallbackManagerImpl) callbackManager).a.remove(Integer.valueOf(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode()));
    }

    @Deprecated(message = "Use setPermissions instead", replaceWith = @ReplaceWith(expression = "setPermissions", imports = {}))
    public final void setPublishPermissions(@NotNull String... permissions) {
        kotlin.jvm.internal.i.f(permissions, "permissions");
        Object[] objArrCopyOf = Arrays.copyOf(permissions, permissions.length);
        kotlin.jvm.internal.i.f(objArrCopyOf, "elements");
        ArrayList arrayListL = o.l(objArrCopyOf);
        b bVar = this.properties;
        bVar.getClass();
        bVar.b = arrayListL;
    }

    @Deprecated(message = "Use setPermissions instead", replaceWith = @ReplaceWith(expression = "setPermissions", imports = {}))
    public final void setReadPermissions(@NotNull String... permissions) {
        kotlin.jvm.internal.i.f(permissions, "permissions");
        Object[] objArrCopyOf = Arrays.copyOf(permissions, permissions.length);
        kotlin.jvm.internal.i.f(objArrCopyOf, "elements");
        ArrayList arrayListL = o.l(objArrCopyOf);
        b bVar = this.properties;
        bVar.getClass();
        bVar.b = arrayListL;
    }

    public final void setPermissions(@NotNull List<String> list) {
        kotlin.jvm.internal.i.f(list, "value");
        b bVar = this.properties;
        bVar.getClass();
        bVar.b = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context) {
        this(context, null, 0, 0, "fb_login_button_create", "fb_login_button_did_tap");
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, "fb_login_button_create", "fb_login_button_did_tap");
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, "fb_login_button_create", "fb_login_button_did_tap");
        kotlin.jvm.internal.i.f(context, "context");
    }
}
