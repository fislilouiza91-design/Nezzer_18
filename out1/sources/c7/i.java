package c7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements h0<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f4655a = new i();

    @Override // c7.h0
    public final Float a(JsonReader jsonReader, float f10) throws IOException {
        return Float.valueOf(p.d(jsonReader) * f10);
    }
}
