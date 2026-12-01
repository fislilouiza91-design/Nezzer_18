package com.aliexpress.android.aehome.modules.topBar.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.message.service.widgets.MsgRemindView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u00020\u0001:\u0001'B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010%\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/aliexpress/android/aehome/modules/topBar/ui/MessageEntryView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/app/Activity;", "activity", "Lkotlin/l;", "attachMsgRemindView", "(Landroid/app/Activity;)V", "Landroid/view/View;", "createMsgRemindView$ae_home_harness_release", "(Landroid/app/Activity;)Landroid/view/View;", "createMsgRemindView", "Llw/c;", "state", "render", "(Llw/c;)V", "Lvv/e;", "theme", "applyTheme", "(Lvv/e;)V", "currentMsgRemindView$ae_home_harness_release", "()Landroid/view/View;", "currentMsgRemindView", "Lkotlin/Function0;", "b", "Lkv1/a;", "getOnMessageClick", "()Lkv1/a;", "setOnMessageClick", "(Lkv1/a;)V", "onMessageClick", "Companion", "a", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageEntryView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DARK_TINT_COLOR = -1;
    public static final int LIGHT_TINT_COLOR = -15066598;
    public static final int VIEW_SIZE_DP = 40;

    @Nullable
    public View a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public kv1.a<l> onMessageClick;

    @NotNull
    public final PorterDuffColorFilter c;

    @NotNull
    public final PorterDuffColorFilter d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MessageEntryView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public final void a(PorterDuffColorFilter porterDuffColorFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594735120")) {
            iSurgeon.surgeon$dispatch("-594735120", new Object[]{this, porterDuffColorFilter});
            return;
        }
        MsgRemindView msgRemindView = this.a;
        if (msgRemindView == null) {
            return;
        }
        try {
            if (msgRemindView instanceof MsgRemindView) {
                msgRemindView.setMsgIconColorFilter(porterDuffColorFilter);
            }
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[MessageEntryView] setMsgIconColorFilter threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
        }
    }

    public final void applyTheme(@NotNull vv.e theme) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391002240")) {
            iSurgeon.surgeon$dispatch("-1391002240", new Object[]{this, theme});
        } else {
            i.f(theme, "theme");
            a(theme.d() ? this.d : this.c);
        }
    }

    public final void attachMsgRemindView(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477548048")) {
            iSurgeon.surgeon$dispatch("1477548048", new Object[]{this, activity});
            return;
        }
        if (this.a != null) {
            return;
        }
        if (activity == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New: [MessageEntryView] attach skipped: null activity");
                return;
            }
            return;
        }
        MsgRemindView msgRemindViewCreateMsgRemindView$ae_home_harness_release = createMsgRemindView$ae_home_harness_release(activity);
        if (msgRemindViewCreateMsgRemindView$ae_home_harness_release == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New: [MessageEntryView] buildLocalizeMsgView returned null");
                return;
            }
            return;
        }
        ViewParent parent = msgRemindViewCreateMsgRemindView$ae_home_harness_release.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(msgRemindViewCreateMsgRemindView$ae_home_harness_release);
        }
        this.a = msgRemindViewCreateMsgRemindView$ae_home_harness_release;
        addView((View) msgRemindViewCreateMsgRemindView$ae_home_harness_release, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -1));
        a(this.c);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1339362112")) {
            iSurgeon2.surgeon$dispatch("1339362112", new Object[]{this, msgRemindViewCreateMsgRemindView$ae_home_harness_release});
        } else if (msgRemindViewCreateMsgRemindView$ae_home_harness_release instanceof MsgRemindView) {
            msgRemindViewCreateMsgRemindView$ae_home_harness_release.setOnClickPreHandler(new e(this));
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1283978852") ? ((Integer) iSurgeon.surgeon$dispatch("-1283978852", new Object[]{this, 40})).intValue() : (int) ((40 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Nullable
    public final View createMsgRemindView$ae_home_harness_release(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122793926")) {
            return (View) iSurgeon.surgeon$dispatch("-1122793926", new Object[]{this, activity});
        }
        i.f(activity, "activity");
        try {
            IHomeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
            if (serviceInstance != null) {
                return serviceInstance.buildLocalizeMsgView(activity);
            }
            return null;
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[MessageEntryView] createMsgRemindView threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            return null;
        }
    }

    @Nullable
    public final View currentMsgRemindView$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2046555047") ? (View) iSurgeon.surgeon$dispatch("2046555047", new Object[]{this}) : this.a;
    }

    @Nullable
    public final kv1.a<l> getOnMessageClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-834421681") ? (kv1.a) iSurgeon.surgeon$dispatch("-834421681", new Object[]{this}) : this.onMessageClick;
    }

    public final void render(@NotNull lw.c state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282538789")) {
            iSurgeon.surgeon$dispatch("-1282538789", new Object[]{this, state});
            return;
        }
        i.f(state, "state");
        setVisibility(state.b() ? 0 : 8);
        Integer numA = state.a();
        if (numA != null) {
            a(new PorterDuffColorFilter(numA.intValue(), PorterDuff.Mode.SRC_ATOP));
        }
    }

    public final void setOnMessageClick(@Nullable kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-708560375")) {
            iSurgeon.surgeon$dispatch("-708560375", new Object[]{this, aVar});
        } else {
            this.onMessageClick = aVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MessageEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ MessageEntryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MessageEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        this.c = new PorterDuffColorFilter(LIGHT_TINT_COLOR, mode);
        this.d = new PorterDuffColorFilter(-1, mode);
        setId(2131366650);
        setLayoutParams(new FrameLayout.LayoutParams(b(), b()));
        setClipChildren(false);
        setClipToPadding(false);
        setVisibility(0);
    }
}
