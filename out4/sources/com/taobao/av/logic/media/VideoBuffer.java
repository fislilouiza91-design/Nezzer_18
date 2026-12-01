package com.taobao.av.logic.media;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VideoBuffer {
    private final int ROW = 3;
    private VideoFrame[] _videoFrame;
    private int index;

    public class VideoFrame {
        public byte[] _frame;
        public long _frameTime = 0;

        public VideoFrame(int i, int i2) {
            this._frame = new byte[((i * i2) * 3) / 2];
        }

        public void cleanTime() {
            this._frameTime = 0L;
        }
    }

    public VideoBuffer(int i, int i2) {
        this.index = 0;
        if (this._videoFrame == null) {
            this._videoFrame = new VideoFrame[3];
            for (int i3 = 0; i3 < 3; i3++) {
                this._videoFrame[i3] = new VideoFrame(i, i2);
            }
        }
        this.index = 0;
    }

    public void cleanAllTime() {
        for (int i = 0; i < 3; i++) {
            VideoFrame videoFrame = this._videoFrame[i];
            if (videoFrame != null) {
                videoFrame._frameTime = 0L;
            }
        }
    }

    public synchronized VideoFrame getFrame() {
        VideoFrame[] videoFrameArr = this._videoFrame;
        int i = this.index;
        VideoFrame videoFrame = videoFrameArr[i];
        if (videoFrame._frameTime == 0) {
            return null;
        }
        this.index = (i + 1) % 3;
        return videoFrame;
    }

    public synchronized void setFrame(byte[] bArr) {
        System.arraycopy(bArr, 0, this._videoFrame[this.index]._frame, 0, bArr.length);
        this._videoFrame[this.index]._frameTime = System.currentTimeMillis();
    }
}
