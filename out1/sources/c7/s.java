package c7;

import android.graphics.Color;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.alibaba.fastjson.parser.JSONToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f4672a = JsonReader.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", SearchPageParams.KEY_ST, AHESnapshotModel.KEY_W, AHESnapshotModel.KEY_H, "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f4673b = JsonReader.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f4674c = JsonReader.a.a("nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0253  */
    /* JADX WARN: Code duplicated, block: B:112:0x026c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static Layer a(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        String str;
        Mask.MaskMode maskMode;
        int i10 = 2;
        boolean z10 = true;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        aVar.h();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        String strA = "UNSET";
        long jZ = 0;
        boolean z11 = false;
        long jZ2 = -1;
        Layer.MatteType matteType2 = matteType;
        float fY = 0.0f;
        String strA2 = null;
        String strA3 = null;
        int iC = 0;
        float fY2 = 1.0f;
        float fY3 = 0.0f;
        Layer.LayerType layerType = null;
        int iC2 = 0;
        int iC3 = 0;
        int color = 0;
        int iC4 = 0;
        float fY4 = 0.0f;
        boolean zS = false;
        AnimatableTransform animatableTransformA = null;
        AnimatableTextFrame animatableTextFrame = null;
        AnimatableTextProperties animatableTextProperties = null;
        AnimatableFloatValue animatableFloatValueB = null;
        while (aVar.r()) {
            switch (aVar.E(f4672a)) {
                case 0:
                    str = strA3;
                    strA = aVar.A();
                    break;
                case 1:
                    str = strA3;
                    jZ = aVar.z();
                    break;
                case 2:
                    str = strA3;
                    strA2 = aVar.A();
                    break;
                case 3:
                    str = strA3;
                    int iZ = aVar.z();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iZ < layerType.ordinal()) {
                        layerType = Layer.LayerType.values()[iZ];
                    }
                    break;
                case 4:
                    str = strA3;
                    jZ2 = aVar.z();
                    break;
                case 5:
                    str = strA3;
                    iC2 = (int) (d7.i.c() * aVar.z());
                    break;
                case 6:
                    str = strA3;
                    iC3 = (int) (d7.i.c() * aVar.z());
                    break;
                case 7:
                    str = strA3;
                    color = Color.parseColor(aVar.A());
                    break;
                case 8:
                    str = strA3;
                    animatableTransformA = c.a(aVar, dVar);
                    break;
                case 9:
                    str = strA3;
                    Layer.MatteType matteType3 = Layer.MatteType.values()[aVar.z()];
                    dVar.f6472o++;
                    matteType2 = matteType3;
                    break;
                case 10:
                    str = strA3;
                    Mask.MaskMode maskMode2 = null;
                    aVar.f();
                    while (aVar.r()) {
                        aVar.h();
                        Mask.MaskMode maskMode3 = maskMode2;
                        Mask.MaskMode maskMode4 = maskMode3;
                        AnimatableIntegerValue animatableIntegerValueC = maskMode4;
                        boolean zS2 = false;
                        AnimatableShapeValue animatableShapeValue = maskMode4;
                        while (aVar.r()) {
                            String strL0 = aVar.l0();
                            strL0.getClass();
                            switch (strL0) {
                                case "o":
                                    animatableIntegerValueC = d.c(aVar, dVar);
                                    break;
                                case "pt":
                                    animatableShapeValue = new AnimatableShapeValue(r.a(aVar, dVar, d7.i.c(), b0.f4640a));
                                    break;
                                case "inv":
                                    zS2 = aVar.s();
                                    break;
                                case "mode":
                                    String strA4 = aVar.A();
                                    strA4.getClass();
                                    switch (strA4) {
                                        case "a":
                                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                                            break;
                                        case "i":
                                            dVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                                            break;
                                        case "n":
                                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                                            break;
                                        case "s":
                                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            d7.e.b("Unknown mask mode " + strL0 + ". Defaulting to Add.");
                                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                                            break;
                                    }
                                    maskMode3 = maskMode;
                                    break;
                                default:
                                    aVar.G();
                                    break;
                            }
                            animatableShapeValue = animatableShapeValue;
                            animatableIntegerValueC = animatableIntegerValueC;
                        }
                        aVar.k();
                        arrayList.add(new Mask(maskMode3, animatableShapeValue, animatableIntegerValueC, zS2));
                        maskMode2 = null;
                    }
                    dVar.f6472o += arrayList.size();
                    aVar.i();
                    break;
                case 11:
                    str = strA3;
                    aVar.f();
                    while (aVar.r()) {
                        ContentModel contentModelA = g.a(aVar, dVar);
                        if (contentModelA != null) {
                            arrayList2.add(contentModelA);
                        }
                    }
                    aVar.i();
                    break;
                case 12:
                    str = strA3;
                    aVar.h();
                    while (aVar.r()) {
                        int iE = aVar.E(f4673b);
                        if (iE == 0) {
                            animatableTextFrame = new AnimatableTextFrame(r.a(aVar, dVar, 1.0f, h.f4653a));
                        } else if (iE != z10) {
                            aVar.F();
                            aVar.G();
                        } else {
                            aVar.f();
                            if (aVar.r()) {
                                JsonReader.a aVar2 = b.f4638a;
                                aVar.h();
                                AnimatableTextProperties animatableTextProperties2 = null;
                                while (aVar.r()) {
                                    if (aVar.E(b.f4638a) != 0) {
                                        aVar.F();
                                        aVar.G();
                                    } else {
                                        aVar.h();
                                        AnimatableColorValue animatableColorValueA = null;
                                        AnimatableColorValue animatableColorValueA2 = null;
                                        AnimatableFloatValue animatableFloatValueB2 = null;
                                        AnimatableFloatValue animatableFloatValueB3 = null;
                                        while (aVar.r()) {
                                            int iE2 = aVar.E(b.f4639b);
                                            if (iE2 == 0) {
                                                animatableColorValueA = d.a(aVar, dVar);
                                            } else if (iE2 == z10) {
                                                animatableColorValueA2 = d.a(aVar, dVar);
                                            } else if (iE2 == i10) {
                                                animatableFloatValueB2 = d.b(aVar, dVar, z10);
                                            } else if (iE2 != 3) {
                                                aVar.F();
                                                aVar.G();
                                            } else {
                                                animatableFloatValueB3 = d.b(aVar, dVar, z10);
                                            }
                                            i10 = 2;
                                        }
                                        aVar.k();
                                        animatableTextProperties2 = new AnimatableTextProperties(animatableColorValueA, animatableColorValueA2, animatableFloatValueB2, animatableFloatValueB3);
                                        i10 = 2;
                                    }
                                }
                                aVar.k();
                                if (animatableTextProperties2 == null) {
                                    animatableTextProperties2 = new AnimatableTextProperties(null, null, null, null);
                                }
                                animatableTextProperties = animatableTextProperties2;
                            }
                            while (aVar.r()) {
                                aVar.G();
                            }
                            aVar.i();
                        }
                        i10 = 2;
                    }
                    aVar.k();
                    break;
                case JSONToken.RBRACE /* 13 */:
                    str = strA3;
                    aVar.f();
                    ArrayList arrayList3 = new ArrayList();
                    while (aVar.r()) {
                        aVar.h();
                        while (aVar.r()) {
                            if (aVar.E(f4674c) != 0) {
                                aVar.F();
                                aVar.G();
                            } else {
                                arrayList3.add(aVar.A());
                            }
                        }
                        aVar.k();
                    }
                    aVar.i();
                    dVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case JSONToken.LBRACKET /* 14 */:
                    str = strA3;
                    fY2 = (float) aVar.y();
                    break;
                case 15:
                    str = strA3;
                    fY4 = (float) aVar.y();
                    break;
                case 16:
                    str = strA3;
                    iC = (int) (d7.i.c() * aVar.z());
                    break;
                case JSONToken.COLON /* 17 */:
                    str = strA3;
                    iC4 = (int) (d7.i.c() * aVar.z());
                    break;
                case 18:
                    str = strA3;
                    fY = (float) aVar.y();
                    break;
                case 19:
                    str = strA3;
                    fY3 = (float) aVar.y();
                    break;
                case 20:
                    animatableFloatValueB = d.b(aVar, dVar, z11);
                    str = strA3;
                    break;
                case JSONToken.SET /* 21 */:
                    strA3 = aVar.A();
                    str = strA3;
                    break;
                case 22:
                    zS = aVar.s();
                    str = strA3;
                    break;
                default:
                    aVar.F();
                    aVar.G();
                    str = strA3;
                    break;
            }
            strA3 = str;
            i10 = 2;
            z10 = true;
            z11 = false;
        }
        String str2 = strA3;
        aVar.k();
        float f10 = fY / fY2;
        float f11 = fY3 / fY2;
        ArrayList arrayList4 = new ArrayList();
        if (f10 > 0.0f) {
            arrayList4.add(new e7.a(dVar, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(f10)));
        }
        if (f11 <= 0.0f) {
            f11 = dVar.f6469l;
        }
        arrayList4.add(new e7.a(dVar, fValueOf, fValueOf, null, f10, Float.valueOf(f11)));
        arrayList4.add(new e7.a(dVar, fValueOf2, fValueOf2, null, f11, Float.valueOf(Float.MAX_VALUE)));
        if (strA.endsWith(".ai") || "ai".equals(str2)) {
            dVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList2, dVar, strA, jZ, layerType, jZ2, strA2, arrayList, animatableTransformA, iC2, iC3, color, fY2, fY4, iC, iC4, animatableTextFrame, animatableTextProperties, arrayList4, matteType2, animatableFloatValueB, zS);
    }
}
