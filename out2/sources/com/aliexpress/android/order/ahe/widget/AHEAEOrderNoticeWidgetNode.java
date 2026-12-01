package com.aliexpress.android.order.ahe.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.e0;
import androidx.lifecycle.x;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.moduleaisku.ui.u1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.module.push.service.subscribe.AheSubscribeViewCallback;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.a;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z70.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0001^\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003bcdB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010\u0005J!\u0010!\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010\"\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010\u0005J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u00012\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010\u00012\u0006\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u00104\u001a\u0004\u0018\u00010/H\u0014¢\u0006\u0004\b5\u00106J!\u0010:\u001a\u00020\u00152\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00182\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\u00152\b\u0010>\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b?\u0010@J!\u0010C\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u00182\b\u0010B\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\t2\b\u0010E\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\t2\b\u0010H\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bI\u0010GJ)\u0010M\u001a\u00020\t2\b\u0010J\u001a\u0004\u0018\u00010\u00182\u0006\u0010K\u001a\u00020\u00062\b\u0010L\u001a\u0004\u0018\u00010'¢\u0006\u0004\bM\u0010NJ\u0019\u0010Q\u001a\u00020\u00152\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bQ\u0010RR\u0018\u0010H\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0018\u0010E\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010SR\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010W\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Y\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010XR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\t0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010VR\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006e"}, d2 = {"Lcom/aliexpress/android/order/ahe/widget/AHEAEOrderNoticeWidgetNode;", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "Lcom/aliexpress/module/push/service/subscribe/AheSubscribeViewCallback;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "widthMeasureSpec", "heightMeasureSpec", InitSecurityBridge.BLANK_STRING, "measureContent", "(II)Z", "measureReach", "Landroid/content/Context;", "context", "measureNotice", "(Landroid/content/Context;II)Z", "Landroid/view/ViewGroup;", "root", "Landroid/widget/TextView;", "textView", "Lkotlin/l;", "renderNotice", "(Landroid/view/ViewGroup;Landroid/widget/TextView;)V", InitSecurityBridge.BLANK_STRING, "html", "applyHtmlContent", "(Landroid/widget/TextView;Ljava/lang/String;)V", "renderReach", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/widget/TextView;)V", "reuseReachView", "(Landroid/view/ViewGroup;)V", "removeReachView", "detachReachView", "registerAuthEvent", "unregisterAuthEvent", "value", "dp", "(Landroid/content/Context;I)I", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "widgetNode", "deepClone", "onClone", "(Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;Z)V", "Landroid/view/View;", "onCreateView", "(Landroid/content/Context;)Landroid/view/View;", "onMeasure", "(II)V", "weakView", "onRenderView", "(Landroid/content/Context;Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "key", "attr", "onSetStringAttribute", "(JLjava/lang/String;)V", "getDefaultValueForStringAttr", "(J)Ljava/lang/String;", "resultView", "onSuc", "(Landroid/view/View;)V", INoCaptchaComponent.errorCode, "errorMsg", "onFailed", "(Ljava/lang/String;Ljava/lang/String;)V", "scene", "isReachScene", "(Ljava/lang/String;)Z", "bgColor", "shouldApplyBackground", CategoryAheDispatchEventHandler.KEY_EVENT_NAME, "eventId", "payload", "isAuthEventHit", "(Ljava/lang/String;ILjava/lang/Object;)Z", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "Ljava/lang/String;", "content", "isReachViewRequested", "Z", "rootView", "Landroid/view/View;", "reachView", "Landroidx/lifecycle/e0;", "reachLiveData", "Landroidx/lifecycle/e0;", "isEventRegistered", "com/aliexpress/android/order/ahe/widget/AHEAEOrderNoticeWidgetNode$c", "attachStateChangeListener", "Lcom/aliexpress/android/order/ahe/widget/AHEAEOrderNoticeWidgetNode$c;", "Companion", "Builder", "a", "b", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEAEOrderNoticeWidgetNode extends AHEWidgetNode implements AheSubscribeViewCallback, a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEORDERNOTICE_BGCOLOR = 4692251727942617679L;
    public static final long AHEAEORDERNOTICE_CONTENT = 4730602617474022914L;
    public static final long AHEAEORDERNOTICE_SCENE = 19473721412211L;
    public static final long AHE_WIDGET_AEORDERNOTICE = -4783666739466319119L;
    private static final int AUTH_EVENT_ID = 1000;

    @NotNull
    private static final String AUTH_EVENT_NAME = "tapSettingsAuthBar";

    @NotNull
    private static final String DEFAULT_BACKGROUND_COLOR = "#FFFFF1E9";
    private static final float DP_ROUNDING = 0.5f;

    @NotNull
    private static final String NOTICE_LINK_COLOR = "#FF2277FF";
    private static final int NOTICE_PADDING_HORIZONTAL_DP = 10;
    private static final int NOTICE_PADDING_VERTICAL_DP = 12;

    @NotNull
    private static final String NOTICE_TEXT_COLOR = "#FFD3031C";
    private static final float NOTICE_TEXT_SIZE_SP = 12.0f;

    @NotNull
    private static final String NOTICE_TEXT_VIEW_TAG = "ae_order_notice_text_view";

    @NotNull
    private static final String REACH_SCENE = "reach";

    @NotNull
    private static final String SUBSCRIBE_SCENE = "order";
    private boolean isEventRegistered;
    private boolean isReachViewRequested;

    @Nullable
    private View reachView;

    @Nullable
    private View rootView;

    @Nullable
    private String bgColor = InitSecurityBridge.BLANK_STRING;

    @Nullable
    private String content = InitSecurityBridge.BLANK_STRING;

    @Nullable
    private String scene = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private final e0<Boolean> reachLiveData = new e0<>();

    @NotNull
    private final c attachStateChangeListener = new c();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/order/ahe/widget/AHEAEOrderNoticeWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public AHEWidgetNode build(@Nullable Object data) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-985279577") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-985279577", new Object[]{this, data}) : new AHEAEOrderNoticeWidgetNode();
        }
    }

    public static final class b extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        public b(@Nullable String str) {
            this.a = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1477880958")) {
                iSurgeon.surgeon$dispatch("1477880958", new Object[]{this, view});
                return;
            }
            i.f(view, "widget");
            String str = this.a;
            if (str == null || str.length() == 0) {
                return;
            }
            try {
                Result.constructor-impl(Boolean.valueOf(Nav.d(view.getContext()).z(str)));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public static final class c implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1966398992")) {
                iSurgeon.surgeon$dispatch("1966398992", new Object[]{this, view});
            } else {
                i.f(view, "v");
                AHEAEOrderNoticeWidgetNode.this.registerAuthEvent();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "47324813")) {
                iSurgeon.surgeon$dispatch("47324813", new Object[]{this, view});
            } else {
                i.f(view, "v");
                AHEAEOrderNoticeWidgetNode.this.unregisterAuthEvent();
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
    private final void applyHtmlContent(TextView textView, String html) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812099168")) {
            iSurgeon.surgeon$dispatch("812099168", new Object[]{this, textView, html});
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(html));
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        i.e(uRLSpanArr, "urlSpans");
        for (URLSpan uRLSpan : uRLSpanArr) {
            String url = uRLSpan.getURL();
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            int spanFlags = spannableStringBuilder.getSpanFlags(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new b(url), spanStart, spanEnd, spanFlags);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void detachReachView(ViewGroup root, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511492498")) {
            iSurgeon.surgeon$dispatch("-1511492498", new Object[]{this, root, textView});
            return;
        }
        for (int childCount = root.getChildCount() - 1; -1 < childCount; childCount--) {
            if (root.getChildAt(childCount) != textView) {
                root.removeViewAt(childCount);
            }
        }
        this.reachView = null;
        this.isReachViewRequested = false;
    }

    private final int dp(Context context, int value) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "557257552") ? ((Integer) iSurgeon.surgeon$dispatch("557257552", new Object[]{this, context, Integer.valueOf(value)})).intValue() : (int) ((value * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final boolean measureContent(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129977527")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("129977527", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)})).booleanValue();
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        Context contextQ = aHERuntimeContext != null ? aHERuntimeContext.q() : null;
        if (contextQ == null) {
            return false;
        }
        return isReachScene(this.scene) ? measureReach(widthMeasureSpec, heightMeasureSpec) : measureNotice(contextQ, widthMeasureSpec, heightMeasureSpec);
    }

    private final boolean measureNotice(Context context, int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768606310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("768606310", new Object[]{this, context, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)})).booleanValue();
        }
        String str = this.content;
        boolean z = View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 && View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824;
        if (str == null || str.length() == 0 || z) {
            return false;
        }
        int iDp = dp(context, 10) * 2;
        int iDp2 = dp(context, 12) * 2;
        int size = View.MeasureSpec.getSize(widthMeasureSpec) - iDp;
        if (size < 0) {
            size = 0;
        }
        TextView textView = new TextView(context);
        textView.setTextSize(NOTICE_TEXT_SIZE_SP);
        textView.setText(Html.fromHtml(str));
        textView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        setMeasuredDimension(AHEWidgetNode.resolveSize(textView.getMeasuredWidth() + iDp, widthMeasureSpec), AHEWidgetNode.resolveSize(textView.getMeasuredHeight() + iDp2, heightMeasureSpec));
        return true;
    }

    private final boolean measureReach(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760281667")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-760281667", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)})).booleanValue();
        }
        View view = this.reachView;
        if (view == null || view.getVisibility() == 8) {
            return false;
        }
        view.measure(View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 ? widthMeasureSpec : View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(widthMeasureSpec), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        setMeasuredDimension(AHEWidgetNode.resolveSize(view.getMeasuredWidth(), widthMeasureSpec), AHEWidgetNode.resolveSize(view.getMeasuredHeight(), heightMeasureSpec));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerAuthEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137748813")) {
            iSurgeon.surgeon$dispatch("1137748813", new Object[]{this});
            return;
        }
        try {
            if (!this.isEventRegistered) {
                EventCenter.b().e(this, new EventType[]{EventType.build(AUTH_EVENT_NAME, 1000)});
                this.isEventRegistered = true;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    private final void removeReachView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594047288")) {
            iSurgeon.surgeon$dispatch("-594047288", new Object[]{this});
            return;
        }
        try {
            View view = this.reachView;
            if (view != null) {
                View view2 = this.rootView;
                ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                this.reachView = null;
            }
            View view3 = this.rootView;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            requestLayout();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    private final void renderNotice(ViewGroup root, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238203717")) {
            iSurgeon.surgeon$dispatch("238203717", new Object[]{this, root, textView});
            return;
        }
        try {
            detachReachView(root, textView);
            root.setVisibility(0);
            if (textView != null) {
                textView.setVisibility(0);
                textView.setLinkTextColor(Color.parseColor(NOTICE_LINK_COLOR));
                applyHtmlContent(textView, this.content);
                String str = this.bgColor;
                if (str == null) {
                    str = DEFAULT_BACKGROUND_COLOR;
                } else {
                    if (!shouldApplyBackground(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = DEFAULT_BACKGROUND_COLOR;
                    }
                }
                textView.setBackgroundColor(d.a.a(Color.parseColor(DEFAULT_BACKGROUND_COLOR), str));
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    private final void renderReach(Context context, ViewGroup root, TextView textView) {
        int i = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169339876")) {
            iSurgeon.surgeon$dispatch("-169339876", new Object[]{this, context, root, textView});
            return;
        }
        if (textView != null) {
            try {
                textView.setVisibility(8);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
        if (serviceInstance != null) {
            x xVar = context instanceof x ? (x) context : null;
            if (xVar != null) {
                this.reachLiveData.f(xVar, new u1(this, i));
            }
            if (this.isReachViewRequested) {
                reuseReachView(root);
            } else {
                this.isReachViewRequested = true;
                root.setVisibility(8);
                serviceInstance.requestSubscribeDelivery(context, SUBSCRIBE_SCENE, this);
            }
        }
        Result.constructor-impl(l.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderReach$lambda-4$lambda-3$lambda-2, reason: not valid java name */
    public static final void m833renderReach$lambda4$lambda3$lambda2(AHEAEOrderNoticeWidgetNode aHEAEOrderNoticeWidgetNode, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643068696")) {
            iSurgeon.surgeon$dispatch("1643068696", new Object[]{aHEAEOrderNoticeWidgetNode, bool});
        } else {
            i.f(aHEAEOrderNoticeWidgetNode, "$this_runCatching");
            aHEAEOrderNoticeWidgetNode.removeReachView();
        }
    }

    private final void reuseReachView(ViewGroup root) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594417847")) {
            iSurgeon.surgeon$dispatch("-1594417847", new Object[]{this, root});
            return;
        }
        View view = this.reachView;
        if (view == null) {
            root.setVisibility(8);
        } else {
            root.setVisibility(0);
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterAuthEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36365734")) {
            iSurgeon.surgeon$dispatch("36365734", new Object[]{this});
            return;
        }
        try {
            if (this.isEventRegistered) {
                this.isEventRegistered = false;
                EventCenter.b().f(this);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public AHEWidgetNode build(@Nullable Object data) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1448128752") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1448128752", new Object[]{this, data}) : new AHEAEOrderNoticeWidgetNode();
    }

    @NotNull
    public String getDefaultValueForStringAttr(long key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544717915")) {
            return (String) iSurgeon.surgeon$dispatch("-1544717915", new Object[]{this, Long.valueOf(key)});
        }
        if (key == AHEAEORDERNOTICE_CONTENT || key == 19473721412211L || key == AHEAEORDERNOTICE_BGCOLOR) {
            return InitSecurityBridge.BLANK_STRING;
        }
        String defaultValueForStringAttr = super.getDefaultValueForStringAttr(key);
        i.e(defaultValueForStringAttr, "super.getDefaultValueForStringAttr(key)");
        return defaultValueForStringAttr;
    }

    public final boolean isAuthEventHit(@Nullable String eventName, int eventId, @Nullable Object payload) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657423446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1657423446", new Object[]{this, eventName, Integer.valueOf(eventId), payload})).booleanValue();
        }
        return AUTH_EVENT_NAME.equals(eventName) && eventId == 1000 && SUBSCRIBE_SCENE.equals(payload);
    }

    public final boolean isReachScene(@Nullable String scene) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1338068743") ? ((Boolean) iSurgeon.surgeon$dispatch("-1338068743", new Object[]{this, scene})).booleanValue() : REACH_SCENE.equals(scene);
    }

    public void onClone(@Nullable AHEWidgetNode widgetNode, boolean deepClone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587376484")) {
            iSurgeon.surgeon$dispatch("-587376484", new Object[]{this, widgetNode, Boolean.valueOf(deepClone)});
            return;
        }
        if (widgetNode instanceof AHEAEOrderNoticeWidgetNode) {
            super.onClone(widgetNode, deepClone);
            AHEAEOrderNoticeWidgetNode aHEAEOrderNoticeWidgetNode = (AHEAEOrderNoticeWidgetNode) widgetNode;
            this.bgColor = aHEAEOrderNoticeWidgetNode.bgColor;
            this.content = aHEAEOrderNoticeWidgetNode.content;
            this.scene = aHEAEOrderNoticeWidgetNode.scene;
        }
    }

    @NotNull
    public View onCreateView(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299854372")) {
            return (View) iSurgeon.surgeon$dispatch("-1299854372", new Object[]{this, context});
        }
        i.f(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(context);
        textView.setTag(NOTICE_TEXT_VIEW_TAG);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        textView.setGravity(8388611);
        textView.setTextDirection(5);
        textView.setTextColor(Color.parseColor(NOTICE_TEXT_COLOR));
        textView.setTextSize(NOTICE_TEXT_SIZE_SP);
        textView.setLinkTextColor(Color.parseColor(NOTICE_LINK_COLOR));
        int iDp = dp(context, 10);
        int iDp2 = dp(context, 12);
        textView.setPadding(iDp, iDp2, iDp, iDp2);
        textView.setBackgroundColor(Color.parseColor(DEFAULT_BACKGROUND_COLOR));
        frameLayout.addView(textView);
        this.rootView = frameLayout;
        registerAuthEvent();
        frameLayout.addOnAttachStateChangeListener(this.attachStateChangeListener);
        return frameLayout;
    }

    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552096045")) {
            iSurgeon.surgeon$dispatch("552096045", new Object[]{this, event});
            return;
        }
        if (event != null) {
            try {
                if (isAuthEventHit(event.getEventName(), event.getEventId(), event.getObject())) {
                    removeReachView();
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        Result.constructor-impl(l.a);
    }

    public void onFailed(@NotNull String errorCode, @Nullable String errorMsg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793918086")) {
            iSurgeon.surgeon$dispatch("793918086", new Object[]{this, errorCode, errorMsg});
            return;
        }
        i.f(errorCode, INoCaptchaComponent.errorCode);
        try {
            View view = this.rootView;
            if (view != null) {
                view.setVisibility(8);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2032586077")) {
            iSurgeon.surgeon$dispatch("2032586077", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
        } else {
            if (measureContent(widthMeasureSpec, heightMeasureSpec)) {
                return;
            }
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void onRenderView(@NotNull Context context, @Nullable View weakView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341915038")) {
            iSurgeon.surgeon$dispatch("341915038", new Object[]{this, context, weakView});
            return;
        }
        i.f(context, "context");
        super.onRenderView(context, weakView);
        ViewGroup viewGroup = weakView instanceof ViewGroup ? (ViewGroup) weakView : null;
        if (viewGroup == null) {
            return;
        }
        this.rootView = viewGroup;
        View viewFindViewWithTag = viewGroup.findViewWithTag(NOTICE_TEXT_VIEW_TAG);
        TextView textView = viewFindViewWithTag instanceof TextView ? (TextView) viewFindViewWithTag : null;
        if (isReachScene(this.scene)) {
            renderReach(context, viewGroup, textView);
        } else {
            renderNotice(viewGroup, textView);
        }
    }

    public void onSetStringAttribute(long key, @Nullable String attr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585610136")) {
            iSurgeon.surgeon$dispatch("-1585610136", new Object[]{this, Long.valueOf(key), attr});
            return;
        }
        if (key == AHEAEORDERNOTICE_CONTENT) {
            this.content = attr;
            return;
        }
        if (key == 19473721412211L) {
            this.scene = attr;
        } else if (key == AHEAEORDERNOTICE_BGCOLOR) {
            this.bgColor = attr;
        } else {
            super.onSetStringAttribute(key, attr);
        }
    }

    public void onSuc(@Nullable View resultView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620822296")) {
            iSurgeon.surgeon$dispatch("620822296", new Object[]{this, resultView});
            return;
        }
        try {
            View view = this.rootView;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                View viewFindViewWithTag = viewGroup.findViewWithTag(NOTICE_TEXT_VIEW_TAG);
                TextView textView = viewFindViewWithTag instanceof TextView ? (TextView) viewFindViewWithTag : null;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (resultView != null && resultView.getParent() == null) {
                    this.reachView = resultView;
                    resultView.setVisibility(0);
                    viewGroup.addView(resultView, new FrameLayout.LayoutParams(-1, -2));
                    viewGroup.setVisibility(0);
                    requestLayout();
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final boolean shouldApplyBackground(@Nullable String bgColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-735317503")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-735317503", new Object[]{this, bgColor})).booleanValue();
        }
        return !(bgColor == null || w.E(bgColor));
    }
}
