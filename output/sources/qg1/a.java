package qg1;

import com.aliexpress.adc.manifest.model.TabHeaderModel;
import com.facebook.appevents.codeless.internal.PathComponent;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f66470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f66471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f66472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f66473d;

    public a(@NotNull JSONObject jSONObject) throws JSONException {
        int length;
        String string = jSONObject.getString("name");
        i.e(string, "component.getString(PARAMETER_NAME_KEY)");
        this.f66470a = string;
        String strOptString = jSONObject.optString("value");
        i.e(strOptString, "component.optString(PARAMETER_VALUE_KEY)");
        this.f66471b = strOptString;
        String strOptString2 = jSONObject.optString("path_type", TabHeaderModel.POSITION_ABSOLUTE);
        i.e(strOptString2, "component.optString(Constants.EVENT_MAPPING_PATH_TYPE_KEY, Constants.PATH_TYPE_ABSOLUTE)");
        this.f66473d = strOptString2;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("path");
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i12);
                i.e(jSONObject2, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new PathComponent(jSONObject2));
                if (i13 >= length) {
                    break;
                } else {
                    i12 = i13;
                }
            }
        }
        this.f66472c = arrayList;
    }
}
