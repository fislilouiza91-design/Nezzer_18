package pd1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import kd1.b;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Paint a;
    public final int b;

    @NotNull
    public final Paint c;

    @NotNull
    public final Rect d;

    public a(@NotNull Context context) {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#666666"));
        paint.setTextSize(com.aliexpress.service.utils.a.a(context, 12.0f) * 1.0f);
        paint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setAntiAlias(true);
        this.a = paint;
        this.b = com.aliexpress.service.utils.a.a(context, 32.0f);
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor("#F2F2F2"));
        paint2.setStyle(Paint.Style.FILL);
        this.c = paint2;
        this.d = new Rect();
    }

    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053171588")) {
            iSurgeon.surgeon$dispatch("-2053171588", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        i.f(rect, "outRect");
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        i.f(recyclerView, "parent");
        i.f(state, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        super.getItemOffsets(rect, view, recyclerView, state);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null && (adapter instanceof b) && ((b) adapter).F(recyclerView.getChildLayoutPosition(view))) {
            rect.set(0, this.b, 0, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00ac  */
    public final void onDraw(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573199412")) {
            iSurgeon.surgeon$dispatch("573199412", new Object[]{this, canvas, recyclerView, state});
            return;
        }
        i.f(canvas, "c");
        i.f(recyclerView, "parent");
        i.f(state, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        super.onDraw(canvas, recyclerView, state);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null || !(adapter instanceof b)) {
            return;
        }
        float paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            float top = childAt.getTop();
            int childLayoutPosition = recyclerView.getChildLayoutPosition(childAt);
            b bVar = (b) adapter;
            if (bVar.F(childLayoutPosition)) {
                int top2 = childAt.getTop();
                int i2 = this.b;
                if ((top2 - i2) - recyclerView.getPaddingTop() >= 0) {
                    canvas.drawRect(paddingLeft, top - i2, width, top, this.c);
                    String strE = bVar.E(childLayoutPosition);
                    Paint paint = this.a;
                    int length = strE.length();
                    Rect rect = this.d;
                    paint.getTextBounds(strE, 0, length, rect);
                    canvas.drawText(strE, paddingLeft, (top - (i2 / 2)) + (rect.height() / 2), paint);
                }
            }
        }
    }

    public final void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        int iFindFirstVisibleItemPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526182232")) {
            iSurgeon.surgeon$dispatch("-526182232", new Object[]{this, canvas, recyclerView, state});
            return;
        }
        i.f(canvas, "c");
        i.f(recyclerView, "parent");
        i.f(state, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        super.onDrawOver(canvas, recyclerView, state);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null && (adapter instanceof b)) {
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager) || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition((iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()))) == null || (view = viewHolderFindViewHolderForAdapterPosition.itemView) == null) {
                return;
            }
            float paddingLeft = recyclerView.getPaddingLeft();
            float width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            float paddingTop = recyclerView.getPaddingTop();
            b bVar = (b) adapter;
            boolean zF = bVar.F(1 + iFindFirstVisibleItemPosition);
            Paint paint = this.c;
            Rect rect = this.d;
            Paint paint2 = this.a;
            int i = this.b;
            if (!zF) {
                canvas.drawRect(paddingLeft, paddingTop, width, i + paddingTop, paint);
                String strE = bVar.E(iFindFirstVisibleItemPosition);
                paint2.getTextBounds(strE, 0, strE.length(), rect);
                canvas.drawText(strE, paddingLeft, paddingTop + (i / 2) + (rect.height() / 2), paint2);
                return;
            }
            float fMin = paddingTop + Math.min(i, view.getBottom() - recyclerView.getPaddingTop());
            canvas.drawRect(paddingLeft, paddingTop, width, fMin, paint);
            String strE2 = bVar.E(iFindFirstVisibleItemPosition);
            paint2.getTextBounds(strE2, 0, strE2.length(), rect);
            canvas.clipRect(paddingLeft, paddingTop, width, fMin);
            canvas.drawText(strE2, paddingLeft, (fMin - (i / 2)) + (rect.height() / 2), paint2);
        }
    }
}
