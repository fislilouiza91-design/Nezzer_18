package dp1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface g extends k {

    public interface a {
        void a(Object obj, String str, String str2);

        void onError(String str, String str2, Object obj);
    }

    void f(@NonNull String str, @NonNull a aVar);
}
