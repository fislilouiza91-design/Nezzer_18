package android.taobao.windvane.packageapp.zipapp.data;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum ZipUpdateInfoEnum {
    ZIP_UPDATE_INFO_DELETE(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM),
    ZIP_APP_TYPE_NORMAL(0);

    private long value;

    ZipUpdateInfoEnum(long j12) {
        this.value = j12;
    }

    public long getValue() {
        return this.value;
    }

    public void setValue(long j12) {
        this.value = j12;
    }
}
