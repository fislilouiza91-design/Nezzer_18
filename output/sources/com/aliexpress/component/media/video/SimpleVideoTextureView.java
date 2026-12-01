package com.aliexpress.component.media.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/component/media/video/SimpleVideoTextureView;", "Landroid/view/TextureView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoWidth", "videoHeight", "Lkotlin/l;", "adaptVideoSize", "(II)V", "", "rotation", "setRotation", "(F)V", "widthSpec", "heightSpec", "onMeasure", "component-media_release"}, k = 1, mv = {1, 4, 0})
public final class SimpleVideoTextureView extends TextureView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26335b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVideoTextureView(@NotNull Context context) {
        super(context);
        i.g(context, "context");
    }

    public final void adaptVideoSize(int videoWidth, int videoHeight) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083526390")) {
            iSurgeon.surgeon$dispatch("1083526390", new Object[]{this, Integer.valueOf(videoWidth), Integer.valueOf(videoHeight)});
        } else {
            if (this.f26335b == videoWidth || this.f26334a == videoHeight) {
                return;
            }
            this.f26335b = videoWidth;
            this.f26334a = videoHeight;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthSpec, int heightSpec) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67604059")) {
            iSurgeon.surgeon$dispatch("67604059", new Object[]{this, Integer.valueOf(widthSpec), Integer.valueOf(heightSpec)});
            return;
        }
        float rotation = getRotation();
        if (rotation == 90.0f || rotation == 270.0f) {
            heightSpec = widthSpec;
            widthSpec = heightSpec;
        }
        int defaultSize = View.getDefaultSize(this.f26335b, widthSpec);
        int defaultSize2 = View.getDefaultSize(this.f26334a, heightSpec);
        if (this.f26335b > 0 && this.f26334a > 0) {
            int mode = View.MeasureSpec.getMode(widthSpec);
            int size = View.MeasureSpec.getSize(widthSpec);
            int mode2 = View.MeasureSpec.getMode(heightSpec);
            int size2 = View.MeasureSpec.getSize(heightSpec);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i13 = this.f26335b;
                int i14 = i13 * size2;
                int i15 = this.f26334a;
                if (i14 < size * i15) {
                    defaultSize = (i13 * size2) / i15;
                    defaultSize2 = size2;
                } else {
                    defaultSize2 = i13 * size2 > size * i15 ? (i15 * size) / i13 : size2;
                    defaultSize = size;
                }
            } else if (mode == 1073741824) {
                int i16 = this.f26334a;
                int i17 = this.f26335b;
                int i18 = (size * i16) / i17;
                if (mode2 != Integer.MIN_VALUE || i18 <= size2) {
                    defaultSize = size;
                    defaultSize2 = i18;
                } else {
                    defaultSize = (i17 * size2) / i16;
                    defaultSize2 = size2;
                }
            } else {
                if (mode2 == 1073741824) {
                    int i19 = this.f26335b;
                    int i22 = this.f26334a;
                    int i23 = (size2 * i19) / i22;
                    if (mode != Integer.MIN_VALUE || i23 <= size) {
                        defaultSize2 = size2;
                        defaultSize = i23;
                    } else {
                        defaultSize2 = (i22 * size) / i19;
                    }
                } else {
                    int i24 = this.f26335b;
                    int i25 = this.f26334a;
                    if (mode2 != Integer.MIN_VALUE || i25 <= size2) {
                        i12 = i24;
                        size2 = i25;
                    } else {
                        i12 = (size2 * i24) / i25;
                    }
                    if (mode != Integer.MIN_VALUE || i12 <= size) {
                        defaultSize = i12;
                        defaultSize2 = size2;
                    } else {
                        defaultSize2 = (i25 * size) / i24;
                    }
                }
                defaultSize = size;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public void setRotation(float rotation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1497578150")) {
            iSurgeon.surgeon$dispatch("1497578150", new Object[]{this, Float.valueOf(rotation)});
        } else if (rotation != getRotation()) {
            super.setRotation(rotation);
            requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVideoTextureView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVideoTextureView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.g(context, "context");
    }
}
