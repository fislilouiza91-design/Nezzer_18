package c7;

import android.graphics.Rect;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f4675a = JsonReader.a.a(AHESnapshotModel.KEY_W, AHESnapshotModel.KEY_H, "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f4676b = JsonReader.a.a("id", "layers", AHESnapshotModel.KEY_W, AHESnapshotModel.KEY_H, "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f4677c = JsonReader.a.a(VerifyEntryActivity.SCENE_LIST);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JsonReader.a f4678d = JsonReader.a.a("cm", "tm", "dr");

    public static com.airbnb.lottie.d a(com.airbnb.lottie.parser.moshi.a aVar) throws IOException {
        float f10;
        ArrayList arrayList;
        androidx.collection.i<FontCharacter> iVar;
        float f11;
        int i10;
        float f12;
        int i11;
        float fC = d7.i.c();
        androidx.collection.e<Layer> eVar = new androidx.collection.e<>();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        androidx.collection.i<FontCharacter> iVar2 = new androidx.collection.i<>();
        com.airbnb.lottie.d dVar = new com.airbnb.lottie.d();
        aVar.h();
        float fY = 0.0f;
        int iZ = 0;
        int iZ2 = 0;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        while (aVar.r()) {
            switch (aVar.E(f4675a)) {
                case 0:
                    f10 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    iZ = aVar.z();
                    break;
                case 1:
                    f10 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    iZ2 = aVar.z();
                    break;
                case 2:
                    f10 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    fY2 = (float) aVar.y();
                    break;
                case 3:
                    f10 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    fY = ((float) aVar.y()) - 0.01f;
                    break;
                case 4:
                    f10 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    fY3 = (float) aVar.y();
                    break;
                case 5:
                    f10 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    f11 = fY;
                    i10 = iZ2;
                    f12 = fY2;
                    String[] strArrSplit = aVar.A().split("\\.");
                    int i12 = Integer.parseInt(strArrSplit[0]);
                    int i13 = Integer.parseInt(strArrSplit[1]);
                    int i14 = Integer.parseInt(strArrSplit[2]);
                    if (i12 < 4 || (i12 <= 4 && (i13 < 4 || (i13 <= 4 && i14 < 0)))) {
                        dVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    iZ2 = i10;
                    fY = f11;
                    fY2 = f12;
                    break;
                case 6:
                    f10 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    f11 = fY;
                    i10 = iZ2;
                    f12 = fY2;
                    aVar.f();
                    int i15 = 0;
                    while (aVar.r()) {
                        Layer layerA = s.a(aVar, dVar);
                        if (layerA.getLayerType() == Layer.LayerType.IMAGE) {
                            i15++;
                        }
                        arrayList2.add(layerA);
                        eVar.put(layerA.getId(), layerA);
                        if (i15 > 4) {
                            d7.e.b("You have " + i15 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    aVar.i();
                    iZ2 = i10;
                    fY = f11;
                    fY2 = f12;
                    break;
                case 7:
                    f10 = fC;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    f11 = fY;
                    aVar.f();
                    while (aVar.r()) {
                        ArrayList arrayList4 = new ArrayList();
                        androidx.collection.e eVar2 = new androidx.collection.e();
                        aVar.h();
                        String strA = null;
                        String strA2 = null;
                        int iZ3 = 0;
                        int iZ4 = 0;
                        while (aVar.r()) {
                            map3 = map3;
                            int iE = aVar.E(f4676b);
                            if (iE != 0) {
                                float f13 = fY2;
                                if (iE != 1) {
                                    if (iE == 2) {
                                        iZ3 = aVar.z();
                                    } else if (iE == 3) {
                                        iZ4 = aVar.z();
                                    } else if (iE == 4) {
                                        strA = aVar.A();
                                    } else if (iE != 5) {
                                        aVar.F();
                                        aVar.G();
                                        i11 = iZ2;
                                    } else {
                                        aVar.A();
                                    }
                                    fY2 = f13;
                                } else {
                                    aVar.f();
                                    while (aVar.r()) {
                                        Layer layerA2 = s.a(aVar, dVar);
                                        eVar2.put(layerA2.getId(), layerA2);
                                        arrayList4.add(layerA2);
                                        iZ2 = iZ2;
                                    }
                                    i11 = iZ2;
                                    aVar.i();
                                }
                                iZ2 = i11;
                                fY2 = f13;
                            } else {
                                strA2 = aVar.A();
                            }
                        }
                        HashMap map4 = map3;
                        int i16 = iZ2;
                        float f14 = fY2;
                        aVar.k();
                        if (strA != null) {
                            map2.put(strA2, new com.airbnb.lottie.j(iZ3, iZ4, strA2, strA));
                        } else {
                            map.put(strA2, arrayList4);
                        }
                        iZ2 = i16;
                        map3 = map4;
                        fY2 = f14;
                    }
                    map3 = map3;
                    i10 = iZ2;
                    f12 = fY2;
                    aVar.i();
                    iZ2 = i10;
                    fY = f11;
                    fY2 = f12;
                    break;
                case 8:
                    f10 = fC;
                    f11 = fY;
                    aVar.h();
                    while (aVar.r()) {
                        if (aVar.E(f4677c) != 0) {
                            aVar.F();
                            aVar.G();
                        } else {
                            aVar.f();
                            while (aVar.r()) {
                                JsonReader.a aVar2 = k.f4658a;
                                aVar.h();
                                String strA3 = null;
                                String strA4 = null;
                                String strA5 = null;
                                float fY4 = 0.0f;
                                while (aVar.r()) {
                                    arrayList3 = arrayList3;
                                    int iE2 = aVar.E(k.f4658a);
                                    if (iE2 != 0) {
                                        androidx.collection.i<FontCharacter> iVar3 = iVar2;
                                        if (iE2 == 1) {
                                            strA4 = aVar.A();
                                        } else if (iE2 == 2) {
                                            strA5 = aVar.A();
                                        } else if (iE2 != 3) {
                                            aVar.F();
                                            aVar.G();
                                        } else {
                                            fY4 = (float) aVar.y();
                                        }
                                        iVar2 = iVar3;
                                    } else {
                                        strA3 = aVar.A();
                                    }
                                }
                                ArrayList arrayList5 = arrayList3;
                                aVar.k();
                                Font font = new Font(strA3, strA4, strA5, fY4);
                                map3.put(font.getName(), font);
                                arrayList3 = arrayList5;
                                iVar2 = iVar2;
                            }
                            aVar.i();
                        }
                    }
                    arrayList = arrayList3;
                    iVar = iVar2;
                    aVar.k();
                    i10 = iZ2;
                    f12 = fY2;
                    iZ2 = i10;
                    fY = f11;
                    fY2 = f12;
                    break;
                case 9:
                    f10 = fC;
                    f11 = fY;
                    aVar.f();
                    while (aVar.r()) {
                        JsonReader.a aVar3 = j.f4656a;
                        ArrayList arrayList6 = new ArrayList();
                        aVar.h();
                        double dY = 0.0d;
                        double dY2 = 0.0d;
                        String strA6 = null;
                        String strA7 = null;
                        char cCharAt = 0;
                        while (aVar.r()) {
                            int iE3 = aVar.E(j.f4656a);
                            if (iE3 == 0) {
                                cCharAt = aVar.A().charAt(0);
                            } else if (iE3 == 1) {
                                dY = aVar.y();
                            } else if (iE3 == 2) {
                                dY2 = aVar.y();
                            } else if (iE3 == 3) {
                                strA6 = aVar.A();
                            } else if (iE3 == 4) {
                                strA7 = aVar.A();
                            } else if (iE3 != 5) {
                                aVar.F();
                                aVar.G();
                            } else {
                                aVar.h();
                                while (aVar.r()) {
                                    if (aVar.E(j.f4657b) != 0) {
                                        aVar.F();
                                        aVar.G();
                                    } else {
                                        aVar.f();
                                        while (aVar.r()) {
                                            arrayList6.add((ShapeGroup) g.a(aVar, dVar));
                                        }
                                        aVar.i();
                                    }
                                }
                                aVar.k();
                            }
                        }
                        aVar.k();
                        FontCharacter fontCharacter = new FontCharacter(arrayList6, cCharAt, dY, dY2, strA6, strA7);
                        iVar2.g(fontCharacter.hashCode(), fontCharacter);
                    }
                    aVar.i();
                    arrayList = arrayList3;
                    iVar = iVar2;
                    i10 = iZ2;
                    f12 = fY2;
                    iZ2 = i10;
                    fY = f11;
                    fY2 = f12;
                    break;
                case 10:
                    aVar.f();
                    while (aVar.r()) {
                        aVar.h();
                        String strA8 = null;
                        float fY5 = 0.0f;
                        float fY6 = 0.0f;
                        while (aVar.r()) {
                            int iE4 = aVar.E(f4678d);
                            if (iE4 != 0) {
                                float f15 = fC;
                                if (iE4 == 1) {
                                    fY5 = (float) aVar.y();
                                } else if (iE4 != 2) {
                                    aVar.F();
                                    aVar.G();
                                } else {
                                    fY6 = (float) aVar.y();
                                }
                                fC = f15;
                            } else {
                                strA8 = aVar.A();
                            }
                        }
                        float f16 = fC;
                        aVar.k();
                        arrayList3.add(new Marker(strA8, fY5, fY6));
                        fY = fY;
                        fC = f16;
                    }
                    f10 = fC;
                    f11 = fY;
                    aVar.i();
                    arrayList = arrayList3;
                    iVar = iVar2;
                    i10 = iZ2;
                    f12 = fY2;
                    iZ2 = i10;
                    fY = f11;
                    fY2 = f12;
                    break;
                default:
                    aVar.F();
                    aVar.G();
                    f10 = fC;
                    arrayList = arrayList3;
                    iVar = iVar2;
                    f11 = fY;
                    i10 = iZ2;
                    f12 = fY2;
                    iZ2 = i10;
                    fY = f11;
                    fY2 = f12;
                    break;
            }
            arrayList3 = arrayList;
            fC = f10;
            iVar2 = iVar;
            map3 = map3;
        }
        float f17 = fC;
        dVar.f6467j = new Rect(0, 0, (int) (iZ * f17), (int) (iZ2 * f17));
        dVar.f6468k = fY2;
        dVar.f6469l = fY;
        dVar.f6470m = fY3;
        dVar.f6466i = arrayList2;
        dVar.f6465h = eVar;
        dVar.f6460c = map;
        dVar.f6461d = map2;
        dVar.f6464g = iVar2;
        dVar.f6462e = map3;
        dVar.f6463f = arrayList3;
        return dVar;
    }
}
