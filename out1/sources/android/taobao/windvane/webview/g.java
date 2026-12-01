package android.taobao.windvane.webview;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface g {
    long getExpireTime();

    boolean isPreRender();

    boolean isPreRenderSuccess();

    void preRenderInit(String str);

    void setExpireTime(long j10);

    void setPreRenderSuccess(boolean z10);
}
