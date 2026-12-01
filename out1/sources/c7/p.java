package c7;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f4666a = JsonReader.a.a("x", "y");

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4667a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f4667a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4667a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4667a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @ColorInt
    public static int a(JsonReader jsonReader) throws IOException {
        jsonReader.f();
        int iY = (int) (jsonReader.y() * 255.0d);
        int iY2 = (int) (jsonReader.y() * 255.0d);
        int iY3 = (int) (jsonReader.y() * 255.0d);
        while (jsonReader.r()) {
            jsonReader.G();
        }
        jsonReader.i();
        return Color.argb(255, iY, iY2, iY3);
    }

    public static PointF b(JsonReader jsonReader, float f10) throws IOException {
        int i10 = a.f4667a[jsonReader.B().ordinal()];
        if (i10 == 1) {
            float fY = (float) jsonReader.y();
            float fY2 = (float) jsonReader.y();
            while (jsonReader.r()) {
                jsonReader.G();
            }
            return new PointF(fY * f10, fY2 * f10);
        }
        if (i10 == 2) {
            jsonReader.f();
            float fY3 = (float) jsonReader.y();
            float fY4 = (float) jsonReader.y();
            while (jsonReader.B() != JsonReader.Token.END_ARRAY) {
                jsonReader.G();
            }
            jsonReader.i();
            return new PointF(fY3 * f10, fY4 * f10);
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("Unknown point starts with " + jsonReader.B());
        }
        jsonReader.h();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (jsonReader.r()) {
            int iE = jsonReader.E(f4666a);
            if (iE == 0) {
                fD = d(jsonReader);
            } else if (iE != 1) {
                jsonReader.F();
                jsonReader.G();
            } else {
                fD2 = d(jsonReader);
            }
        }
        jsonReader.k();
        return new PointF(fD * f10, fD2 * f10);
    }

    public static ArrayList c(JsonReader jsonReader, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.f();
        while (jsonReader.B() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.f();
            arrayList.add(b(jsonReader, f10));
            jsonReader.i();
        }
        jsonReader.i();
        return arrayList;
    }

    public static float d(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenB = jsonReader.B();
        int i10 = a.f4667a[tokenB.ordinal()];
        if (i10 == 1) {
            return (float) jsonReader.y();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + tokenB);
        }
        jsonReader.f();
        float fY = (float) jsonReader.y();
        while (jsonReader.r()) {
            jsonReader.G();
        }
        jsonReader.i();
        return fY;
    }
}
