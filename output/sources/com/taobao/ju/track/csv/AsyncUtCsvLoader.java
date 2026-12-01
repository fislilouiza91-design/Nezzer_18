package com.taobao.ju.track.csv;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.AsyncTask;
import com.taobao.ju.track.util.LogUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@TargetApi(3)
public class AsyncUtCsvLoader extends AsyncTask<Object, Object, Map<String, Map<String, String>>> {
    private static final String TAG = "AsyncUtCsvLoader";
    private Map<String, Map<String, String>> mParams;

    public AsyncUtCsvLoader(Map<String, Map<String, String>> map) {
        this.mParams = map;
    }

    @Override // android.os.AsyncTask
    public Map<String, Map<String, String>> doInBackground(Object... objArr) {
        return (objArr == null || objArr.length < 2 || !(objArr[0] instanceof Context) || !(objArr[1] instanceof String)) ? new HashMap() : new UtCsvLoader().load((Context) objArr[0], (String) objArr[1]);
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Map<String, Map<String, String>> map) {
        if (this.mParams != null && map != null && map.size() > 0) {
            this.mParams.clear();
            this.mParams.putAll(map);
        }
        String str = TAG;
        String simpleName = getClass().getSimpleName();
        Map<String, Map<String, String>> map2 = this.mParams;
        LogUtil.d(str, "loadPrams-Success", simpleName, Integer.valueOf(map2 != null ? map2.size() : 0));
    }
}
