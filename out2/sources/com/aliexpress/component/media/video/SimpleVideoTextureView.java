package com.aliexpress.component.media.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/component/media/video/SimpleVideoTextureView;", "Landroid/view/TextureView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoWidth", "videoHeight", "Lkotlin/l;", "adaptVideoSize", "(II)V", InitSecurityBridge.BLANK_STRING, "rotation", "setRotation", "(F)V", "widthSpec", "heightSpec", "onMeasure", "component-media_release"}, k = 1, mv = {1, 4, 0})
public final class SimpleVideoTextureView extends TextureView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;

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
            if (this.b == videoWidth || this.a == videoHeight) {
                return;
            }
            this.b = videoWidth;
            this.a = videoHeight;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthSpec, int heightSpec) {
        int i;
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
        int defaultSize = View.getDefaultSize(this.b, widthSpec);
        int defaultSize2 = View.getDefaultSize(this.a, heightSpec);
        if (this.b > 0 && this.a > 0) {
            int mode = View.MeasureSpec.getMode(widthSpec);
            int size = View.MeasureSpec.getSize(widthSpec);
            int mode2 = View.MeasureSpec.getMode(heightSpec);
            int size2 = View.MeasureSpec.getSize(heightSpec);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i2 = this.b;
                int i3 = i2 * size2;
                int i4 = this.a;
                if (i3 < size * i4) {
                    defaultSize = (i2 * size2) / i4;
                    defaultSize2 = size2;
                } else {
                    defaultSize2 = i2 * size2 > size * i4 ? (i4 * size) / i2 : size2;
                    defaultSize = size;
                }
            } else if (mode == 1073741824) {
                int i5 = this.a;
                int i6 = this.b;
                int i7 = (size * i5) / i6;
                if (mode2 != Integer.MIN_VALUE || i7 <= size2) {
                    defaultSize = size;
                    defaultSize2 = i7;
                } else {
                    defaultSize = (i6 * size2) / i5;
                    defaultSize2 = size2;
                }
            } else {
                if (mode2 == 1073741824) {
                    int i8 = this.b;
                    int i9 = this.a;
                    int i11 = (size2 * i8) / i9;
                    if (mode != Integer.MIN_VALUE || i11 <= size) {
                        defaultSize2 = size2;
                        defaultSize = i11;
                    } else {
                        defaultSize2 = (i9 * size) / i8;
                    }
                } else {
                    int i12 = this.b;
                    int i13 = this.a;
                    if (mode2 != Integer.MIN_VALUE || i13 <= size2) {
                        i = i12;
                        size2 = i13;
                    } else {
                        i = (size2 * i12) / i13;
                    }
                    if (mode != Integer.MIN_VALUE || i <= size) {
                        defaultSize = i;
                        defaultSize2 = size2;
                    } else {
                        defaultSize2 = (i13 * size) / i12;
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
    public SimpleVideoTextureView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.g(context, "context");
    }
}
