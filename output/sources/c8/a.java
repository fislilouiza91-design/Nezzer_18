package c8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import kotlin.jvm.internal.i;
import xi1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements xi1.a {
    public static View b(int i12, ViewGroup viewGroup, ViewGroup viewGroup2, String str, boolean z12) {
        i.f(viewGroup, str);
        return LayoutInflater.from(viewGroup.getContext()).inflate(i12, viewGroup2, z12);
    }

    @Override // xi1.a
    public Object a(g gVar) {
        return FcmBroadcastProcessor.lambda$startMessagingService$1(gVar);
    }
}
