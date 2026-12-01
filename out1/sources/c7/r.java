package c7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f4671a = JsonReader.a.a("k");

    public static ArrayList a(JsonReader jsonReader, com.airbnb.lottie.d dVar, float f10, h0 h0Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.B() == JsonReader.Token.STRING) {
            dVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.h();
        while (jsonReader.r()) {
            if (jsonReader.E(f4671a) != 0) {
                jsonReader.G();
            } else if (jsonReader.B() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.f();
                if (jsonReader.B() == JsonReader.Token.NUMBER) {
                    arrayList.add(q.a(jsonReader, dVar, f10, h0Var, false));
                } else {
                    while (jsonReader.r()) {
                        arrayList.add(q.a(jsonReader, dVar, f10, h0Var, true));
                    }
                }
                jsonReader.i();
            } else {
                arrayList.add(q.a(jsonReader, dVar, f10, h0Var, false));
            }
        }
        jsonReader.k();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i10;
        T t7;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            e7.a aVar = (e7.a) arrayList.get(i11);
            i11++;
            e7.a aVar2 = (e7.a) arrayList.get(i11);
            aVar.f13051f = Float.valueOf(aVar2.f13050e);
            if (aVar.f13048c == 0 && (t7 = aVar2.f13047b) != 0) {
                aVar.f13048c = t7;
                if (aVar instanceof z6.h) {
                    ((z6.h) aVar).d();
                }
            }
        }
        e7.a aVar3 = (e7.a) arrayList.get(i10);
        if ((aVar3.f13047b == 0 || aVar3.f13048c == 0) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
