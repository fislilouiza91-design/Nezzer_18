package com.aliexpress.component.ahe.view.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.w;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.IShopCartService;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/component/ahe/view/widgets/ProgressContainer;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/w;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "scene", "hostPage", "style", "Lkotlin/l;", "init", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "refreshView", "()V", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ProgressContainer extends FrameLayout implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;

    @Nullable
    public String b;

    @Nullable
    public String c;

    public static final class b implements IShopCartService.IAddonViewListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onAddView(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "553449837")) {
                iSurgeon.surgeon$dispatch("553449837", new Object[]{this, view});
            } else if (view != null) {
                ProgressContainer progressContainer = ProgressContainer.this;
                progressContainer.removeAllViews();
                progressContainer.addView(view);
            }
        }

        public final void onRemoveView(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-696434756")) {
                iSurgeon.surgeon$dispatch("-696434756", new Object[]{this, view});
            } else if (view != null) {
                ProgressContainer.this.removeView(view);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressContainer(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(ProgressContainer progressContainer, LinkedHashMap linkedHashMap) {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3122822")) {
            iSurgeon.surgeon$dispatch("-3122822", new Object[]{progressContainer, linkedHashMap});
            return;
        }
        if (progressContainer.getContext() instanceof i4.e) {
            i4.e context2 = progressContainer.getContext();
            if (context2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.asyncrender.ViewContext");
            }
            context = context2.a();
        } else {
            context = progressContainer.getContext();
        }
        com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class).setAddonProgress(context, linkedHashMap, new g(progressContainer));
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605743037")) {
            iSurgeon.surgeon$dispatch("-1605743037", new Object[]{this});
        }
    }

    public final void init(@NotNull String scene, @NotNull String hostPage, @NotNull String style) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612186250")) {
            iSurgeon.surgeon$dispatch("-612186250", new Object[]{this, scene, hostPage, style});
            return;
        }
        kotlin.jvm.internal.i.f(scene, "scene");
        kotlin.jvm.internal.i.f(hostPage, "hostPage");
        kotlin.jvm.internal.i.f(style, "style");
        this.a = scene;
        this.b = hostPage;
        this.c = style;
        refreshView();
    }

    public final void refreshView() {
        boolean zBooleanValue;
        boolean zBooleanValue2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781488322")) {
            iSurgeon.surgeon$dispatch("781488322", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("scene", this.a);
        linkedHashMap.put("hostPage", this.b);
        linkedHashMap.put("style", this.c);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1441554542")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1441554542", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = kotlin.jvm.internal.i.a(this.b, "myAE") && ar1.e.c;
        }
        if (!zBooleanValue) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "261278134")) {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("261278134", new Object[]{this})).booleanValue();
            } else if (!kotlin.jvm.internal.i.a(this.b, OrderSearchActivity.CLICK_CONTROL_SPM) || !ub0.c.a) {
                zBooleanValue2 = false;
            }
            if (!zBooleanValue2) {
                com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class).setAddonProgress(getContext(), linkedHashMap, new b());
                return;
            }
        }
        post(new f(this, linkedHashMap, 0));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ ProgressContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressContainer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
    }
}
