package c7;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements h0<GradientColor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6530a;

    @Override // c7.h0
    public final GradientColor a(JsonReader jsonReader, float f12) throws IOException {
        double d12;
        int i12 = 2;
        ArrayList arrayList = new ArrayList();
        boolean z12 = jsonReader.B() == JsonReader.Token.BEGIN_ARRAY;
        if (z12) {
            jsonReader.f();
        }
        while (jsonReader.r()) {
            arrayList.add(Float.valueOf((float) jsonReader.y()));
        }
        if (z12) {
            jsonReader.i();
        }
        if (this.f6530a == -1) {
            this.f6530a = arrayList.size() / 4;
        }
        int i13 = this.f6530a;
        float[] fArr = new float[i13];
        int[] iArr = new int[i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < this.f6530a * 4) {
            int i17 = i14 / 4;
            double dFloatValue = ((Float) arrayList.get(i14)).floatValue();
            int i18 = i14 % 4;
            if (i18 == 0) {
                fArr[i17] = (float) dFloatValue;
            } else if (i18 == 1) {
                i15 = (int) (dFloatValue * 255.0d);
            } else if (i18 == i12) {
                i16 = (int) (dFloatValue * 255.0d);
            } else if (i18 == 3) {
                iArr[i17] = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, i15, i16, (int) (dFloatValue * 255.0d));
            }
            i14++;
            i12 = 2;
        }
        GradientColor gradientColor = new GradientColor(fArr, iArr);
        int i19 = this.f6530a * 4;
        if (arrayList.size() > i19) {
            int size = (arrayList.size() - i19) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i22 = 0;
            while (i19 < arrayList.size()) {
                if (i19 % 2 == 0) {
                    dArr[i22] = ((Float) arrayList.get(i19)).floatValue();
                } else {
                    dArr2[i22] = ((Float) arrayList.get(i19)).floatValue();
                    i22++;
                }
                i19++;
            }
            for (int i23 = 0; i23 < gradientColor.getSize(); i23++) {
                int i24 = gradientColor.getColors()[i23];
                double d13 = gradientColor.getPositions()[i23];
                int i25 = 1;
                while (true) {
                    if (i25 >= size) {
                        d12 = dArr2[size - 1] * 255.0d;
                        break;
                    }
                    int i26 = i25 - 1;
                    double d14 = dArr[i26];
                    double d15 = dArr[i25];
                    if (d15 >= d13) {
                        double d16 = dArr2[i26];
                        double d17 = dArr2[i25];
                        PointF pointF = d7.h.f50967a;
                        d12 = (((d17 - d16) * ((d13 - d14) / (d15 - d14))) + d16) * 255.0d;
                        break;
                    }
                    i25++;
                }
                gradientColor.getColors()[i23] = Color.argb((int) d12, Color.red(i24), Color.green(i24), Color.blue(i24));
            }
        }
        return gradientColor;
    }
}
