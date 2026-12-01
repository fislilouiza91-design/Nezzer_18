package ah1;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.service.utils.l;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.d0;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.facebook.p;
import com.facebook.s;
import com.facebook.t;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements FeatureManager.a, g0 {
    public static Object a(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        File[] fileArrListFiles;
        if (z) {
            synchronized (ch1.c.b) {
                p pVar = p.a;
                if (d0.c()) {
                    ch1.c.a.a();
                }
                if (ch1.c.c == null) {
                    ch1.c cVar = new ch1.c(Thread.getDefaultUncaughtExceptionHandler());
                    ch1.c.c = cVar;
                    Thread.setDefaultUncaughtExceptionHandler(cVar);
                }
            }
            FeatureManager featureManager = FeatureManager.a;
            if (FeatureManager.b(FeatureManager.Feature.CrashShield)) {
                b.a = true;
                if (d0.c() && !p0.y()) {
                    File fileB = i.b();
                    if (fileB == null) {
                        fileArrListFiles = new File[0];
                    } else {
                        fileArrListFiles = fileB.listFiles(new h());
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i = 0;
                    while (i < length) {
                        File file = fileArrListFiles[i];
                        i++;
                        final InstrumentData instrumentDataC = InstrumentData.a.c(file);
                        if (instrumentDataC.a()) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("crash_shield", instrumentDataC.toString());
                                String str = GraphRequest.j;
                                arrayList.add(GraphRequest.c.h(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{p.b()}, 1)), jSONObject, new GraphRequest.b() { // from class: ah1.a
                                    @Override // com.facebook.GraphRequest.b
                                    public final void a(GraphResponse graphResponse) {
                                        InstrumentData instrumentData = instrumentDataC;
                                        try {
                                            if (graphResponse.c == null) {
                                                JSONObject jSONObject2 = graphResponse.d;
                                                if (kotlin.jvm.internal.i.a(jSONObject2 == null ? null : Boolean.valueOf(jSONObject2.getBoolean("success")), Boolean.TRUE)) {
                                                    i.a(instrumentData.a);
                                                }
                                            }
                                        } catch (JSONException unused) {
                                        }
                                    }
                                }));
                            } catch (JSONException unused) {
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        t tVar = new t(arrayList);
                        String str2 = GraphRequest.j;
                        q0.d(tVar);
                        new s(tVar).executeOnExecutor(p.d(), new Void[0]);
                    }
                }
                dh1.a.b = true;
            }
            FeatureManager featureManager2 = FeatureManager.a;
            if (FeatureManager.b(FeatureManager.Feature.ThreadCheck)) {
                int i2 = fh1.a.a;
            }
        }
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        try {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                int i = windowInsetsCompat.a.f(2).d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.bottomMargin != i) {
                    marginLayoutParams.bottomMargin = i;
                    view.setLayoutParams(marginLayoutParams);
                    return windowInsetsCompat;
                }
            }
        } catch (Throwable th) {
            l.d("TakePhotoPreviewFragment", th, new Object[0]);
        }
        return windowInsetsCompat;
    }
}
