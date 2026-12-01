package com.alibaba.aliexpress.gundam.ocean.netscene;

import androidx.annotation.Nullable;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface h {
    @Nullable
    g interceptRequest(e eVar);

    boolean interceptStreamRequest(e eVar, nc.a aVar);

    boolean onPostExecute(e eVar, ec.f fVar);

    boolean onPostExecute(e eVar, Object obj);

    boolean onPostExecuteForStream(e eVar);

    boolean onPostExecuteForStream(e eVar, GdmMtopStreamResponse gdmMtopStreamResponse);

    boolean onPreExecute(e eVar);
}
