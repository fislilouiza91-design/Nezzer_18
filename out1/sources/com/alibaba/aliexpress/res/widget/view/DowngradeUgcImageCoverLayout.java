package com.alibaba.aliexpress.res.widget.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.ExtendedRemoteImageView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/DowngradeUgcImageCoverLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "onFinishInflate", "()V", "coverWidth", "coverHeight", "scaleMode", "setRadio", "(III)V", CodeInputView.EMPTY_TEXT, "url", CodeInputView.EMPTY_TEXT, "enableShow", "loadCover", "(Ljava/lang/String;Z)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Companion", "a", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class DowngradeUgcImageCoverLayout extends FrameLayout {
    public static final int SCALE_MODE_CROP = 2;
    public static final int SCALE_MODE_DEFAULT = 0;
    public static final int SCALE_MODE_FIT = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExtendedRemoteImageView f8100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f8103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DowngradeUgcImageCoverLayout(@NotNull Context context) {
        super(context);
        i.f(context, "ctx");
    }

    public static /* synthetic */ void loadCover$default(DowngradeUgcImageCoverLayout downgradeUgcImageCoverLayout, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        downgradeUgcImageCoverLayout.loadCover(str, z10);
    }

    public static /* synthetic */ void setRadio$default(DowngradeUgcImageCoverLayout downgradeUgcImageCoverLayout, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = 1;
        }
        if ((i13 & 2) != 0) {
            i11 = 1;
        }
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        downgradeUgcImageCoverLayout.setRadio(i10, i11, i12);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f8103d;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i10) {
        if (this.f8103d == null) {
            this.f8103d = new HashMap();
        }
        View view = (View) this.f8103d.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        this.f8103d.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    @JvmOverloads
    public final void loadCover(@Nullable String str) {
        loadCover$default(this, str, false, 2, null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        View.inflate(getContext(), 2131560595, this);
        this.f8100a = (ExtendedRemoteImageView) findViewById(2131365789);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i10;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int i11 = this.f8101b;
        int i12 = (i11 == 0 || (i10 = this.f8102c) == 0) ? size : ((int) (((double) (i10 * size)) * 1.0d)) / i11;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        int childCount = getChildCount() - 1;
        if (childCount >= 0) {
            int i13 = 0;
            while (true) {
                View childAt = getChildAt(i13);
                if (childAt != null && childAt.getVisibility() != 8) {
                    measureChild(childAt, widthMeasureSpec, iMakeMeasureSpec);
                }
                if (i13 == childCount) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        setMeasuredDimension(size, i12);
    }

    public final void setRadio(int coverWidth, int coverHeight, int scaleMode) {
        if (this.f8101b == coverWidth && this.f8102c == coverHeight) {
            return;
        }
        this.f8101b = coverWidth;
        this.f8102c = coverHeight;
        if (scaleMode != 2) {
            ExtendedRemoteImageView extendedRemoteImageView = this.f8100a;
            if (extendedRemoteImageView != null) {
                extendedRemoteImageView.setPainterImageScaleType(PainterScaleType.FIT_CENTER);
            }
        } else {
            ExtendedRemoteImageView extendedRemoteImageView2 = this.f8100a;
            if (extendedRemoteImageView2 != null) {
                extendedRemoteImageView2.setPainterImageScaleType(PainterScaleType.CENTER_CROP);
            }
        }
        ExtendedRemoteImageView extendedRemoteImageView3 = this.f8100a;
        if (extendedRemoteImageView3 != null) {
            extendedRemoteImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        ExtendedRemoteImageView extendedRemoteImageView4 = this.f8100a;
        if (extendedRemoteImageView4 != null) {
            extendedRemoteImageView4.setWH(this.f8101b, this.f8102c);
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DowngradeUgcImageCoverLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "ctx");
    }

    @JvmOverloads
    public final void loadCover(@Nullable String url, boolean enableShow) {
        ExtendedRemoteImageView extendedRemoteImageView = this.f8100a;
        if (extendedRemoteImageView != null) {
            extendedRemoteImageView.setVisibility(0);
        }
        ExtendedRemoteImageView extendedRemoteImageView2 = this.f8100a;
        if (extendedRemoteImageView2 != null) {
            Resources resources = getResources();
            Context context = getContext();
            i.e(context, "context");
            Resources.Theme theme = context.getTheme();
            ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
            extendedRemoteImageView2.load(url, androidx.core.content.res.a.C0015a.a(resources, 2131233850, theme));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DowngradeUgcImageCoverLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "ctx");
    }
}
