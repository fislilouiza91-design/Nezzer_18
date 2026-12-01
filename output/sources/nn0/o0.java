package nn0;

import android.app.Activity;
import android.content.Intent;
import com.etao.feimagesearch.config.bean.ImageRule;
import com.taobao.av.logic.media.TaoMediaRecorder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static o0 f63188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static TaoMediaRecorder f63189c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f63190a;

    public static o0 b(Activity activity) {
        if (f63188b == null) {
            o0 o0Var = new o0();
            o0Var.f63190a = activity;
            f63188b = o0Var;
            if (f63189c == null) {
                TaoMediaRecorder taoMediaRecorder = new TaoMediaRecorder(activity);
                f63189c = taoMediaRecorder;
                taoMediaRecorder.setVideoSource(1);
                f63189c.setAudioSource(0);
                f63189c.setOutputFormat(2);
                f63189c.setAudioEncoder(0);
                f63189c.setVideoEncoder(2);
                f63189c.setVideoSize(ImageRule.DEFAULT_MAX_SIZE, 480);
                f63189c.setQuality(1);
            }
        }
        return f63188b;
    }

    public final void a(String str) {
        Activity activity = this.f63190a;
        try {
            f63189c.setMediaPath(str);
            Intent intent = new Intent("com.taobao.taorecorder.action.success_action");
            intent.putExtra("videoPath", f63189c.getOutputFile());
            intent.putExtra("coverPath", f63189c.getJpegFile());
            l2.a.b(activity).d(intent);
        } catch (IllegalArgumentException unused) {
            Intent intent2 = new Intent("com.taobao.taorecorder.action.error_action");
            intent2.putExtra("errorCode", -1019);
            l2.a.b(activity).d(intent2);
        }
    }
}
