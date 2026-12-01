package c7;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w implements h0<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f6552a = new w();

    @Override // c7.h0
    public final PointF a(JsonReader jsonReader, float f12) throws IOException {
        JsonReader.Token tokenB = jsonReader.B();
        if (tokenB == JsonReader.Token.BEGIN_ARRAY) {
            return p.b(jsonReader, f12);
        }
        if (tokenB == JsonReader.Token.BEGIN_OBJECT) {
            return p.b(jsonReader, f12);
        }
        if (tokenB != JsonReader.Token.NUMBER) {
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenB);
        }
        PointF pointF = new PointF(((float) jsonReader.y()) * f12, ((float) jsonReader.y()) * f12);
        while (jsonReader.r()) {
            jsonReader.G();
        }
        return pointF;
    }
}
