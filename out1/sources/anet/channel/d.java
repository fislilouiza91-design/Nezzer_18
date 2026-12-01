package anet.channel;

import anet.channel.session.TnetSpdySession;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface d {
    void a(TnetSpdySession tnetSpdySession, byte[] bArr, int i10, int i11, int i12, HashMap map);

    void onException(int i10, int i11, boolean z10, String str);
}
