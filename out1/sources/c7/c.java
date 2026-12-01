package c7;

import android.graphics.PointF;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f4642a = JsonReader.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f4643b = JsonReader.a.a("k");

    /* JADX WARN: Code duplicated, block: B:72:0x0180  */
    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatableTransform a(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        AnimatableScaleValue animatableScaleValue;
        boolean z10 = aVar.B() == JsonReader.Token.BEGIN_OBJECT;
        if (z10) {
            aVar.h();
        }
        AnimatableFloatValue animatableFloatValue = null;
        AnimatablePathValue animatablePathValueA = null;
        AnimatableValue animatableValueB = null;
        AnimatableScaleValue animatableScaleValue2 = null;
        AnimatableFloatValue animatableFloatValueB = null;
        AnimatableFloatValue animatableFloatValueB2 = null;
        AnimatableIntegerValue animatableIntegerValueC = null;
        AnimatableFloatValue animatableFloatValueB3 = null;
        AnimatableFloatValue animatableFloatValueB4 = null;
        while (aVar.r()) {
            switch (aVar.E(f4642a)) {
                case 0:
                    aVar.h();
                    while (aVar.r()) {
                        if (aVar.E(f4643b) != 0) {
                            aVar.F();
                            aVar.G();
                        } else {
                            animatablePathValueA = a.a(aVar, dVar);
                        }
                    }
                    aVar.k();
                    continue;
                case 1:
                    animatableValueB = a.b(aVar, dVar);
                    continue;
                case 2:
                    animatableScaleValue2 = new AnimatableScaleValue(r.a(aVar, dVar, 1.0f, a0.f4637a));
                    continue;
                case 3:
                    dVar.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    animatableIntegerValueC = d.c(aVar, dVar);
                    continue;
                case 6:
                    animatableFloatValueB3 = d.b(aVar, dVar, false);
                    continue;
                case 7:
                    animatableFloatValueB4 = d.b(aVar, dVar, false);
                    continue;
                case 8:
                    animatableFloatValueB = d.b(aVar, dVar, false);
                    continue;
                case 9:
                    animatableFloatValueB2 = d.b(aVar, dVar, false);
                    continue;
                default:
                    aVar.F();
                    aVar.G();
                    continue;
            }
            AnimatableFloatValue animatableFloatValueB5 = d.b(aVar, dVar, false);
            if (animatableFloatValueB5.getKeyframes().isEmpty()) {
                animatableFloatValueB5.getKeyframes().add(new e7.a(dVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dVar.f6469l)));
            } else if (((e7.a) animatableFloatValueB5.getKeyframes().get(0)).f13047b == 0) {
                animatableFloatValueB5.getKeyframes().set(0, new e7.a(dVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dVar.f6469l)));
            }
            animatableFloatValue = animatableFloatValueB5;
        }
        if (z10) {
            aVar.k();
        }
        AnimatablePathValue animatablePathValue = (animatablePathValueA == null || (animatablePathValueA.isStatic() && animatablePathValueA.getKeyframes().get(0).f13047b.equals(0.0f, 0.0f))) ? null : animatablePathValueA;
        if (animatableValueB == null || (!(animatableValueB instanceof AnimatableSplitDimensionPathValue) && animatableValueB.isStatic() && ((PointF) ((e7.a) animatableValueB.getKeyframes().get(0)).f13047b).equals(0.0f, 0.0f))) {
            animatableValueB = null;
        }
        AnimatableFloatValue animatableFloatValue2 = (animatableFloatValue == null || (animatableFloatValue.isStatic() && ((Float) ((e7.a) animatableFloatValue.getKeyframes().get(0)).f13047b).floatValue() == 0.0f)) ? null : animatableFloatValue;
        if (animatableScaleValue2 == null) {
            animatableScaleValue = null;
        } else {
            if (animatableScaleValue2.isStatic()) {
                e7.d dVar2 = (e7.d) ((e7.a) animatableScaleValue2.getKeyframes().get(0)).f13047b;
                if (dVar2.f13064a == 1.0f && dVar2.f13065b == 1.0f) {
                    animatableScaleValue = null;
                }
            }
            animatableScaleValue = animatableScaleValue2;
        }
        return new AnimatableTransform(animatablePathValue, animatableValueB, animatableScaleValue, animatableFloatValue2, animatableIntegerValueC, animatableFloatValueB3, animatableFloatValueB4, (animatableFloatValueB == null || (animatableFloatValueB.isStatic() && ((Float) ((e7.a) animatableFloatValueB.getKeyframes().get(0)).f13047b).floatValue() == 0.0f)) ? null : animatableFloatValueB, (animatableFloatValueB2 == null || (animatableFloatValueB2.isStatic() && ((Float) ((e7.a) animatableFloatValueB2.getKeyframes().get(0)).f13047b).floatValue() == 0.0f)) ? null : animatableFloatValueB2);
    }
}
