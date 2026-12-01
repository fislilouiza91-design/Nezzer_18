package c7;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 implements h0<ShapeData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f4640a = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f4641b = JsonReader.a.a("c", "v", "i", "o");

    @Override // c7.h0
    public final ShapeData a(JsonReader jsonReader, float f10) throws IOException {
        if (jsonReader.B() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.f();
        }
        jsonReader.h();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zS = false;
        while (jsonReader.r()) {
            int iE = jsonReader.E(f4641b);
            if (iE == 0) {
                zS = jsonReader.s();
            } else if (iE == 1) {
                arrayListC = p.c(jsonReader, f10);
            } else if (iE == 2) {
                arrayListC2 = p.c(jsonReader, f10);
            } else if (iE != 3) {
                jsonReader.F();
                jsonReader.G();
            } else {
                arrayListC3 = p.c(jsonReader, f10);
            }
        }
        jsonReader.k();
        if (jsonReader.B() == JsonReader.Token.END_ARRAY) {
            jsonReader.i();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) arrayListC.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new CubicCurveData(d7.h.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), d7.h.a(pointF2, (PointF) arrayListC2.get(i10)), pointF2));
        }
        if (zS) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i12 = size - 1;
            arrayList.add(new CubicCurveData(d7.h.a((PointF) arrayListC.get(i12), (PointF) arrayListC3.get(i12)), d7.h.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new ShapeData(pointF, zS, arrayList);
    }
}
