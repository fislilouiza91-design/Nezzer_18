package c7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements h0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f4665a = new o();

    @Override // c7.h0
    public final Integer a(JsonReader jsonReader, float f10) throws IOException {
        return Integer.valueOf(Math.round(p.d(jsonReader) * f10));
    }
}
