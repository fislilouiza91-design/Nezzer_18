package c7;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f4651a = JsonReader.a.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    @Nullable
    public static ContentModel a(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        String strA;
        String strA2;
        ContentModel circleShape;
        ContentModel gradientFill;
        ContentModel shapeGroup;
        String strA3;
        ContentModel contentModelA;
        String strA4;
        boolean zS = false;
        int iZ = 0;
        boolean zS2 = false;
        aVar.h();
        int iZ2 = 2;
        while (true) {
            strA = null;
            contentModelA = null;
            strA4 = null;
            strA3 = null;
            if (!aVar.r()) {
                strA2 = null;
                break;
            }
            int iE = aVar.E(f4651a);
            if (iE == 0) {
                strA2 = aVar.A();
                break;
            }
            if (iE != 1) {
                aVar.F();
                aVar.G();
            } else {
                iZ2 = aVar.z();
            }
        }
        if (strA2 == null) {
            return null;
        }
        switch (strA2) {
            case "el":
                JsonReader.a aVar2 = e.f4646a;
                boolean z10 = iZ2 == 3;
                String strA5 = null;
                AnimatableValue animatableValueB = null;
                AnimatablePointValue animatablePointValueD = null;
                boolean zS3 = false;
                while (aVar.r()) {
                    int iE2 = aVar.E(e.f4646a);
                    if (iE2 == 0) {
                        strA5 = aVar.A();
                    } else if (iE2 == 1) {
                        animatableValueB = a.b(aVar, dVar);
                    } else if (iE2 == 2) {
                        animatablePointValueD = d.d(aVar, dVar);
                    } else if (iE2 == 3) {
                        zS3 = aVar.s();
                    } else if (iE2 != 4) {
                        aVar.F();
                        aVar.G();
                    } else {
                        z10 = aVar.z() == 3;
                    }
                }
                circleShape = new CircleShape(strA5, animatableValueB, animatablePointValueD, z10, zS3);
                contentModelA = circleShape;
                break;
            case "fl":
                JsonReader.a aVar3 = c0.f4644a;
                String strA6 = null;
                AnimatableColorValue animatableColorValueA = null;
                AnimatableIntegerValue animatableIntegerValueC = null;
                int iZ3 = 1;
                boolean zS4 = false;
                boolean zS5 = false;
                while (aVar.r()) {
                    int iE3 = aVar.E(c0.f4644a);
                    if (iE3 == 0) {
                        strA6 = aVar.A();
                    } else if (iE3 == 1) {
                        animatableColorValueA = d.a(aVar, dVar);
                    } else if (iE3 == 2) {
                        animatableIntegerValueC = d.c(aVar, dVar);
                    } else if (iE3 == 3) {
                        zS4 = aVar.s();
                    } else if (iE3 == 4) {
                        iZ3 = aVar.z();
                    } else if (iE3 != 5) {
                        aVar.F();
                        aVar.G();
                    } else {
                        zS5 = aVar.s();
                    }
                }
                circleShape = new ShapeFill(strA6, zS4, iZ3 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, animatableColorValueA, animatableIntegerValueC, zS5);
                contentModelA = circleShape;
                break;
            case "gf":
                JsonReader.a aVar4 = m.f4660a;
                Path.FillType fillType = Path.FillType.WINDING;
                String strA7 = null;
                GradientType gradientType = null;
                AnimatableGradientColorValue animatableGradientColorValue = null;
                AnimatableIntegerValue animatableIntegerValueC2 = null;
                AnimatablePointValue animatablePointValueD2 = null;
                AnimatablePointValue animatablePointValueD3 = null;
                boolean zS6 = false;
                while (aVar.r()) {
                    switch (aVar.E(m.f4660a)) {
                        case 0:
                            strA7 = aVar.A();
                            break;
                        case 1:
                            aVar.h();
                            int iZ4 = -1;
                            while (aVar.r()) {
                                int iE4 = aVar.E(m.f4661b);
                                if (iE4 == 0) {
                                    iZ4 = aVar.z();
                                } else if (iE4 != 1) {
                                    aVar.F();
                                    aVar.G();
                                } else {
                                    l lVar = new l();
                                    lVar.f4659a = iZ4;
                                    animatableGradientColorValue = new AnimatableGradientColorValue(r.a(aVar, dVar, 1.0f, lVar));
                                }
                            }
                            aVar.k();
                            break;
                        case 2:
                            animatableIntegerValueC2 = d.c(aVar, dVar);
                            break;
                        case 3:
                            gradientType = aVar.z() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            animatablePointValueD2 = d.d(aVar, dVar);
                            break;
                        case 5:
                            animatablePointValueD3 = d.d(aVar, dVar);
                            break;
                        case 6:
                            fillType = aVar.z() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zS6 = aVar.s();
                            break;
                        default:
                            aVar.F();
                            aVar.G();
                            break;
                    }
                }
                gradientFill = new GradientFill(strA7, gradientType, fillType, animatableGradientColorValue, animatableIntegerValueC2, animatablePointValueD2, animatablePointValueD3, null, null, zS6);
                contentModelA = gradientFill;
                break;
            case "gr":
                JsonReader.a aVar5 = d0.f4645a;
                ArrayList arrayList = new ArrayList();
                while (aVar.r()) {
                    int iE5 = aVar.E(d0.f4645a);
                    if (iE5 == 0) {
                        strA = aVar.A();
                    } else if (iE5 == 1) {
                        zS = aVar.s();
                    } else if (iE5 != 2) {
                        aVar.G();
                    } else {
                        aVar.f();
                        while (aVar.r()) {
                            ContentModel contentModelA2 = a(aVar, dVar);
                            if (contentModelA2 != null) {
                                arrayList.add(contentModelA2);
                            }
                        }
                        aVar.i();
                    }
                }
                shapeGroup = new ShapeGroup(strA, arrayList, zS);
                contentModelA = shapeGroup;
                break;
            case "gs":
                JsonReader.a aVar6 = n.f4662a;
                ArrayList arrayList2 = new ArrayList();
                String strA8 = null;
                GradientType gradientType2 = null;
                AnimatableGradientColorValue animatableGradientColorValue2 = null;
                AnimatableIntegerValue animatableIntegerValueC3 = null;
                AnimatablePointValue animatablePointValueD4 = null;
                AnimatablePointValue animatablePointValueD5 = null;
                AnimatableFloatValue animatableFloatValueB = null;
                ShapeStroke.LineCapType lineCapType = null;
                ShapeStroke.LineJoinType lineJoinType = null;
                AnimatableFloatValue animatableFloatValue = null;
                float fY = 0.0f;
                boolean zS7 = false;
                while (aVar.r()) {
                    switch (aVar.E(n.f4662a)) {
                        case 0:
                            strA8 = aVar.A();
                            break;
                        case 1:
                            aVar.h();
                            int iZ5 = -1;
                            while (aVar.r()) {
                                int iE6 = aVar.E(n.f4663b);
                                if (iE6 == 0) {
                                    iZ5 = aVar.z();
                                } else if (iE6 != 1) {
                                    aVar.F();
                                    aVar.G();
                                } else {
                                    l lVar2 = new l();
                                    lVar2.f4659a = iZ5;
                                    animatableGradientColorValue2 = new AnimatableGradientColorValue(r.a(aVar, dVar, 1.0f, lVar2));
                                }
                            }
                            aVar.k();
                            break;
                        case 2:
                            animatableIntegerValueC3 = d.c(aVar, dVar);
                            break;
                        case 3:
                            gradientType2 = aVar.z() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            animatablePointValueD4 = d.d(aVar, dVar);
                            break;
                        case 5:
                            animatablePointValueD5 = d.d(aVar, dVar);
                            break;
                        case 6:
                            animatableFloatValueB = d.b(aVar, dVar, true);
                            break;
                        case 7:
                            lineCapType = ShapeStroke.LineCapType.values()[aVar.z() - 1];
                            break;
                        case 8:
                            lineJoinType = ShapeStroke.LineJoinType.values()[aVar.z() - 1];
                            break;
                        case 9:
                            fY = (float) aVar.y();
                            break;
                        case 10:
                            zS7 = aVar.s();
                            break;
                        case 11:
                            aVar.f();
                            while (aVar.r()) {
                                aVar.h();
                                String strA9 = null;
                                AnimatableFloatValue animatableFloatValueB2 = null;
                                while (aVar.r()) {
                                    int iE7 = aVar.E(n.f4664c);
                                    if (iE7 == 0) {
                                        strA9 = aVar.A();
                                    } else if (iE7 != 1) {
                                        aVar.F();
                                        aVar.G();
                                    } else {
                                        animatableFloatValueB2 = d.b(aVar, dVar, true);
                                    }
                                }
                                aVar.k();
                                if (strA9.equals("o")) {
                                    animatableFloatValue = animatableFloatValueB2;
                                } else if (strA9.equals("d") || strA9.equals("g")) {
                                    dVar.f6471n = true;
                                    arrayList2.add(animatableFloatValueB2);
                                }
                            }
                            aVar.i();
                            if (arrayList2.size() == 1) {
                                arrayList2.add(arrayList2.get(0));
                            }
                            break;
                        default:
                            aVar.F();
                            aVar.G();
                            break;
                    }
                }
                gradientFill = new GradientStroke(strA8, gradientType2, animatableGradientColorValue2, animatableIntegerValueC3, animatablePointValueD4, animatablePointValueD5, animatableFloatValueB, lineCapType, lineJoinType, fY, arrayList2, animatableFloatValue, zS7);
                contentModelA = gradientFill;
                break;
            case "mm":
                JsonReader.a aVar7 = u.f4679a;
                MergePaths.MergePathsMode mergePathsModeForId = null;
                while (aVar.r()) {
                    int iE8 = aVar.E(u.f4679a);
                    if (iE8 == 0) {
                        strA3 = aVar.A();
                    } else if (iE8 == 1) {
                        mergePathsModeForId = MergePaths.MergePathsMode.forId(aVar.z());
                    } else if (iE8 != 2) {
                        aVar.F();
                        aVar.G();
                    } else {
                        zS2 = aVar.s();
                    }
                }
                MergePaths mergePaths = new MergePaths(strA3, mergePathsModeForId, zS2);
                dVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                contentModelA = mergePaths;
                break;
            case "rc":
                JsonReader.a aVar8 = y.f4683a;
                String strA10 = null;
                AnimatableValue animatableValueB2 = null;
                AnimatablePointValue animatablePointValueD6 = null;
                AnimatableFloatValue animatableFloatValueB3 = null;
                boolean zS8 = false;
                while (aVar.r()) {
                    int iE9 = aVar.E(y.f4683a);
                    if (iE9 == 0) {
                        strA10 = aVar.A();
                    } else if (iE9 == 1) {
                        animatableValueB2 = a.b(aVar, dVar);
                    } else if (iE9 == 2) {
                        animatablePointValueD6 = d.d(aVar, dVar);
                    } else if (iE9 == 3) {
                        animatableFloatValueB3 = d.b(aVar, dVar, true);
                    } else if (iE9 != 4) {
                        aVar.G();
                    } else {
                        zS8 = aVar.s();
                    }
                }
                circleShape = new RectangleShape(strA10, animatableValueB2, animatablePointValueD6, animatableFloatValueB3, zS8);
                contentModelA = circleShape;
                break;
            case "rp":
                JsonReader.a aVar9 = z.f4684a;
                String strA11 = null;
                AnimatableFloatValue animatableFloatValueB4 = null;
                AnimatableFloatValue animatableFloatValueB5 = null;
                AnimatableTransform animatableTransformA = null;
                boolean zS9 = false;
                while (aVar.r()) {
                    int iE10 = aVar.E(z.f4684a);
                    if (iE10 == 0) {
                        strA11 = aVar.A();
                    } else if (iE10 == 1) {
                        animatableFloatValueB4 = d.b(aVar, dVar, false);
                    } else if (iE10 == 2) {
                        animatableFloatValueB5 = d.b(aVar, dVar, false);
                    } else if (iE10 == 3) {
                        animatableTransformA = c.a(aVar, dVar);
                    } else if (iE10 != 4) {
                        aVar.G();
                    } else {
                        zS9 = aVar.s();
                    }
                }
                circleShape = new Repeater(strA11, animatableFloatValueB4, animatableFloatValueB5, animatableTransformA, zS9);
                contentModelA = circleShape;
                break;
            case "sh":
                JsonReader.a aVar10 = e0.f4647a;
                AnimatableShapeValue animatableShapeValue = null;
                boolean zS10 = false;
                while (aVar.r()) {
                    int iE11 = aVar.E(e0.f4647a);
                    if (iE11 == 0) {
                        strA4 = aVar.A();
                    } else if (iE11 == 1) {
                        iZ = aVar.z();
                    } else if (iE11 == 2) {
                        animatableShapeValue = new AnimatableShapeValue(r.a(aVar, dVar, d7.i.c(), b0.f4640a));
                    } else if (iE11 != 3) {
                        aVar.G();
                    } else {
                        zS10 = aVar.s();
                    }
                }
                shapeGroup = new ShapePath(strA4, iZ, animatableShapeValue, zS10);
                contentModelA = shapeGroup;
                break;
            case "sr":
                JsonReader.a aVar11 = x.f4682a;
                String strA12 = null;
                PolystarShape.Type typeForValue = null;
                AnimatableFloatValue animatableFloatValueB6 = null;
                AnimatableValue animatableValueB3 = null;
                AnimatableFloatValue animatableFloatValueB7 = null;
                AnimatableFloatValue animatableFloatValueB8 = null;
                AnimatableFloatValue animatableFloatValueB9 = null;
                AnimatableFloatValue animatableFloatValueB10 = null;
                AnimatableFloatValue animatableFloatValueB11 = null;
                boolean zS11 = false;
                while (aVar.r()) {
                    switch (aVar.E(x.f4682a)) {
                        case 0:
                            strA12 = aVar.A();
                            break;
                        case 1:
                            typeForValue = PolystarShape.Type.forValue(aVar.z());
                            break;
                        case 2:
                            animatableFloatValueB6 = d.b(aVar, dVar, false);
                            break;
                        case 3:
                            animatableValueB3 = a.b(aVar, dVar);
                            break;
                        case 4:
                            animatableFloatValueB7 = d.b(aVar, dVar, false);
                            break;
                        case 5:
                            animatableFloatValueB9 = d.b(aVar, dVar, true);
                            break;
                        case 6:
                            animatableFloatValueB11 = d.b(aVar, dVar, false);
                            break;
                        case 7:
                            animatableFloatValueB8 = d.b(aVar, dVar, true);
                            break;
                        case 8:
                            animatableFloatValueB10 = d.b(aVar, dVar, false);
                            break;
                        case 9:
                            zS11 = aVar.s();
                            break;
                        default:
                            aVar.F();
                            aVar.G();
                            break;
                    }
                }
                circleShape = new PolystarShape(strA12, typeForValue, animatableFloatValueB6, animatableValueB3, animatableFloatValueB7, animatableFloatValueB8, animatableFloatValueB9, animatableFloatValueB10, animatableFloatValueB11, zS11);
                contentModelA = circleShape;
                break;
            case "st":
                JsonReader.a aVar12 = f0.f4649a;
                ArrayList arrayList3 = new ArrayList();
                String strA13 = null;
                AnimatableFloatValue animatableFloatValue2 = null;
                AnimatableColorValue animatableColorValueA2 = null;
                AnimatableIntegerValue animatableIntegerValueC4 = null;
                AnimatableFloatValue animatableFloatValueB12 = null;
                ShapeStroke.LineCapType lineCapType2 = null;
                ShapeStroke.LineJoinType lineJoinType2 = null;
                float fY2 = 0.0f;
                boolean zS12 = false;
                while (aVar.r()) {
                    switch (aVar.E(f0.f4649a)) {
                        case 0:
                            strA13 = aVar.A();
                            break;
                        case 1:
                            animatableColorValueA2 = d.a(aVar, dVar);
                            break;
                        case 2:
                            animatableFloatValueB12 = d.b(aVar, dVar, true);
                            break;
                        case 3:
                            animatableIntegerValueC4 = d.c(aVar, dVar);
                            break;
                        case 4:
                            lineCapType2 = ShapeStroke.LineCapType.values()[aVar.z() - 1];
                            break;
                        case 5:
                            lineJoinType2 = ShapeStroke.LineJoinType.values()[aVar.z() - 1];
                            break;
                        case 6:
                            fY2 = (float) aVar.y();
                            break;
                        case 7:
                            zS12 = aVar.s();
                            break;
                        case 8:
                            aVar.f();
                            while (aVar.r()) {
                                aVar.h();
                                String strA14 = null;
                                AnimatableFloatValue animatableFloatValueB13 = null;
                                while (aVar.r()) {
                                    int iE12 = aVar.E(f0.f4650b);
                                    if (iE12 == 0) {
                                        strA14 = aVar.A();
                                    } else if (iE12 != 1) {
                                        aVar.F();
                                        aVar.G();
                                    } else {
                                        animatableFloatValueB13 = d.b(aVar, dVar, true);
                                    }
                                }
                                aVar.k();
                                strA14.getClass();
                                switch (strA14) {
                                    case "d":
                                    case "g":
                                        dVar.f6471n = true;
                                        arrayList3.add(animatableFloatValueB13);
                                        break;
                                    case "o":
                                        animatableFloatValue2 = animatableFloatValueB13;
                                        break;
                                }
                            }
                            aVar.i();
                            if (arrayList3.size() == 1) {
                                arrayList3.add(arrayList3.get(0));
                            }
                            break;
                        default:
                            aVar.G();
                            break;
                    }
                }
                gradientFill = new ShapeStroke(strA13, animatableFloatValue2, arrayList3, animatableColorValueA2, animatableIntegerValueC4, animatableFloatValueB12, lineCapType2, lineJoinType2, fY2, zS12);
                contentModelA = gradientFill;
                break;
            case "tm":
                JsonReader.a aVar13 = g0.f4652a;
                String strA15 = null;
                ShapeTrimPath.Type typeForId = null;
                AnimatableFloatValue animatableFloatValueB14 = null;
                AnimatableFloatValue animatableFloatValueB15 = null;
                AnimatableFloatValue animatableFloatValueB16 = null;
                boolean zS13 = false;
                while (aVar.r()) {
                    int iE13 = aVar.E(g0.f4652a);
                    if (iE13 == 0) {
                        animatableFloatValueB14 = d.b(aVar, dVar, false);
                    } else if (iE13 == 1) {
                        animatableFloatValueB15 = d.b(aVar, dVar, false);
                    } else if (iE13 == 2) {
                        animatableFloatValueB16 = d.b(aVar, dVar, false);
                    } else if (iE13 == 3) {
                        strA15 = aVar.A();
                    } else if (iE13 == 4) {
                        typeForId = ShapeTrimPath.Type.forId(aVar.z());
                    } else if (iE13 != 5) {
                        aVar.G();
                    } else {
                        zS13 = aVar.s();
                    }
                }
                circleShape = new ShapeTrimPath(strA15, typeForId, animatableFloatValueB14, animatableFloatValueB15, animatableFloatValueB16, zS13);
                contentModelA = circleShape;
                break;
            case "tr":
                contentModelA = c.a(aVar, dVar);
                break;
            default:
                d7.e.b("Unknown shape type ".concat(strA2));
                break;
        }
        while (aVar.r()) {
            aVar.G();
        }
        aVar.k();
        return contentModelA;
    }
}
