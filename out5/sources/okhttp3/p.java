package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface p {

    @JvmField
    @NotNull
    public static final o a = new o();

    @NotNull
    List<InetAddress> lookup(@NotNull String str) throws UnknownHostException;
}
