package nc;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {
    void onError(@NonNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse);

    void onFinish(@NonNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse);

    void onReceiveData(@NonNull GdmMtopStreamResponse gdmMtopStreamResponse);
}
