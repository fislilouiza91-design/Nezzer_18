package com.taobao.av.logic.media;

import com.taobao.media.MediaEncoderMgr;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaoMuxEncoder {
    private TaoMediaRecorder mTaoMediaRecorder;

    public TaoMuxEncoder(TaoMediaRecorder taoMediaRecorder) {
        this.mTaoMediaRecorder = taoMediaRecorder;
    }

    public void close() {
        MediaEncoderMgr.Finish();
    }

    public void createOutputFile() {
        TaoMediaProfile taoMediaProfile = this.mTaoMediaRecorder.getTaoMediaProfile();
        if (this.mTaoMediaRecorder.getOrientationHint() == 90 || this.mTaoMediaRecorder.getOrientationHint() == 270) {
            MediaEncoderMgr.Init(this.mTaoMediaRecorder.getOutputFile(), taoMediaProfile.audioSampleRate, taoMediaProfile.getAudioChannelCount(), taoMediaProfile.getEncodeBitsPerSample(), taoMediaProfile.videoFrameHeight, taoMediaProfile.videoFrameWidth, 3, taoMediaProfile.videoFrameRate, taoMediaProfile.quality, false, this.mTaoMediaRecorder.getOrientationHint());
        } else {
            MediaEncoderMgr.Init(this.mTaoMediaRecorder.getOutputFile(), taoMediaProfile.audioSampleRate, taoMediaProfile.getAudioChannelCount(), taoMediaProfile.getEncodeBitsPerSample(), taoMediaProfile.videoFrameWidth, taoMediaProfile.videoFrameHeight, 3, taoMediaProfile.videoFrameRate, taoMediaProfile.quality);
        }
    }

    public int encodeAudioFrame(byte[] bArr, long j12, long j13) {
        return MediaEncoderMgr.EncodeAudioFrame(bArr, j12, j13 * 1000);
    }

    public int encodeVideoFrame(byte[] bArr, long j12) {
        return MediaEncoderMgr.EncodeVideoFrame(bArr, j12 * 1000);
    }
}
