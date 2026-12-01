package c7;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f6537a = JsonReader.a.a("x", "y");

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6538a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f6538a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6538a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6538a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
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
        return Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, iY, iY2, iY3);
    }

    public static PointF b(JsonReader jsonReader, float f12) throws IOException {
        int i12 = a.f6538a[jsonReader.B().ordinal()];
        if (i12 == 1) {
            float fY = (float) jsonReader.y();
            float fY2 = (float) jsonReader.y();
            while (jsonReader.r()) {
                jsonReader.G();
            }
            return new PointF(fY * f12, fY2 * f12);
        }
        if (i12 == 2) {
            jsonReader.f();
            float fY3 = (float) jsonReader.y();
            float fY4 = (float) jsonReader.y();
            while (jsonReader.B() != JsonReader.Token.END_ARRAY) {
                jsonReader.G();
            }
            jsonReader.i();
            return new PointF(fY3 * f12, fY4 * f12);
        }
        if (i12 != 3) {
            throw new IllegalArgumentException("Unknown point starts with " + jsonReader.B());
        }
        jsonReader.h();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (jsonReader.r()) {
            int iE = jsonReader.E(f6537a);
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
        return new PointF(fD * f12, fD2 * f12);
    }

    public static ArrayList c(JsonReader jsonReader, float f12) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.f();
        while (jsonReader.B() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.f();
            arrayList.add(b(jsonReader, f12));
            jsonReader.i();
        }
        jsonReader.i();
        return arrayList;
    }

    public static float d(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenB = jsonReader.B();
        int i12 = a.f6538a[tokenB.ordinal()];
        if (i12 == 1) {
            return (float) jsonReader.y();
        }
        if (i12 != 2) {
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
