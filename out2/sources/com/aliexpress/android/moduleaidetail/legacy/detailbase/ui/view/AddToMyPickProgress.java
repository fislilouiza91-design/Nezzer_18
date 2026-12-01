package com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.aliexpress.painter.util.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPickPoint;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPicksInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/AddToMyPickProgress;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPicksInfo;", "picksInfo", InitSecurityBridge.BLANK_STRING, "needRtl", "Lkotlin/l;", "updateData", "(Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPicksInfo;Z)V", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddToMyPickProgress extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_POINT = "point";

    @NotNull
    public static final String TYPE_SEGMENT = "segment";
    public SegmentedView a;
    public ProgressBarSegmentedView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToMyPickProgress(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        a();
    }

    public static /* synthetic */ void updateData$default(AddToMyPickProgress addToMyPickProgress, AddToMyPicksInfo addToMyPicksInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        addToMyPickProgress.updateData(addToMyPicksInfo, z);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405520758")) {
            iSurgeon.surgeon$dispatch("-1405520758", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131558690, this);
        View viewFindViewById = findViewById(2131365368);
        i.e(viewFindViewById, "findViewById(R.id.pb_segment)");
        this.a = (SegmentedView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131364792);
        i.e(viewFindViewById2, "findViewById(R.id.ll_progress)");
        this.b = (ProgressBarSegmentedView) viewFindViewById2;
    }

    public final void updateData(@Nullable AddToMyPicksInfo picksInfo, boolean needRtl) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-670831406")) {
            iSurgeon.surgeon$dispatch("-670831406", new Object[]{this, picksInfo, Boolean.valueOf(needRtl)});
            return;
        }
        if (picksInfo == null) {
            SegmentedView segmentedView = this.a;
            if (segmentedView == null) {
                i.o("pb_segment");
                throw null;
            }
            segmentedView.setVisibility(8);
            ProgressBarSegmentedView progressBarSegmentedView = this.b;
            if (progressBarSegmentedView != null) {
                progressBarSegmentedView.setVisibility(8);
                return;
            } else {
                i.o("ll_progress");
                throw null;
            }
        }
        if (!TYPE_SEGMENT.equals(picksInfo.type)) {
            SegmentedView segmentedView2 = this.a;
            if (segmentedView2 == null) {
                i.o("pb_segment");
                throw null;
            }
            segmentedView2.setVisibility(8);
            ProgressBarSegmentedView progressBarSegmentedView2 = this.b;
            if (progressBarSegmentedView2 == null) {
                i.o("ll_progress");
                throw null;
            }
            progressBarSegmentedView2.setVisibility(0);
            ProgressBarSegmentedView progressBarSegmentedView3 = this.b;
            if (progressBarSegmentedView3 != null) {
                progressBarSegmentedView3.updateData(picksInfo, c.a(getContext(), 4.0f));
                return;
            } else {
                i.o("ll_progress");
                throw null;
            }
        }
        SegmentedView segmentedView3 = this.a;
        if (segmentedView3 == null) {
            i.o("pb_segment");
            throw null;
        }
        segmentedView3.setVisibility(0);
        ProgressBarSegmentedView progressBarSegmentedView4 = this.b;
        if (progressBarSegmentedView4 == null) {
            i.o("ll_progress");
            throw null;
        }
        progressBarSegmentedView4.setVisibility(8);
        List<AddToMyPickPoint> list = picksInfo.points;
        if (list == null || list.isEmpty()) {
            SegmentedView segmentedView4 = this.a;
            if (segmentedView4 == null) {
                i.o("pb_segment");
                throw null;
            }
            segmentedView4.setVisibility(8);
        } else {
            SegmentedView segmentedView5 = this.a;
            if (segmentedView5 == null) {
                i.o("pb_segment");
                throw null;
            }
            segmentedView5.setVisibility(0);
            SegmentedView segmentedView6 = this.a;
            if (segmentedView6 == null) {
                i.o("pb_segment");
                throw null;
            }
            segmentedView6.updateData(picksInfo, c.a(getContext(), 2.0f), c.a(getContext(), 5.0f), needRtl);
        }
        setPadding(0, 0, 0, c.a(getContext(), 6.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToMyPickProgress(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToMyPickProgress(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToMyPickProgress(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        i.f(context, "context");
        a();
    }
}
