package com.taobao.av.logic.media;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import com.taobao.av.common.TBAVThread;
import com.taobao.av.util.SystemUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaoVideoRecorder implements Camera.PreviewCallback, Handler.Callback {
    public static final int MSG_RECORDER = 1;
    public static final int NORMAL_RECORDER_INTERVAL = 50;
    public static final int SMALL_RECORDER_INTERVAL = 10;
    private static final String TAG = "TaoVideoRecorder";
    private VideoBuffer frameBuffer;
    private boolean hasVideoData = false;
    private TBAVThread mHandlerThread;
    private TaoMediaRecorder mTaoMediaRecorder;

    public TaoVideoRecorder(TaoMediaRecorder taoMediaRecorder) {
        this.frameBuffer = null;
        this.mTaoMediaRecorder = taoMediaRecorder;
        TaoMediaProfile taoMediaProfile = taoMediaRecorder.getTaoMediaProfile();
        if (this.frameBuffer == null) {
            this.frameBuffer = new VideoBuffer(taoMediaProfile.videoFrameWidth, taoMediaProfile.videoFrameHeight);
        }
    }

    private void writeDataToFile() {
        int i12;
        byte[] bArr;
        this.mTaoMediaRecorder.getTaoMediaProfile();
        VideoBuffer.VideoFrame frame = this.frameBuffer.getFrame();
        if (frame == null || frame._frame == null) {
            SystemUtil.isApkDebugable();
            i12 = 10;
        } else {
            if (this.mTaoMediaRecorder.getTaoMuxEncoder() != null && (bArr = frame._frame) != null && bArr.length > 0) {
                if (SystemUtil.isApkDebugable()) {
                    int length = frame._frame.length;
                }
                this.mTaoMediaRecorder.getTaoMuxEncoder().encodeVideoFrame(frame._frame, frame._frameTime);
                if (SystemUtil.isApkDebugable()) {
                    int length2 = frame._frame.length;
                }
            }
            frame.cleanTime();
            this.hasVideoData = true;
            i12 = 50;
        }
        TBAVThread tBAVThread = this.mHandlerThread;
        if (tBAVThread == null || tBAVThread.getHandler() == null) {
            return;
        }
        this.mHandlerThread.getHandler().sendEmptyMessageDelayed(1, i12);
    }

    public void decodeToBitMap(byte[] bArr, int i12, int i13) {
        try {
            YuvImage yuvImage = new YuvImage(bArr, 17, i12, i13, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, i12, i13), 80, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            File file = new File(this.mTaoMediaRecorder.getJpegFile());
            if (file.exists()) {
                file.delete();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArray);
            byteArrayOutputStream.close();
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        writeDataToFile();
        return false;
    }

    public boolean isHasVideoData() {
        return this.hasVideoData;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (bArr == null || bArr.length == 0) {
            SystemUtil.isApkDebugable();
            return;
        }
        VideoBuffer videoBuffer = this.frameBuffer;
        if (videoBuffer != null) {
            videoBuffer.setFrame(this.mTaoMediaRecorder.getPreBuffer());
        }
        camera.addCallbackBuffer(this.mTaoMediaRecorder.getPreBuffer());
    }

    public synchronized void startRecord() {
        TBAVThread tBAVThread = this.mHandlerThread;
        if (tBAVThread == null || !tBAVThread.isWXThreadAlive()) {
            TBAVThread tBAVThread2 = new TBAVThread("recorderThread", this);
            this.mHandlerThread = tBAVThread2;
            this.hasVideoData = false;
            tBAVThread2.getHandler().sendEmptyMessageDelayed(1, 300L);
        }
    }

    public synchronized void stopRecord() {
        try {
            this.hasVideoData = false;
            VideoBuffer videoBuffer = this.frameBuffer;
            if (videoBuffer != null) {
                videoBuffer.cleanAllTime();
            }
            TBAVThread tBAVThread = this.mHandlerThread;
            if (tBAVThread != null) {
                tBAVThread.quit();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
