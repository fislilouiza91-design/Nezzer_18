package c7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 implements h0<e7.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f6508a = new a0();

    @Override // c7.h0
    public final e7.d a(JsonReader jsonReader, float f12) throws IOException {
        boolean z12 = jsonReader.B() == JsonReader.Token.BEGIN_ARRAY;
        if (z12) {
            jsonReader.f();
        }
        float fY = (float) jsonReader.y();
        float fY2 = (float) jsonReader.y();
        while (jsonReader.r()) {
            jsonReader.G();
        }
        if (z12) {
            jsonReader.i();
        }
        return new e7.d((fY / 100.0f) * f12, (fY2 / 100.0f) * f12);
    }
}
