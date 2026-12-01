package com.airbnb.lottie.model.content;

import com.alibaba.fastjson.serializer.b;
import d7.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GradientColor {
    private final int[] colors;
    private final float[] positions;

    public GradientColor(float[] fArr, int[] iArr) {
        this.positions = fArr;
        this.colors = iArr;
    }

    public int[] getColors() {
        return this.colors;
    }

    public float[] getPositions() {
        return this.positions;
    }

    public int getSize() {
        return this.colors.length;
    }

    public void lerp(GradientColor gradientColor, GradientColor gradientColor2, float f12) {
        if (gradientColor.colors.length != gradientColor2.colors.length) {
            StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb2.append(gradientColor.colors.length);
            sb2.append(" vs ");
            throw new IllegalArgumentException(b.c(gradientColor2.colors.length, ")", sb2));
        }
        for (int i12 = 0; i12 < gradientColor.colors.length; i12++) {
            this.positions[i12] = h.d(gradientColor.positions[i12], gradientColor2.positions[i12], f12);
            this.colors[i12] = bu1.b.h(f12, gradientColor.colors[i12], gradientColor2.colors[i12]);
        }
    }
}
