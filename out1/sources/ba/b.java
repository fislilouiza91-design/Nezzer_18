package ba;

import androidx.annotation.NonNull;
import ba.c;
import ba.d;
import ca.h;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b<REQUEST extends c<?, ?, ?>, RESULT extends d> {
    @NonNull
    d a(@NonNull h hVar, ea.a aVar);

    JSONObject b(JSONObject jSONObject) throws ResultException;
}
