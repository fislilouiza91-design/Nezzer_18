package dh;

import android.service.notification.StatusBarNotification;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class n implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Long.compare(((StatusBarNotification) obj2).getNotification().when, ((StatusBarNotification) obj).getNotification().when);
    }
}
