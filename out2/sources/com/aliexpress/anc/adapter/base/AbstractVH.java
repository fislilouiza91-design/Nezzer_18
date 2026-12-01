package com.aliexpress.anc.adapter.base;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0014\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\fH&¢\u0006\u0004\b\u001c\u0010\u0015J\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\fH&¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\u000f\u0010 \u001a\u00020\fH'¢\u0006\u0004\b \u0010\u0015J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u00020\fH'¢\u0006\u0004\b\"\u0010\u0015J\u000f\u0010\u0010\u001a\u00020\bH&¢\u0006\u0004\b\u0010\u0010#R\u001b\u0010\u0007\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/aliexpress/anc/adapter/base/AbstractVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/graphics/Rect;", "visibleRect", InitSecurityBridge.BLANK_STRING, "isRealExposure", "(Landroid/graphics/Rect;)Z", "isAttach", "Lkotlin/l;", "onAttachedStateChange", "(Z)V", "show", "isExposureAlways", "ignoreRect", "exposure", "(ZLandroid/graphics/Rect;ZZ)V", "resetExposureState", "()V", InitSecurityBridge.BLANK_STRING, "exposureRatio", "()F", "visibleChanged", "onVisibleChanged", "viewWillAppear", "onViewWillAppear", "viewWillDisappear", "onViewWillDisappear", "ctxDestroyInternal", "onCtxDestroy", "ctxStopInternal", "onCtxStop", "()Z", "visibleRect$delegate", "Lkotlin/e;", "getVisibleRect", "()Landroid/graphics/Rect;", "isShow", "Z", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AbstractVH extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean isShow;

    /* JADX INFO: renamed from: visibleRect$delegate, reason: from kotlin metadata */
    @NotNull
    private final e visibleRect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractVH(@NotNull View view) {
        super(view);
        i.f(view, "itemView");
        this.visibleRect = f.b(new a<Rect>() { // from class: com.aliexpress.anc.adapter.base.AbstractVH$visibleRect$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Rect m65invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1983887690") ? (Rect) iSurgeon.surgeon$dispatch("1983887690", new Object[]{this}) : new Rect();
            }
        });
    }

    public static /* synthetic */ void exposure$default(AbstractVH abstractVH, boolean z, Rect rect, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposure");
        }
        if ((i & 2) != 0) {
            rect = null;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        abstractVH.exposure(z, rect, z2, z3);
    }

    private final boolean isRealExposure(Rect visibleRect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1419819763")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1419819763", new Object[]{this, visibleRect})).booleanValue();
        }
        return exposureRatio() == CommonSearchBar.STYLE_ALPHA_TRANSPARENT || ((float) (visibleRect.height() / ((RecyclerView.ViewHolder) this).itemView.getHeight())) >= exposureRatio();
    }

    public void ctxDestroyInternal() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188270039")) {
            iSurgeon.surgeon$dispatch("-188270039", new Object[]{this});
        } else {
            onCtxDestroy();
        }
    }

    public void ctxStopInternal() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377875755")) {
            iSurgeon.surgeon$dispatch("1377875755", new Object[]{this});
        } else {
            onCtxStop();
        }
    }

    public final void exposure(boolean show, @Nullable Rect visibleRect, boolean isExposureAlways, boolean ignoreRect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470199927")) {
            iSurgeon.surgeon$dispatch("470199927", new Object[]{this, Boolean.valueOf(show), visibleRect, Boolean.valueOf(isExposureAlways), Boolean.valueOf(ignoreRect)});
            return;
        }
        if (isExposureAlways) {
            if (!show) {
                visibleChanged(false);
                this.isShow = false;
                return;
            } else {
                if (visibleRect == null || visibleRect.isEmpty()) {
                    return;
                }
                visibleChanged(true);
                this.isShow = true;
                return;
            }
        }
        if (this.isShow != show) {
            if (!show) {
                visibleChanged(false);
                this.isShow = false;
            } else if (ignoreRect) {
                visibleChanged(true);
                this.isShow = true;
            } else {
                if (visibleRect == null || visibleRect.isEmpty() || !isRealExposure(visibleRect)) {
                    return;
                }
                visibleChanged(true);
                this.isShow = true;
            }
        }
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float exposureRatio() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-623700291") ? ((Float) iSurgeon.surgeon$dispatch("-623700291", new Object[]{this})).floatValue() : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
    }

    @NotNull
    public final Rect getVisibleRect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "774480418") ? (Rect) iSurgeon.surgeon$dispatch("774480418", new Object[]{this}) : (Rect) this.visibleRect.getValue();
    }

    public abstract boolean isExposureAlways();

    public void onAttachedStateChange(boolean isAttach) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-472638367")) {
            iSurgeon.surgeon$dispatch("-472638367", new Object[]{this, Boolean.valueOf(isAttach)});
        }
    }

    @Deprecated(message = "Use @OnLifeCycleEvent.XXX to perceive lifecycle")
    public abstract void onCtxDestroy();

    @Deprecated(message = "Use @OnLifeCycleEvent.XXX to perceive lifecycle")
    public abstract void onCtxStop();

    public abstract void onViewWillAppear();

    public abstract void onViewWillDisappear();

    public abstract void onVisibleChanged(boolean show);

    public final void resetExposureState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666534082")) {
            iSurgeon.surgeon$dispatch("-666534082", new Object[]{this});
        } else {
            this.isShow = false;
        }
    }

    public void viewWillAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161484339")) {
            iSurgeon.surgeon$dispatch("-161484339", new Object[]{this});
        } else {
            onViewWillAppear();
        }
    }

    public void viewWillDisappear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888909883")) {
            iSurgeon.surgeon$dispatch("-1888909883", new Object[]{this});
        } else {
            onViewWillDisappear();
        }
    }

    public void visibleChanged(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629943043")) {
            iSurgeon.surgeon$dispatch("-629943043", new Object[]{this, Boolean.valueOf(show)});
        } else {
            onVisibleChanged(show);
        }
    }
}
