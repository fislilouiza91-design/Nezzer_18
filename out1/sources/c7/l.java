package c7;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements h0<GradientColor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4659a;

    @Override // c7.h0
    public final GradientColor a(JsonReader jsonReader, float f10) throws IOException {
        double d10;
        int i10 = 2;
        ArrayList arrayList = new ArrayList();
        boolean z10 = jsonReader.B() == JsonReader.Token.BEGIN_ARRAY;
        if (z10) {
            jsonReader.f();
        }
        while (jsonReader.r()) {
            arrayList.add(Float.valueOf((float) jsonReader.y()));
        }
        if (z10) {
            jsonReader.i();
        }
        if (this.f4659a == -1) {
            this.f4659a = arrayList.size() / 4;
        }
        int i11 = this.f4659a;
        float[] fArr = new float[i11];
        int[] iArr = new int[i11];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < this.f4659a * 4) {
            int i15 = i12 / 4;
            double dFloatValue = ((Float) arrayList.get(i12)).floatValue();
            int i16 = i12 % 4;
            if (i16 == 0) {
                fArr[i15] = (float) dFloatValue;
            } else if (i16 == 1) {
                i13 = (int) (dFloatValue * 255.0d);
            } else if (i16 == i10) {
                i14 = (int) (dFloatValue * 255.0d);
            } else if (i16 == 3) {
                iArr[i15] = Color.argb(255, i13, i14, (int) (dFloatValue * 255.0d));
            }
            i12++;
            i10 = 2;
        }
        GradientColor gradientColor = new GradientColor(fArr, iArr);
        int i17 = this.f4659a * 4;
        if (arrayList.size() > i17) {
            int size = (arrayList.size() - i17) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i18 = 0;
            while (i17 < arrayList.size()) {
                if (i17 % 2 == 0) {
                    dArr[i18] = ((Float) arrayList.get(i17)).floatValue();
                } else {
                    dArr2[i18] = ((Float) arrayList.get(i17)).floatValue();
                    i18++;
                }
                i17++;
            }
            for (int i19 = 0; i19 < gradientColor.getSize(); i19++) {
                int i20 = gradientColor.getColors()[i19];
                double d11 = gradientColor.getPositions()[i19];
                int i21 = 1;
                while (true) {
                    if (i21 >= size) {
                        d10 = dArr2[size - 1] * 255.0d;
                        break;
                    }
                    int i22 = i21 - 1;
                    double d12 = dArr[i22];
                    double d13 = dArr[i21];
                    if (d13 >= d11) {
                        double d14 = dArr2[i22];
                        double d15 = dArr2[i21];
                        PointF pointF = d7.h.f12837a;
                        d10 = (((d15 - d14) * ((d11 - d12) / (d13 - d12))) + d14) * 255.0d;
                        break;
                    }
                    i21++;
                }
                gradientColor.getColors()[i19] = Color.argb((int) d10, Color.red(i20), Color.green(i20), Color.blue(i20));
            }
        }
        return gradientColor;
    }
}
