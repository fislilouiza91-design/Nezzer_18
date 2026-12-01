package ga0;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f53594a = new b();

    @Nullable
    public final String a(@Nullable Intent intent) {
        Uri data;
        Uri data2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307847682")) {
            return (String) iSurgeon.surgeon$dispatch("-307847682", new Object[]{this, intent});
        }
        String queryParameter = null;
        String queryParameter2 = (intent == null || (data2 = intent.getData()) == null) ? null : data2.getQueryParameter("afTraceInfo");
        if (TextUtils.isEmpty(queryParameter2)) {
            if (intent != null && (data = intent.getData()) != null) {
                queryParameter = data.getQueryParameter("af_trace_info");
            }
            queryParameter2 = queryParameter;
        }
        if (!TextUtils.isEmpty(queryParameter2)) {
            return queryParameter2;
        }
        if (intent != null && intent.hasExtra("afTraceInfo")) {
            queryParameter2 = intent.getStringExtra("afTraceInfo");
        }
        return (TextUtils.isEmpty(queryParameter2) && intent != null && intent.hasExtra("af_trace_info")) ? intent.getStringExtra("af_trace_info") : queryParameter2;
    }
}
