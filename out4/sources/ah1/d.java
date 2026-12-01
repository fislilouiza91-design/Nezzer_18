package ah1;

import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.d0;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.v;
import kotlin.jvm.internal.i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements FeatureManager.a {
    public static String a(Exception exc, StringBuilder sb) {
        sb.append(exc.getMessage());
        return sb.toString();
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        File[] fileArrListFiles;
        if (z) {
            p pVar = p.a;
            if (!d0.c() || p0.y()) {
                return;
            }
            File fileB = i.b();
            if (fileB == null) {
                fileArrListFiles = new File[0];
            } else {
                fileArrListFiles = fileB.listFiles(new eh1.d());
                kotlin.jvm.internal.i.e(fileArrListFiles, "reportDir.listFiles { dir, name ->\n      name.matches(Regex(String.format(\"^%s[0-9]+.json$\", InstrumentUtility.ERROR_REPORT_PREFIX)))\n    }");
            }
            final ArrayList arrayList = new ArrayList();
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file = fileArrListFiles[i];
                i++;
                kotlin.jvm.internal.i.f(file, MonitorCacheEvent.CACHE_FILE);
                eh1.a aVar = new eh1.a();
                String name = file.getName();
                kotlin.jvm.internal.i.e(name, "file.name");
                aVar.a = name;
                JSONObject jSONObjectE = i.e(name);
                if (jSONObjectE != null) {
                    aVar.c = Long.valueOf(jSONObjectE.optLong("timestamp", 0L));
                    aVar.b = jSONObjectE.optString("error_message", null);
                }
                if (aVar.b != null && aVar.c != null) {
                    arrayList.add(aVar);
                }
            }
            v.x(arrayList, new eh1.b());
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < arrayList.size() && i2 < 1000; i2++) {
                jSONArray.put(arrayList.get(i2));
            }
            i.f("error_reports", jSONArray, new GraphRequest.b() { // from class: eh1.c
                @Override // com.facebook.GraphRequest.b
                public final void a(GraphResponse graphResponse) {
                    ArrayList arrayList2 = arrayList;
                    try {
                        if (graphResponse.c == null) {
                            JSONObject jSONObject = graphResponse.d;
                            if (i.a(jSONObject == null ? null : Boolean.valueOf(jSONObject.getBoolean("success")), Boolean.TRUE)) {
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    ah1.i.a(((a) it.next()).a);
                                }
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            });
        }
    }
}
