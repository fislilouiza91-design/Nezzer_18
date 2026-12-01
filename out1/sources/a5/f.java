package a5;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotActionModel;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f45a = new f();

    public final void a(@NotNull Context context, @NotNull AHESnapshotModel aHESnapshotModel, @Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271482417")) {
            iSurgeon.surgeon$dispatch("-1271482417", new Object[]{this, context, aHESnapshotModel, arrayList});
            return;
        }
        i.f(context, "context");
        i.f(aHESnapshotModel, "model");
        if (arrayList == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.add(((AHESnapshotActionModel.EventModel) it.next()).toJSON());
        }
        context.getSharedPreferences(aHESnapshotModel.getBizType() + '_' + aHESnapshotModel.getCacheKey(), 0).edit().putString("key_appear", jSONArray.toJSONString()).apply();
    }

    public final void b(@NotNull Context context, @NotNull AHESnapshotModel aHESnapshotModel, @Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2022873398")) {
            iSurgeon.surgeon$dispatch("2022873398", new Object[]{this, context, aHESnapshotModel, arrayList});
            return;
        }
        i.f(context, "context");
        i.f(aHESnapshotModel, "model");
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.add(((AHESnapshotActionModel) it.next()).toJSON());
        }
        context.getSharedPreferences(aHESnapshotModel.getBizType() + '_' + aHESnapshotModel.getCacheKey(), 0).edit().putString("key_click", jSONArray.toJSONString()).apply();
    }

    @Nullable
    public final List c(@NotNull AEApp aEApp, @NotNull AHESnapshotModel aHESnapshotModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118508238")) {
            return (List) iSurgeon.surgeon$dispatch("1118508238", new Object[]{this, aEApp, aHESnapshotModel});
        }
        i.f(aEApp, "context");
        i.f(aHESnapshotModel, "model");
        String string = aEApp.getSharedPreferences(aHESnapshotModel.getBizType() + '_' + aHESnapshotModel.getCacheKey(), 0).getString("key_appear", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        JSONArray array = JSON.parseArray(string);
        ArrayList arrayList = new ArrayList();
        i.e(array, "jsonArray");
        for (Object obj : array) {
            if (obj instanceof JSONObject) {
                arrayList.add(AHESnapshotActionModel.EventModel.INSTANCE.fromJSON((JSONObject) obj));
            }
        }
        return arrayList;
    }

    @Nullable
    public final List d(@NotNull AEApp aEApp, @NotNull AHESnapshotModel aHESnapshotModel) {
        AHESnapshotActionModel aHESnapshotActionModelFromJSON;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333761536")) {
            return (List) iSurgeon.surgeon$dispatch("-333761536", new Object[]{this, aEApp, aHESnapshotModel});
        }
        i.f(aEApp, "context");
        i.f(aHESnapshotModel, "model");
        String string = aEApp.getSharedPreferences(aHESnapshotModel.getBizType() + '_' + aHESnapshotModel.getCacheKey(), 0).getString("key_click", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        JSONArray array = JSON.parseArray(string);
        ArrayList arrayList = new ArrayList();
        i.e(array, "jsonArray");
        for (Object obj : array) {
            if ((obj instanceof JSONObject) && (aHESnapshotActionModelFromJSON = AHESnapshotActionModel.INSTANCE.fromJSON((JSONObject) obj)) != null) {
                arrayList.add(aHESnapshotActionModelFromJSON);
            }
        }
        return arrayList;
    }
}
