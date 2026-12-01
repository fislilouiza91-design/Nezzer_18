package com.taobao.monitor.performance.cpu;

import java.nio.CharBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class FileParser {
    private final byte[] mBuffer;
    private final int mBufferSize;
    private char mChar;
    private char mPrev;
    private int mPosition = -1;
    private boolean mIsValid = true;
    private boolean mRewound = false;

    public FileParser(byte[] bArr, int i12) {
        this.mBuffer = bArr;
        this.mBufferSize = i12;
    }

    private void next() {
        int i12 = this.mPosition + 1;
        this.mPosition = i12;
        this.mPrev = this.mChar;
        this.mChar = (char) this.mBuffer[i12];
        this.mRewound = false;
    }

    private void rewind() {
        if (this.mRewound) {
            throw new RuntimeException("Can only rewind one step!");
        }
        this.mPosition--;
        this.mChar = this.mPrev;
        this.mRewound = true;
    }

    public boolean hasNext() {
        if (this.mIsValid) {
            int i12 = this.mPosition;
            int i13 = this.mBufferSize;
            if (i12 <= i13 - 1 && i12 < i13 - 1) {
                return true;
            }
        }
        return false;
    }

    public boolean hasReachedEOF() {
        return this.mBufferSize == -1;
    }

    public long readNumber() {
        long j12 = 1;
        long j13 = 0;
        boolean z12 = true;
        while (hasNext()) {
            next();
            char c12 = this.mChar;
            if (c12 >= '0' && c12 <= '9') {
                j13 = (j13 * 10) + ((long) (c12 - '0'));
            } else {
                if (!z12) {
                    rewind();
                    break;
                }
                if (c12 != '-') {
                    throw new RuntimeException("Couldn't read number!");
                }
                j12 = -1;
            }
            z12 = false;
        }
        if (z12) {
            throw new RuntimeException("Couldn't read number because the file ended!");
        }
        return j12 * j13;
    }

    public CharBuffer readToSymbol(char c12, CharBuffer charBuffer) {
        charBuffer.clear();
        boolean z12 = true;
        while (hasNext()) {
            next();
            if (c12 == this.mChar) {
                if (!z12) {
                    rewind();
                    break;
                }
                return charBuffer;
            }
            if (!charBuffer.hasRemaining()) {
                CharBuffer charBufferAllocate = CharBuffer.allocate(charBuffer.capacity() * 2);
                charBuffer.flip();
                charBufferAllocate.put(charBuffer);
                charBuffer = charBufferAllocate;
            }
            charBuffer.put(this.mChar);
            z12 = false;
        }
        if (z12) {
            throw new RuntimeException("Couldn't read string because file ended!");
        }
        charBuffer.flip();
        return charBuffer;
    }

    public CharBuffer readWord(CharBuffer charBuffer) {
        charBuffer.clear();
        boolean z12 = true;
        while (hasNext()) {
            next();
            if (Character.isWhitespace(this.mChar)) {
                if (!z12) {
                    rewind();
                    break;
                }
                throw new RuntimeException("Couldn't read string!");
            }
            if (!charBuffer.hasRemaining()) {
                CharBuffer charBufferAllocate = CharBuffer.allocate(charBuffer.capacity() * 2);
                charBuffer.flip();
                charBufferAllocate.put(charBuffer);
                charBuffer = charBufferAllocate;
            }
            charBuffer.put(this.mChar);
            z12 = false;
        }
        if (z12) {
            throw new RuntimeException("Couldn't read string because file ended!");
        }
        charBuffer.flip();
        return charBuffer;
    }

    public FileParser reset() throws ParseException {
        if (this.mBuffer == null || this.mBufferSize <= 0) {
            throw new RuntimeException("can not parse null buffer.");
        }
        this.mIsValid = true;
        this.mPosition = -1;
        this.mChar = (char) 0;
        this.mPrev = (char) 0;
        this.mRewound = false;
        return this;
    }

    public void skipLeftBrace() {
        skipPast('(');
    }

    public void skipLine() {
        skipPast('\n');
    }

    public void skipPast(char c12) {
        boolean z12 = false;
        while (hasNext()) {
            next();
            if (this.mChar == c12) {
                z12 = true;
            } else if (z12) {
                rewind();
                return;
            }
        }
    }

    public void skipRightBrace() {
        skipPast(')');
    }

    public void skipSpaces() {
        skipPast(' ');
    }
}
