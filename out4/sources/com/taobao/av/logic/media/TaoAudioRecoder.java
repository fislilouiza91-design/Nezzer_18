package com.taobao.av.logic.media;

import android.media.AudioRecord;
import com.taobao.media.MediaEncoderMgr;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaoAudioRecoder {
    private AudioRecord audioRecord;
    private TaoMediaRecorder mTaoMediaRecorder;
    private boolean isRecording = false;
    private int bufferSizeInBytes = 0;
    private int channelCount = 1;
    private boolean _isAudioEncodeFinish = true;
    private boolean hasAudioData = false;

    public class AudioRecordThread implements Runnable {
        public AudioRecordThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TaoAudioRecoder.this.writeDateTOFile();
        }
    }

    public TaoAudioRecoder(TaoMediaRecorder taoMediaRecorder) {
        this.mTaoMediaRecorder = taoMediaRecorder;
    }

    private void WriteWaveFileHeader(FileOutputStream fileOutputStream, long j, long j2, long j3, int i, long j4) throws IOException {
        fileOutputStream.write(new byte[]{82, 73, 70, 70, (byte) (j2 & 255), (byte) ((j2 >> 8) & 255), (byte) ((j2 >> 16) & 255), (byte) ((j2 >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) i, 0, (byte) (j3 & 255), (byte) ((j3 >> 8) & 255), (byte) ((j3 >> 16) & 255), (byte) ((j3 >> 24) & 255), (byte) (j4 & 255), (byte) ((j4 >> 8) & 255), (byte) ((j4 >> 16) & 255), (byte) ((j4 >> 24) & 255), 4, 0, 16, 0, 100, 97, 116, 97, (byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)}, 0, 44);
    }

    private void copyWaveFile(String str, String str2) {
        long j = this.mTaoMediaRecorder.getTaoMediaProfile().audioSampleRate;
        int i = this.channelCount;
        long j2 = ((16 * j) * ((long) i)) / 8;
        byte[] bArr = new byte[this.bufferSizeInBytes];
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            long size = fileInputStream.getChannel().size();
            WriteWaveFileHeader(fileOutputStream, size, size + 36, j, i, j2);
            while (fileInputStream.read(bArr) != -1) {
                fileOutputStream.write(bArr);
            }
            fileInputStream.close();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeDateTOFile() {
        byte[] bArr;
        int iInputSamples = (((int) MediaEncoderMgr.InputSamples()) * 16) / 8;
        byte[] bArr2 = new byte[iInputSamples];
        byte[] bArr3 = new byte[iInputSamples];
        for (int i = 0; i < iInputSamples; i++) {
            bArr3[i] = 0;
        }
        long j = 0;
        while (this.isRecording) {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord == null) {
                this.isRecording = false;
                break;
            }
            int i2 = audioRecord.read(bArr2, 0, iInputSamples);
            if (i2 < 1) {
                this.isRecording = false;
                break;
            }
            this.hasAudioData = true;
            int i3 = i2 / 2;
            if (j < 5) {
                if (this.mTaoMediaRecorder.getTaoMuxEncoder() != null && iInputSamples > 0) {
                    this.mTaoMediaRecorder.getTaoMuxEncoder().encodeAudioFrame(bArr3, i3, System.currentTimeMillis());
                }
                bArr = bArr3;
            } else {
                bArr = bArr3;
                if (this.mTaoMediaRecorder.getTaoMuxEncoder() != null && iInputSamples > 0) {
                    this.mTaoMediaRecorder.getTaoMuxEncoder().encodeAudioFrame(bArr2, i3, System.currentTimeMillis());
                }
            }
            j++;
            bArr3 = bArr;
        }
        AudioRecord audioRecord2 = this.audioRecord;
        if (audioRecord2 != null && !this.isRecording) {
            try {
                audioRecord2.stop();
                this.audioRecord.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.audioRecord = null;
        }
        this.hasAudioData = false;
        this._isAudioEncodeFinish = true;
    }

    public boolean isAudioEncodeFinish() {
        return this._isAudioEncodeFinish;
    }

    public boolean isHasAudioData() {
        return this.hasAudioData;
    }

    public synchronized int startRecord() {
        if (this._isAudioEncodeFinish) {
            if (this.audioRecord == null) {
                TaoMediaProfile taoMediaProfile = this.mTaoMediaRecorder.getTaoMediaProfile();
                this.bufferSizeInBytes = AudioRecord.getMinBufferSize(taoMediaProfile.audioSampleRate, taoMediaProfile.audioChannels, taoMediaProfile.audioFormat);
                AudioRecord audioRecord = new AudioRecord(taoMediaProfile.audioSource, taoMediaProfile.audioSampleRate, taoMediaProfile.audioChannels, taoMediaProfile.audioFormat, this.bufferSizeInBytes);
                this.audioRecord = audioRecord;
                this.channelCount = audioRecord.getChannelCount();
                try {
                    try {
                        this.audioRecord.startRecording();
                    } catch (Exception unused) {
                        this.audioRecord.release();
                        this.audioRecord = null;
                        return -1;
                    }
                } catch (Exception unused2) {
                    this.audioRecord = null;
                    return -1;
                }
            }
            if (this.audioRecord.getRecordingState() != 3) {
                return -1;
            }
            this.hasAudioData = false;
            this.isRecording = true;
            this._isAudioEncodeFinish = false;
            new Thread(new AudioRecordThread()).start();
        }
        return 0;
    }

    public synchronized void stopRecord() {
        this.isRecording = false;
    }
}
