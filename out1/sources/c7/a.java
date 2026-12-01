package c7;

import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f4636a = JsonReader.a.a("k", "x", "y");

    public static AnimatablePathValue a(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (aVar.B() == JsonReader.Token.BEGIN_ARRAY) {
            aVar.f();
            while (aVar.r()) {
                arrayList.add(new z6.h(dVar, q.a(aVar, dVar, d7.i.c(), v.f4680a, aVar.B() == JsonReader.Token.BEGIN_OBJECT)));
            }
            aVar.i();
            r.b(arrayList);
        } else {
            arrayList.add(new e7.a(p.b(aVar, d7.i.c())));
        }
        return new AnimatablePathValue(arrayList);
    }

    public static AnimatableValue b(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        aVar.h();
        AnimatablePathValue animatablePathValueA = null;
        AnimatableFloatValue animatableFloatValueB = null;
        AnimatableFloatValue animatableFloatValueB2 = null;
        boolean z10 = false;
        while (aVar.B() != JsonReader.Token.END_OBJECT) {
            int iE = aVar.E(f4636a);
            if (iE == 0) {
                animatablePathValueA = a(aVar, dVar);
            } else if (iE != 1) {
                if (iE != 2) {
                    aVar.F();
                    aVar.G();
                } else if (aVar.B() == JsonReader.Token.STRING) {
                    aVar.G();
                    z10 = true;
                } else {
                    animatableFloatValueB2 = d.b(aVar, dVar, true);
                }
            } else if (aVar.B() == JsonReader.Token.STRING) {
                aVar.G();
                z10 = true;
            } else {
                animatableFloatValueB = d.b(aVar, dVar, true);
            }
        }
        aVar.k();
        if (z10) {
            dVar.a("Lottie doesn't support expressions.");
        }
        return animatablePathValueA != null ? animatablePathValueA : new AnimatableSplitDimensionPathValue(animatableFloatValueB, animatableFloatValueB2);
    }
}
