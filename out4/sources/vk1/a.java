package vk1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.messaging.l;
import java.io.IOException;
import xi1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public interface a {

    /* JADX INFO: renamed from: vk1.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public interface InterfaceC0137a {
        @KeepForSdk
        void a(String str);
    }

    @Nullable
    @KeepForSdk
    String a();

    @KeepForSdk
    void b(@NonNull String str) throws IOException;

    @KeepForSdk
    void c(l lVar);

    @NonNull
    @KeepForSdk
    g<String> d();
}
