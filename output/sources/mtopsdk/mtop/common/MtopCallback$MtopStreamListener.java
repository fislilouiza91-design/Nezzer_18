package mtopsdk.mtop.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface MtopCallback$MtopStreamListener extends b {
    void onFinish(MtopFinishEvent mtopFinishEvent, Object obj);

    void onReceiveData(MtopFinishEvent mtopFinishEvent, Object obj);
}
