package com.taobao.av.logic.media;

import a50.a;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.media.MediaMetadataRetriever;
import androidx.appcompat.view.menu.c;
import aq0.a0;
import com.taobao.av.util.CameraHelper;
import com.taobao.av.util.FileUtils;
import com.taobao.av.util.SystemUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaoMediaRecorder {
    private String fileDir;
    private String jpegPath;
    private String mMediaPath;
    private int mOrientationHint;
    private byte[] mPreBuffer;
    private TaoAudioRecoder mTaoAudioRecoder;
    private TaoMediaProfile mTaoMediaProfile = new TaoMediaProfile();
    private TaoMuxEncoder mTaoMuxEncoder;
    public TaoVideoRecorder mTaoVideoRecorder;
    int mVideoHeight;
    int mVideoWidth;

    public final class AudioEncoder {
        public static final int AAC = 3;
        public static final int AAC_ELD = 5;
        public static final int AMR_NB = 1;
        public static final int AMR_WB = 2;
        public static final int DEFAULT = 0;
        public static final int HE_AAC = 4;

        private AudioEncoder() {
        }
    }

    public final class AudioSource {
        public static final int CAMCORDER = 5;
        public static final int DEFAULT = 0;
        public static final int MIC = 1;
        public static final int VOICE_CALL = 4;
        public static final int VOICE_COMMUNICATION = 7;
        public static final int VOICE_DOWNLINK = 3;
        public static final int VOICE_RECOGNITION = 6;
        public static final int VOICE_UPLINK = 2;

        private AudioSource() {
        }
    }

    public final class OutputFormat {
        public static final int AAC_ADIF = 5;
        public static final int AAC_ADTS = 6;
        public static final int AMR_NB = 3;
        public static final int AMR_WB = 4;
        public static final int DEFAULT = 0;
        public static final int MPEG_4 = 2;
        public static final int OUTPUT_FORMAT_MPEG2TS = 8;
        public static final int OUTPUT_FORMAT_RTP_AVP = 7;
        public static final int RAW_AMR = 3;
        public static final int THREE_GPP = 1;

        private OutputFormat() {
        }
    }

    public final class VideoEncoder {
        public static final int DEFAULT = 0;
        public static final int H263 = 1;
        public static final int H264 = 2;
        public static final int MPEG_4_SP = 3;

        private VideoEncoder() {
        }
    }

    public final class VideoSource {
        public static final int CAMERA = 1;
        public static final int DEFAULT = 0;
        public static final int GRALLOC_BUFFER = 2;

        private VideoSource() {
        }
    }

    public TaoMediaRecorder(Context context) {
        initPath(context);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:39:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    private void getBitmapsFromVideo() throws Throwable {
        FileOutputStream fileOutputStream;
        Exception e12;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.mMediaPath);
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 3);
        if (frameAtTime == null) {
            return;
        }
        this.mVideoWidth = frameAtTime.getWidth();
        this.mVideoHeight = frameAtTime.getHeight();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(this.jpegPath);
                try {
                    try {
                        frameAtTime.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } catch (Exception e13) {
                        e12 = e13;
                        e12.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (frameAtTime.isRecycled()) {
                        }
                        frameAtTime.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e15) {
                e15.printStackTrace();
            }
        } catch (Exception e16) {
            fileOutputStream = null;
            e12 = e16;
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
        if (frameAtTime.isRecycled()) {
            frameAtTime.recycle();
        }
    }

    private void initPath(Context context) {
        if (context.getExternalCacheDir() == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getCacheDir().getAbsolutePath());
            String str = File.separator;
            this.fileDir = a0.b(sb2, str, "taorecorder_video");
            this.jpegPath = context.getCacheDir().getAbsolutePath() + str + "taorecorder_video/temp_cover.jpg";
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(context.getExternalCacheDir().getAbsolutePath());
            String str2 = File.separator;
            this.fileDir = a0.b(sb3, str2, "taorecorder_video");
            this.jpegPath = context.getExternalCacheDir().getAbsolutePath() + str2 + "taorecorder_video/temp_cover.jpg";
        }
        FileUtils.isDirExist(this.fileDir);
    }

    private void initPreBuffer() {
        if (this.mPreBuffer == null) {
            TaoMediaProfile taoMediaProfile = this.mTaoMediaProfile;
            this.mPreBuffer = new byte[((taoMediaProfile.videoFrameWidth * taoMediaProfile.videoFrameHeight) * 3) / 2];
        }
    }

    public boolean canStartRecord() {
        TaoAudioRecoder taoAudioRecoder = this.mTaoAudioRecoder;
        return taoAudioRecoder != null && taoAudioRecoder.isAudioEncodeFinish();
    }

    public String getFileDir() {
        return this.fileDir.toString();
    }

    public String getJpegFile() throws Throwable {
        getBitmapsFromVideo();
        return this.jpegPath;
    }

    public int getOrientationHint() {
        return this.mOrientationHint;
    }

    public String getOutputFile() {
        return this.mMediaPath;
    }

    public byte[] getPreBuffer() {
        return this.mPreBuffer;
    }

    public TaoMediaProfile getTaoMediaProfile() {
        return this.mTaoMediaProfile;
    }

    public TaoMuxEncoder getTaoMuxEncoder() {
        return this.mTaoMuxEncoder;
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public boolean isRecording() {
        TaoVideoRecorder taoVideoRecorder;
        TaoAudioRecoder taoAudioRecoder = this.mTaoAudioRecoder;
        return taoAudioRecoder != null && taoAudioRecoder.isHasAudioData() && (taoVideoRecorder = this.mTaoVideoRecorder) != null && taoVideoRecorder.isHasVideoData();
    }

    public void prepare() {
        if (this.mTaoMuxEncoder == null) {
            this.mTaoMuxEncoder = new TaoMuxEncoder(this);
        }
        if (this.mTaoVideoRecorder == null) {
            this.mTaoVideoRecorder = new TaoVideoRecorder(this);
        }
        if (this.mTaoAudioRecoder == null) {
            this.mTaoAudioRecoder = new TaoAudioRecoder(this);
        }
    }

    public void prepareCamera(Camera camera) {
        if (this.mTaoVideoRecorder == null) {
            this.mTaoVideoRecorder = new TaoVideoRecorder(this);
        }
        if (camera != null) {
            initPreBuffer();
            camera.addCallbackBuffer(this.mPreBuffer);
            camera.setPreviewCallbackWithBuffer(this.mTaoVideoRecorder);
        }
    }

    public void setAudioChannels(int i12) {
        if (i12 <= 0) {
            throw new IllegalArgumentException("Number of channels is not positive");
        }
        this.mTaoMediaProfile.audioChannels = i12;
    }

    public void setAudioEncoder(int i12) {
        this.mTaoMediaProfile.audioCodec = i12;
    }

    public void setAudioEncodingBitRate(int i12) {
        if (i12 <= 0) {
            throw new IllegalArgumentException("Audio encoding bit rate is not positive");
        }
        this.mTaoMediaProfile.audioBitRate = i12;
    }

    public void setAudioSamplingRate(int i12) {
        if (i12 <= 0) {
            throw new IllegalArgumentException("Audio sampling rate is not positive");
        }
        this.mTaoMediaProfile.audioSampleRate = i12;
    }

    public void setAudioSource(int i12) {
        this.mTaoMediaProfile.audioSource = i12;
    }

    public void setDefaultOutputFile() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(jCurrentTimeMillis));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.fileDir);
        sb2.append(File.separator);
        sb2.append("VID_");
        sb2.append(str);
        this.mMediaPath = a.d(sb2, jCurrentTimeMillis % 1000, ".mp4");
    }

    public void setMediaPath(String str) {
        this.mMediaPath = str;
    }

    public void setOrientationHint(int i12) {
        if (i12 != 0 && i12 != 90 && i12 != 180 && i12 != 270) {
            throw new IllegalArgumentException(c.a(i12, "Unsupported angle: "));
        }
        this.mOrientationHint = i12;
    }

    public void setOrientationHintByCameraPostion(Activity activity, Camera camera, int i12) {
        this.mOrientationHint = i12 == SystemUtil.getCameraFacingFront() ? 270 : CameraHelper.getFacingBackDegrees(activity, SystemUtil.getCameraFacingBack());
    }

    public void setOutputFile(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.fileDir);
        this.mMediaPath = a0.b(sb2, File.separator, str);
    }

    public void setOutputFormat(int i12) {
        this.mTaoMediaProfile.fileFormat = i12;
    }

    public void setQuality(int i12) {
        this.mTaoMediaProfile.quality = i12;
    }

    public void setVideoEncoder(int i12) {
        this.mTaoMediaProfile.videoCodec = i12;
    }

    public void setVideoEncodingBitRate(int i12) {
        if (i12 <= 0) {
            throw new IllegalArgumentException("Video encoding bit rate is not positive");
        }
        this.mTaoMediaProfile.videoBitRate = i12;
    }

    public void setVideoFrameRate(int i12) {
        this.mTaoMediaProfile.videoFrameRate = i12;
    }

    public void setVideoSize(int i12, int i13) {
        TaoMediaProfile taoMediaProfile = this.mTaoMediaProfile;
        taoMediaProfile.videoFrameWidth = i12;
        taoMediaProfile.videoFrameHeight = i13;
    }

    public void setVideoSource(int i12) {
        this.mTaoMediaProfile.videoSource = i12;
    }

    public int start() {
        this.mTaoMuxEncoder.createOutputFile();
        this.mTaoVideoRecorder.startRecord();
        return this.mTaoAudioRecoder.startRecord();
    }

    public void stop() {
        this.mTaoVideoRecorder.stopRecord();
        this.mTaoAudioRecoder.stopRecord();
        TaoMuxEncoder taoMuxEncoder = this.mTaoMuxEncoder;
        if (taoMuxEncoder != null) {
            taoMuxEncoder.close();
        }
    }
}
