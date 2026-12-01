package com.alibaba.aliexpress.res.widget.rounded;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/rounded/RoundedConstrainLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", CodeInputView.EMPTY_TEXT, "changed", Constants.Event.PARAM_DIRECTION_LEFT, "top", Constants.Event.PARAM_DIRECTION_RIGHT, "bottom", "onLayout", "(ZIIII)V", CodeInputView.EMPTY_TEXT, "width", "setStrokeWidth", "(F)V", Constants.DefType.DEF_TYPE_COLOR, "setBackgroundColor", "(I)V", "setStrokeColor", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class RoundedConstrainLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f8048m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public HashMap f8049n;

    public RoundedConstrainLayout(@Nullable Context context) {
        super(context);
        this.f8048m = new a(context, this, null);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f8049n;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i10) {
        if (this.f8049n == null) {
            this.f8049n = new HashMap();
        }
        View view = (View) this.f8049n.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        this.f8049n.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        a aVar = this.f8048m;
        if (aVar.f8069r) {
            aVar.c(getHeight() / 2.0f);
        } else {
            aVar.b();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (!this.f8048m.f8070s || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.f8048m.a(color);
    }

    public final void setStrokeColor(int color) {
        a aVar = this.f8048m;
        aVar.f8066o = color;
        aVar.b();
    }

    public final void setStrokeWidth(float width) {
        a aVar = this.f8048m;
        aVar.f8065n = (int) ((width * aVar.f8053b.getResources().getDisplayMetrics().density) + 0.5f);
        aVar.b();
    }

    public RoundedConstrainLayout(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8048m = new a(context, this, attributeSet);
    }

    public RoundedConstrainLayout(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8048m = new a(context, this, attributeSet);
    }
}
