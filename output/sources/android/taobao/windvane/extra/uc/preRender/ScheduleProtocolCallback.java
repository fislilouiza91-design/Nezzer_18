package android.taobao.windvane.extra.uc.preRender;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface ScheduleProtocolCallback {

    public enum ScheduleProtocolCallbackType {
        TYPE_HIT,
        TYPE_MISS,
        TYPE_EXPIRE,
        TYPE_CLEAR,
        TYPE_FULL,
        TYPE_OUT_OF_SERVICE,
        TYPE_NOT_READY,
        TYPE_SRC_NOT_EQUAL
    }

    boolean a();
}
