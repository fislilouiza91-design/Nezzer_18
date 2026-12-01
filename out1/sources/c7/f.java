package c7;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements h0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4648a = new f();

    @Override // c7.h0
    public final Integer a(JsonReader jsonReader, float f10) throws IOException {
        boolean z10 = jsonReader.B() == JsonReader.Token.BEGIN_ARRAY;
        if (z10) {
            jsonReader.f();
        }
        double dY = jsonReader.y();
        double dY2 = jsonReader.y();
        double dY3 = jsonReader.y();
        double dY4 = jsonReader.y();
        if (z10) {
            jsonReader.i();
        }
        if (dY <= 1.0d && dY2 <= 1.0d && dY3 <= 1.0d) {
            dY *= 255.0d;
            dY2 *= 255.0d;
            dY3 *= 255.0d;
            if (dY4 <= 1.0d) {
                dY4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dY4, (int) dY, (int) dY2, (int) dY3));
    }
}
