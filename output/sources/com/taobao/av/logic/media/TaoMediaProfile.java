package com.taobao.av.logic.media;

import com.etao.feimagesearch.config.bean.ImageRule;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaoMediaProfile {
    public int audioBitRate;
    public int audioChannels;
    public int audioCodec;
    public int audioFormat;
    public int audioSampleRate;
    public int audioSource;
    public int duration;
    public int fileFormat;
    public int quality;
    public int videoBitRate;
    public int videoCodec;
    public int videoFrameHeight;
    public int videoFrameRate;
    public int videoFrameWidth;
    public int videoSource;

    public TaoMediaProfile() {
        this.videoSource = 1;
        this.audioSource = 1;
        this.duration = 0;
        this.quality = 0;
        this.fileFormat = 2;
        this.videoCodec = 2;
        this.videoBitRate = 384000;
        this.videoFrameRate = 20;
        this.videoFrameWidth = ImageRule.DEFAULT_MAX_SIZE;
        this.videoFrameHeight = 480;
        this.audioCodec = 3;
        this.audioBitRate = 0;
        this.audioSampleRate = 44100;
        this.audioChannels = 16;
        this.audioFormat = 2;
    }

    public int getAudioChannelCount() {
        int i12 = this.audioChannels;
        if (i12 != 1 && i12 != 2) {
            if (i12 == 3 || i12 == 12) {
                return 2;
            }
            if (i12 != 16) {
                if (i12 == 48) {
                    return 2;
                }
                throw new IllegalArgumentException("Unsupported channel configuration.");
            }
        }
        return 1;
    }

    public int getEncodeBitsPerSample() {
        return this.audioFormat == 3 ? 8 : 16;
    }

    public TaoMediaProfile(int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i22, int i23, int i24, int i25, int i26, int i27, int i28) {
        this.videoSource = i12;
        this.audioSource = i13;
        this.duration = i14;
        this.quality = i15;
        this.fileFormat = i16;
        this.videoCodec = i17;
        this.videoBitRate = i18;
        this.videoFrameRate = i19;
        this.videoFrameWidth = i22;
        this.videoFrameHeight = i23;
        this.audioCodec = i24;
        this.audioBitRate = i25;
        this.audioSampleRate = i26;
        this.audioChannels = i27;
        this.audioFormat = i28;
    }
}
