package c7;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements h0<DocumentData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f4653a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f4654b = JsonReader.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // c7.h0
    public final DocumentData a(JsonReader jsonReader, float f10) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.h();
        DocumentData.Justification justification2 = justification;
        String strA = null;
        String strA2 = null;
        float fY = 0.0f;
        int iZ = 0;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        int iA = 0;
        int iA2 = 0;
        float fY4 = 0.0f;
        boolean zS = true;
        while (jsonReader.r()) {
            switch (jsonReader.E(f4654b)) {
                case 0:
                    strA = jsonReader.A();
                    break;
                case 1:
                    strA2 = jsonReader.A();
                    break;
                case 2:
                    fY = (float) jsonReader.y();
                    break;
                case 3:
                    int iZ2 = jsonReader.z();
                    DocumentData.Justification justification3 = DocumentData.Justification.CENTER;
                    justification2 = (iZ2 <= justification3.ordinal() && iZ2 >= 0) ? DocumentData.Justification.values()[iZ2] : justification3;
                    break;
                case 4:
                    iZ = jsonReader.z();
                    break;
                case 5:
                    fY2 = (float) jsonReader.y();
                    break;
                case 6:
                    fY3 = (float) jsonReader.y();
                    break;
                case 7:
                    iA = p.a(jsonReader);
                    break;
                case 8:
                    iA2 = p.a(jsonReader);
                    break;
                case 9:
                    fY4 = (float) jsonReader.y();
                    break;
                case 10:
                    zS = jsonReader.s();
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    break;
            }
        }
        jsonReader.k();
        return new DocumentData(strA, strA2, fY, justification2, iZ, fY2, fY3, iA, iA2, fY4, zS);
    }
}
