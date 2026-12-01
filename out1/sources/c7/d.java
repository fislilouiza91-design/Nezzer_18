package c7;

import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static AnimatableColorValue a(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        return new AnimatableColorValue(r.a(aVar, dVar, 1.0f, f.f4648a));
    }

    public static AnimatableFloatValue b(JsonReader jsonReader, com.airbnb.lottie.d dVar, boolean z10) throws IOException {
        return new AnimatableFloatValue(r.a(jsonReader, dVar, z10 ? d7.i.c() : 1.0f, i.f4655a));
    }

    public static AnimatableIntegerValue c(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        return new AnimatableIntegerValue(r.a(aVar, dVar, 1.0f, o.f4665a));
    }

    public static AnimatablePointValue d(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.d dVar) throws IOException {
        return new AnimatablePointValue(r.a(aVar, dVar, d7.i.c(), w.f4681a));
    }
}
