package com.taobao.av.logic.media;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VideoBuffer {
    private final int ROW = 3;
    private VideoFrame[] _videoFrame;
    private int index;

    public class VideoFrame {
        public byte[] _frame;
        public long _frameTime = 0;

        public VideoFrame(int i12, int i13) {
            this._frame = new byte[((i12 * i13) * 3) / 2];
        }

        public void cleanTime() {
            this._frameTime = 0L;
        }
    }

    public VideoBuffer(int i12, int i13) {
        this.index = 0;
        if (this._videoFrame == null) {
            this._videoFrame = new VideoFrame[3];
            for (int i14 = 0; i14 < 3; i14++) {
                this._videoFrame[i14] = new VideoFrame(i12, i13);
            }
        }
        this.index = 0;
    }

    public void cleanAllTime() {
        for (int i12 = 0; i12 < 3; i12++) {
            VideoFrame videoFrame = this._videoFrame[i12];
            if (videoFrame != null) {
                videoFrame._frameTime = 0L;
            }
        }
    }

    public synchronized VideoFrame getFrame() {
        VideoFrame[] videoFrameArr = this._videoFrame;
        int i12 = this.index;
        VideoFrame videoFrame = videoFrameArr[i12];
        if (videoFrame._frameTime == 0) {
            return null;
        }
        this.index = (i12 + 1) % 3;
        return videoFrame;
    }

    public synchronized void setFrame(byte[] bArr) {
        System.arraycopy(bArr, 0, this._videoFrame[this.index]._frame, 0, bArr.length);
        this._videoFrame[this.index]._frameTime = System.currentTimeMillis();
    }
}
