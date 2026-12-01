package bh1;

import ah1.i;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.p0;
import com.taobao.tao.log.utils.TLogFileManager;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.d0;
import kotlin.collections.y;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.h;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {

    @NotNull
    public static final AtomicBoolean a;

    static {
        new e();
        a = new AtomicBoolean(false);
    }

    @JvmStatic
    @VisibleForTesting
    public static final void a() {
        File[] fileArrListFiles;
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            if (p0.y()) {
                return;
            }
            File fileB = i.b();
            if (fileB == null) {
                fileArrListFiles = new File[0];
            } else {
                final int i = 0;
                fileArrListFiles = fileB.listFiles(new FilenameFilter() { // from class: ah1.g
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str) {
                        switch (i) {
                            case 0:
                                kotlin.jvm.internal.i.e(str, AuthenticationTokenClaims.JSON_KEY_NAME);
                                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1))).matches(str);
                            default:
                                return TLogFileManager.b(file, str);
                        }
                    }
                });
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(InstrumentData.a.c(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((InstrumentData) obj).a()) {
                    arrayList2.add(obj);
                }
            }
            final List listE0 = y.e0(arrayList2, new c());
            JSONArray jSONArray = new JSONArray();
            d0 it = h.e(0, Math.min(listE0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listE0.get(it.c()));
            }
            i.f("anr_reports", jSONArray, new GraphRequest.b() { // from class: bh1.d
                @Override // com.facebook.GraphRequest.b
                public final void a(GraphResponse graphResponse) {
                    List list = listE0;
                    if (dh1.a.b(e.class)) {
                        return;
                    }
                    try {
                        if (graphResponse.c == null) {
                            JSONObject jSONObject = graphResponse.d;
                            if (kotlin.jvm.internal.i.a(jSONObject == null ? null : Boolean.valueOf(jSONObject.getBoolean("success")), Boolean.TRUE)) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    i.a(((InstrumentData) it2.next()).a);
                                }
                            }
                        }
                    } catch (JSONException unused) {
                    } catch (Throwable th) {
                        dh1.a.a(e.class, th);
                    }
                }
            });
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
        }
    }
}
